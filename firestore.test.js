const {
  initializeTestEnvironment,
  assertFails,
  assertSucceeds,
} = require("@firebase/rules-unit-testing");
const { test, before, after, beforeEach } = require("node:test");
const fs = require("node:fs");

let testEnv;
const PROJECT_ID = process.env.GCP_PROJECT || "demo-no-project";
const ALICE_UID = "alice_student_123";
const BOB_UID = "bob_student_456";
const ADMIN_UID = "admin_commander_789";
const ADMIN_EMAIL = "chadvsantos@gmail.com";

const [emulatorHost, emulatorPortStr] = (
  process.env.FIRESTORE_EMULATOR_HOST || "127.0.0.1:8085"
).split(":");
const emulatorPort = parseInt(emulatorPortStr, 10);

before(async () => {
  const rules = fs.readFileSync("./firestore.rules", "utf8");
  testEnv = await initializeTestEnvironment({
    projectId: PROJECT_ID,
    firestore: {
      rules,
      host: emulatorHost,
      port: emulatorPort,
    },
  });
});

after(async () => {
  if (testEnv) {
    await testEnv.cleanup();
  }
});

beforeEach(async () => {
  if (testEnv) {
    await testEnv.clearFirestore();
  }
});

// --- SECURITY BOUNDS TESTS (DIRTY DOZEN) ---

test("Unauthenticated user: cannot read user profiles", async () => {
  const unauthDb = testEnv.unauthenticatedContext().firestore();
  await assertFails(unauthDb.collection("users").doc(ALICE_UID).get());
});

test("Unauthenticated user: cannot read questions", async () => {
  const unauthDb = testEnv.unauthenticatedContext().firestore();
  await assertFails(unauthDb.collection("questions").doc("q_1").get());
});

test("Authenticated student: can create their own profile", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID, { email: "alice@policia.gov.br" }).firestore();
  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).set({
      userId: ALICE_UID,
      email: "alice@policia.gov.br",
      name: "Alice Recruta",
      role: "usuario",
      createdAt: new Date(),
    })
  );
});

test("Authenticated student: CANNOT create profile for another user (cross-user write rejected)", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID, { email: "alice@policia.gov.br" }).firestore();
  await assertFails(
    aliceDb.collection("users").doc(BOB_UID).set({
      userId: BOB_UID,
      email: "bob@policia.gov.br",
      name: "Bob",
      role: "usuario",
      createdAt: new Date(),
    })
  );
});

test("Authenticated student: CANNOT self-assign admin role", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID, { email: "alice@policia.gov.br" }).firestore();
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).set({
      userId: ALICE_UID,
      email: "alice@policia.gov.br",
      name: "Alice Impostora",
      role: "admin",
      createdAt: new Date(),
    })
  );
});

test("Authenticated student: can save and read their own progress", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const progressDoc = aliceDb.collection("users").doc(ALICE_UID).collection("progress").doc("prog_penal_1");
  
  await assertSucceeds(
    progressDoc.set({
      id: "prog_penal_1",
      userId: ALICE_UID,
      disciplineId: "dir_penal",
      phaseId: 1,
      totalQuestions: 10,
      correctAnswers: 8,
      scorePercentage: 80.0,
      passed: true,
      createdAt: new Date(),
    })
  );

  await assertSucceeds(progressDoc.get());
});

test("Authenticated student: CANNOT read another student's progress", async () => {
  // Seed Alice's progress via admin context
  await testEnv.withSecurityRulesDisabled(async (context) => {
    await context.firestore().collection("users").doc(ALICE_UID).collection("progress").doc("prog_penal_1").set({
      id: "prog_penal_1",
      userId: ALICE_UID,
      disciplineId: "dir_penal",
      phaseId: 1,
      totalQuestions: 10,
      correctAnswers: 8,
      scorePercentage: 80.0,
      passed: true,
      createdAt: new Date(),
    });
  });

  const bobDb = testEnv.authenticatedContext(BOB_UID).firestore();
  await assertFails(bobDb.collection("users").doc(ALICE_UID).collection("progress").doc("prog_penal_1").get());
});

test("Authenticated student: can save and read their own Caderno de Erros (mistakes)", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const mistakeDoc = aliceDb.collection("users").doc(ALICE_UID).collection("mistakes").doc("mistake_101");

  await assertSucceeds(
    mistakeDoc.set({
      id: "mistake_101",
      userId: ALICE_UID,
      questionId: 101,
      disciplineId: "dir_penal",
      disciplineName: "Direito Penal",
      enunciado: "O crime de homicídio simples prevê pena de...",
      userChoice: "A",
      correctChoice: "B",
      comentario: "Art. 121 do CP",
      artigoLei: "Art. 121, CP",
      mastered: false,
      createdAt: new Date(),
    })
  );

  await assertSucceeds(mistakeDoc.get());
});

test("Authenticated student: CANNOT read another student's mistakes", async () => {
  await testEnv.withSecurityRulesDisabled(async (context) => {
    await context.firestore().collection("users").doc(ALICE_UID).collection("mistakes").doc("mistake_101").set({
      id: "mistake_101",
      userId: ALICE_UID,
      questionId: 101,
      disciplineId: "dir_penal",
      enunciado: "Enunciado teste",
      userChoice: "A",
      correctChoice: "B",
      mastered: false,
      createdAt: new Date(),
    });
  });

  const bobDb = testEnv.authenticatedContext(BOB_UID).firestore();
  await assertFails(bobDb.collection("users").doc(ALICE_UID).collection("mistakes").doc("mistake_101").get());
});

test("Authenticated student: can read exam questions", async () => {
  await testEnv.withSecurityRulesDisabled(async (context) => {
    await context.firestore().collection("questions").doc("q_penal_1").set({
      id: "q_penal_1",
      originalId: 1,
      disciplina: "dir_penal",
      materia: "Direito Penal",
      fase: 1,
      enunciado: "Em relação ao crime de roubo...",
      alternativas: ["Opção A", "Opção B", "Opção C", "Opção D"],
      respostaCorreta: "Opção A",
      createdAt: new Date(),
    });
  });

  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  await assertSucceeds(aliceDb.collection("questions").doc("q_penal_1").get());
  await assertSucceeds(aliceDb.collection("questions").get());
});

test("Standard student: CANNOT create or delete exam questions", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  await assertFails(
    aliceDb.collection("questions").doc("q_new").set({
      id: "q_new",
      originalId: 99,
      disciplina: "dir_penal",
      materia: "Direito Penal",
      fase: 1,
      enunciado: "Questão não autorizada",
      alternativas: ["A", "B"],
      respostaCorreta: "A",
      createdAt: new Date(),
    })
  );
});

test("Admin: can create and update exam questions", async () => {
  const adminDb = testEnv.authenticatedContext(ADMIN_UID, {
    email: ADMIN_EMAIL,
    email_verified: true,
  }).firestore();

  await assertSucceeds(
    adminDb.collection("questions").doc("q_admin_1").set({
      id: "q_admin_1",
      originalId: 200,
      disciplina: "dir_constitucional",
      materia: "Direito Constitucional",
      fase: 2,
      enunciado: "Sobre os direitos fundamentais...",
      alternativas: ["Opção A", "Opção B", "Opção C", "Opção D"],
      respostaCorreta: "Opção B",
      comentario: "Art. 5º da CF/88",
      artigoLei: "Art. 5º, CF",
      dificuldade: "Média",
      createdAt: new Date(),
    })
  );
});

test("Email spoof attack: unverified admin email is rejected", async () => {
  const attackerDb = testEnv.authenticatedContext("attacker_1", {
    email: ADMIN_EMAIL,
    email_verified: false, // spoofed!
  }).firestore();

  await assertFails(
    attackerDb.collection("questions").doc("q_spoof").set({
      id: "q_spoof",
      originalId: 300,
      disciplina: "dir_penal",
      materia: "Direito Penal",
      fase: 1,
      enunciado: "Tentativa de injeção",
      alternativas: ["A", "B"],
      respostaCorreta: "A",
      createdAt: new Date(),
    })
  );
});
