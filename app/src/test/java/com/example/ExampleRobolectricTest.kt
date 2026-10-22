package com.example

import android.content.Context
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import com.example.data.QuestionRepository
import com.example.data.db.AppDatabase
import com.example.data.db.entity.CadernoDeErros
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class ExampleRobolectricTest {

    private lateinit var database: AppDatabase
    private lateinit var repository: QuestionRepository

    @Before
    fun setup() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        database = Room.inMemoryDatabaseBuilder(context, AppDatabase::class.java)
            .allowMainThreadQueries()
            .build()
        repository = QuestionRepository(database)
    }

    @After
    fun tearDown() {
        database.close()
    }

    @Test
    fun readStringFromContext() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val appName = context.getString(R.string.app_name)
        assertEquals("Futuro Policial", appName)
    }

    @Test
    fun databaseSeedingIntegrity() = runBlocking {
        repository.ensureSeeded()

        val disciplines = repository.getAllDisciplines().first()
        assertEquals(11, disciplines.size)

        // Verify Direito Penal phases
        val penalPhases = repository.getPhasesByDiscipline("direito_penal").first()
        assertTrue(penalPhases.isNotEmpty())
        val fase1 = penalPhases.first { it.phaseNumber == 1 }
        val fase2 = penalPhases.first { it.phaseNumber == 2 }

        // Phase 1 must be unlocked by default
        assertTrue("Fase 1 deve iniciar liberada", fase1.isUnlocked)
        // Phase 2 must be locked by default (requires 70% rule)
        assertFalse("Fase 2 deve iniciar bloqueada", fase2.isUnlocked)

        // Verify questions for phase 1
        val questions = repository.getQuestionsByPhase("penal_fase_1").first()
        assertTrue("Fase 1 deve ter questões cadastradas", questions.size >= 3)
        val q1 = questions.first()
        assertEquals("C", q1.correctLetter)
        assertTrue(q1.legalBasis.isNotEmpty())
        assertTrue(q1.wrongAlternativesReasons.isNotEmpty())
    }

    @Test
    fun ruleOf70PercentProgression() = runBlocking {
        repository.ensureSeeded()

        // Attempt 1: Failed with 50% (< 70%)
        val (passed1, _) = repository.savePhaseResult(
            disciplineId = "direito_penal",
            phaseId = "penal_fase_1",
            scorePercent = 50,
            durationSeconds = 60,
            totalQuestions = 4,
            correctCount = 2
        )
        assertFalse("Não deve ser aprovado com 50%", passed1)

        var penalPhases = repository.getPhasesByDiscipline("direito_penal").first()
        var fase2 = penalPhases.first { it.phaseNumber == 2 }
        assertFalse("Fase 2 deve continuar bloqueada após 50%", fase2.isUnlocked)

        // Attempt 2: Passed with 75% (>= 70%)
        val (passed2, nextPhaseId) = repository.savePhaseResult(
            disciplineId = "direito_penal",
            phaseId = "penal_fase_1",
            scorePercent = 75,
            durationSeconds = 95,
            totalQuestions = 4,
            correctCount = 3
        )
        assertTrue("Deve ser aprovado com 75%", passed2)
        assertEquals("penal_fase_2", nextPhaseId)

        penalPhases = repository.getPhasesByDiscipline("direito_penal").first()
        fase2 = penalPhases.first { it.phaseNumber == 2 }
        assertTrue("Fase 2 deve ter sido desbloqueada após 75% na fase 1", fase2.isUnlocked)
    }

    @Test
    fun errorNotebookTracking() = runBlocking {
        repository.ensureSeeded()

        val questions = repository.getQuestionsByPhase("penal_fase_1").first()
        val q = questions.first()

        // Initially no errors
        val initialErrors = repository.getWrongQuestions().first()
        assertTrue(initialErrors.none { it.questionId == q.questionId })

        // Record wrong answer
        repository.recordWrongAnswer(q.questionId)
        val errorsAfterWrong = repository.getWrongQuestions().first()
        assertTrue(errorsAfterWrong.any { it.questionId == q.questionId })

        // Master and remove error
        repository.removeWrongAnswer(q.questionId)
        val errorsAfterMastered = repository.getWrongQuestions().first()
        assertTrue(errorsAfterMastered.none { it.questionId == q.questionId })
    }

    @Test
    fun userMistakesEntityTracking() = runBlocking {
        repository.ensureSeeded()

        val questions = repository.getQuestionsByPhase("penal_fase_1").first()
        val q = questions.first()

        // Record mistake with full entity details
        repository.recordWrongAnswer(
            questionId = q.questionId,
            chosenLetter = "A",
            correctLetter = q.correctLetter,
            disciplineId = q.disciplineId,
            phaseId = q.phaseId
        )

        // Verify mistake is stored in user_mistakes table
        val unresolved = repository.getUnresolvedMistakes().first()
        assertEquals(1, unresolved.size)
        val mistake = unresolved.first()
        assertEquals(q.questionId, mistake.questionId)
        assertEquals("A", mistake.chosenLetter)
        assertEquals("C", mistake.correctLetter)
        assertFalse(mistake.isResolved)

        // Mark resolved (e.g. after studying flashcard)
        repository.removeWrongAnswer(q.questionId)
        val unresolvedAfter = repository.getUnresolvedMistakes().first()
        assertEquals(0, unresolvedAfter.size)

        val allMistakes = repository.getAllMistakes().first()
        assertEquals(1, allMistakes.size)
        assertTrue(allMistakes.first().isResolved)
    }

    @Test
    fun cadernoDeErrosEntityVerification() = runBlocking {
        repository.ensureSeeded()

        val questions = repository.getQuestionsByPhase("penal_fase_1").first()
        val q = questions.first()

        // Registra erro com alternativa incorreta "A"
        repository.recordWrongAnswer(
            questionId = q.questionId,
            chosenLetter = "A",
            correctLetter = q.correctLetter,
            disciplineId = q.disciplineId,
            phaseId = q.phaseId
        )

        // Verifica entidade CadernoDeErros
        val itensCaderno = repository.getCadernoDeErros().first()
        assertEquals(1, itensCaderno.size)
        val item = itensCaderno.first()

        assertEquals(q.questionId, item.questionId)
        assertEquals(q.statement, item.statement)
        assertEquals("A", item.chosenLetter)
        assertEquals(q.correctLetter, item.correctLetter)
        assertFalse(item.isResolved)

        // Comentário explicativo e fundamentação jurídica associada salvos
        assertTrue("Comentário explicativo deve estar preenchido", item.comentarioExplicativo.isNotBlank())
        assertTrue("Fundamentação jurídica deve estar preenchida", item.fundamentacaoJuridica.isNotBlank())
        assertEquals(q.legalBasis, item.fundamentacaoJuridica)

        // Resolver questão no Caderno de Erros
        repository.removeWrongAnswer(q.questionId)
        val itensAposResolver = repository.getCadernoDeErros().first()
        assertEquals(0, itensAposResolver.size)

        val todosItens = repository.getAllCadernoDeErros().first()
        assertEquals(1, todosItens.size)
        assertTrue(todosItens.first().isResolved)
    }

    @Test
    fun portugueseQuestionsIntegrity() = runBlocking {
        repository.ensureSeeded()

        val phases = repository.getPhasesByDiscipline("lingua_portuguesa").first()
        assertEquals("Língua Portuguesa deve ter 4 fases", 4, phases.size)

        // Fase 1 deve estar liberada, as demais bloqueadas (regra dos 70%)
        assertTrue(phases[0].isUnlocked)
        assertFalse(phases[1].isUnlocked)
        assertFalse(phases[2].isUnlocked)
        assertFalse(phases[3].isUnlocked)

        val qFase1 = repository.getQuestionsByPhase("portugues_fase_1").first()
        val qFase2 = repository.getQuestionsByPhase("portugues_fase_2").first()
        val qFase3 = repository.getQuestionsByPhase("portugues_fase_3").first()
        val qFase4 = repository.getQuestionsByPhase("portugues_fase_4").first()

        assertEquals(20, qFase1.size)
        assertEquals(20, qFase2.size)
        assertEquals(20, qFase3.size)
        assertEquals(5, qFase4.size)

        val totalPortuguese = qFase1.size + qFase2.size + qFase3.size + qFase4.size
        assertEquals(65, totalPortuguese)

        // Verificar alternativas e fundamentação legal de uma questão
        val q1 = qFase1.first()
        assertEquals("C", q1.correctLetter)
        assertEquals(5, q1.alternatives.size)
        assertTrue(q1.legalBasis.isNotEmpty())
        assertTrue(q1.wrongAlternativesReasons.isNotEmpty())
    }

    @Test
    fun editalPhasesProgressionTracking() = runBlocking {
        repository.ensureSeeded()

        val allPhasesInitial = repository.getAllPhases().first()
        assertTrue("Deve conter fases cadastradas para o edital Futuro Policial", allPhasesInitial.isNotEmpty())

        val initialCompleted = allPhasesInitial.count { it.completed }
        assertEquals(0, initialCompleted)

        // Simula aprovação na fase 1 de português com 80% (>= 70%)
        val (passed, nextId) = repository.savePhaseResult(
            disciplineId = "lingua_portuguesa",
            phaseId = "portugues_fase_1",
            scorePercent = 80,
            durationSeconds = 120,
            totalQuestions = 20,
            correctCount = 16
        )
        assertTrue(passed)
        assertEquals("portugues_fase_2", nextId)

        val allPhasesAfter = repository.getAllPhases().first()
        val completedAfter = allPhasesAfter.count { it.completed }
        assertEquals(1, completedAfter)

        val portFase2 = allPhasesAfter.first { it.id == "portugues_fase_2" }
        assertTrue("Fase 2 de português deve estar desbloqueada", portFase2.isUnlocked)
    }

    @Test
    fun cadernoDeErrosDaoDirectVerification() = runBlocking {
        val errorDao = database.cadernoDeErrosDao()

        val erro = CadernoDeErros(
            questionId = "penal_q1",
            disciplineId = "direito_penal",
            phaseId = "penal_fase_1",
            statement = "Em relação ao crime consumado e tentado...",
            chosenLetter = "B",
            correctLetter = "C",
            comentarioExplicativo = "A alternativa B confunde crime tentado com desistência voluntária.",
            fundamentacaoJuridica = "Artigo 14, II do Código Penal",
            artigoOuPrecedente = "CP, art. 14, II"
        )

        val id = errorDao.insertCadernoErro(erro)
        assertTrue(id > 0)

        val unresolved = errorDao.getUnresolvedMistakesSync()
        assertTrue(unresolved.any { it.questionId == "penal_q1" })
        val item = unresolved.first { it.questionId == "penal_q1" }
        assertEquals("Artigo 14, II do Código Penal", item.fundamentacaoJuridica)
        assertEquals("A alternativa B confunde crime tentado com desistência voluntária.", item.comentarioExplicativo)

        // Marcar como resolvido
        errorDao.markMistakeResolved("penal_q1")
        val unresolvedAfter = errorDao.getUnresolvedMistakesSync()
        assertFalse(unresolvedAfter.any { it.questionId == "penal_q1" })
    }

    @Test
    fun cadernoDeErrosListingAndDeletion() = runBlocking {
        repository.ensureSeeded()

        repository.recordWrongAnswer(
            questionId = "penal_q1",
            chosenLetter = "A",
            correctLetter = "C",
            disciplineId = "direito_penal",
            phaseId = "penal_fase_1"
        )

        val allErrors = repository.getAllCadernoDeErros().first()
        assertTrue("Deve conter questões cadastradas no Caderno de Erros", allErrors.isNotEmpty())

        val firstError = allErrors.first()
        assertTrue(firstError.statement.isNotEmpty())
        assertTrue(firstError.fundamentacaoJuridica.isNotEmpty())
        assertTrue(firstError.comentarioExplicativo.isNotEmpty())

        // Test deletion of mistake
        val initialSize = allErrors.size
        repository.deleteCadernoErro(firstError)

        val errorsAfterDelete = repository.getAllCadernoDeErros().first()
        assertEquals(initialSize - 1, errorsAfterDelete.size)
        assertFalse(errorsAfterDelete.any { it.questionId == firstError.questionId })
    }

    @Test
    fun cadernoDeErrosPreservesDisciplineAndPhaseAcrossReinitialization() = runBlocking {
        repository.ensureSeeded()

        // Registra erro em Língua Portuguesa
        repository.recordWrongAnswer(
            questionId = "port_q1",
            chosenLetter = "A",
            correctLetter = "C",
            disciplineId = "lingua_portuguesa",
            phaseId = "portugues_fase_1"
        )

        // Registra erro em Direito Penal
        repository.recordWrongAnswer(
            questionId = "penal_q1",
            chosenLetter = "A",
            correctLetter = "C",
            disciplineId = "direito_penal",
            phaseId = "penal_fase_1"
        )

        // Simula reabertura do aplicativo
        repository.ensureSeeded()

        val errors = repository.getAllCadernoDeErros().first()
        val portError = errors.firstOrNull { it.questionId == "port_q1" }
        assertNotNull("Erro de Português deve estar presente", portError)
        assertEquals("lingua_portuguesa", portError?.disciplineId)
        assertEquals("portugues_fase_1", portError?.phaseId)

        val penalError = errors.firstOrNull { it.questionId == "penal_q1" }
        assertNotNull("Erro de Direito Penal deve estar presente", penalError)
        assertEquals("direito_penal", penalError?.disciplineId)
        assertEquals("penal_fase_1", penalError?.phaseId)
    }

    @Test
    fun cadernoDeErrosSynchronizationWithQuestionFlag() = runBlocking {
        repository.ensureSeeded()

        // Initially no wrong questions
        val initialWrong = repository.getWrongQuestions().first()
        assertEquals(0, initialWrong.size)

        // Record wrong answer
        repository.recordWrongAnswer(
            questionId = "penal_q1",
            chosenLetter = "A",
            correctLetter = "C",
            disciplineId = "direito_penal",
            phaseId = "penal_fase_1"
        )

        // Verify synced: Caderno de Erros has it and Question has isInErrorNotebook = 1
        val wrongAfterRecord = repository.getWrongQuestions().first()
        assertEquals(1, wrongAfterRecord.size)
        assertEquals("penal_q1", wrongAfterRecord.first().questionId)
        assertTrue(wrongAfterRecord.first().isInErrorNotebook)

        val cadernoErrors = repository.getAllCadernoDeErros().first()
        assertEquals(1, cadernoErrors.size)

        // Delete error item
        val item = cadernoErrors.first()
        repository.deleteCadernoErro(item)

        // Verify both Caderno and Question flag are synchronized
        val wrongAfterDelete = repository.getWrongQuestions().first()
        assertEquals(0, wrongAfterDelete.size)
        val cadernoAfterDelete = repository.getAllCadernoDeErros().first()
        assertEquals(0, cadernoAfterDelete.size)

        // Record another and test clearAllCadernoDeErros
        repository.recordWrongAnswer(
            questionId = "port_q1",
            chosenLetter = "A",
            correctLetter = "C",
            disciplineId = "lingua_portuguesa",
            phaseId = "portugues_fase_1"
        )
        assertEquals(1, repository.getWrongQuestions().first().size)
        assertEquals(1, repository.getAllCadernoDeErros().first().size)

        repository.clearAllCadernoDeErros()
        assertEquals(0, repository.getWrongQuestions().first().size)
        assertEquals(0, repository.getAllCadernoDeErros().first().size)
    }

    @Test
    fun informaticaQuestionsAndPhasesIntegrity() = runBlocking {
        repository.ensureSeeded()

        val phases = repository.getPhasesByDiscipline("informatica").first()
        assertEquals("Informática deve possuir 5 fases", 5, phases.size)

        // Fase 1 deve estar desbloqueada, as demais bloqueadas
        assertTrue("Fase 1 deve estar desbloqueada", phases[0].isUnlocked)
        for (i in 1..4) {
            assertFalse("Fase ${i + 1} deve iniciar bloqueada", phases[i].isUnlocked)
        }

        // Verifica perguntas de cada fase (20 questões por fase = 100 no total)
        var totalQuestions = 0
        for (phase in phases) {
            val qList = repository.getQuestionsByPhase(phase.id).first()
            assertEquals("Cada fase de Informática deve conter 20 questões", 20, qList.size)
            totalQuestions += qList.size

            for (q in qList) {
                assertEquals("informatica", q.disciplineId)
                assertTrue(q.statement.isNotBlank())
                assertTrue(q.alternatives.isNotEmpty())
                assertTrue(q.correctLetter in listOf("A", "B", "C", "D", "E"))
                assertTrue(q.legalBasis.isNotBlank())
            }
        }
        assertEquals(100, totalQuestions)
    }

    @Test
    fun regra70MasteryCalculationTracking() = runBlocking {
        repository.ensureSeeded()

        val disciplines = repository.getAllDisciplines().first()
        val phasesInitial = repository.getAllPhases().first()

        // 1. Initial State: No phases completed
        val initialStats = com.example.model.Regra70Calculator.calculate(disciplines, phasesInitial)
        assertEquals(0, initialStats.masteredPhases)
        assertEquals(0, initialStats.masteryPercentage)
        assertEquals(70, initialStats.targetThreshold)
        assertFalse(initialStats.isTargetReached)

        // 2. Complete Phase with 60% (< 70% rule): Must NOT count as mastered
        repository.savePhaseResult(
            disciplineId = "direito_penal",
            phaseId = "penal_fase_1",
            scorePercent = 60,
            durationSeconds = 80,
            totalQuestions = 10,
            correctCount = 6
        )

        val phasesAfterFail = repository.getAllPhases().first()
        val statsAfterFail = com.example.model.Regra70Calculator.calculate(disciplines, phasesAfterFail)
        assertEquals("Fase com 60% não deve ser computada como dominada na regra dos 70%", 0, statsAfterFail.masteredPhases)
        assertEquals(0, statsAfterFail.masteryPercentage)

        // 3. Complete Phase with 80% (>= 70% rule): Must count as mastered
        repository.savePhaseResult(
            disciplineId = "direito_penal",
            phaseId = "penal_fase_1",
            scorePercent = 80,
            durationSeconds = 90,
            totalQuestions = 10,
            correctCount = 8
        )

        val phasesAfterPass = repository.getAllPhases().first()
        val statsAfterPass = com.example.model.Regra70Calculator.calculate(disciplines, phasesAfterPass)
        assertEquals(1, statsAfterPass.masteredPhases)
        assertTrue(statsAfterPass.masteryPercentage > 0)
        assertTrue("Aproveitamento médio deve ser maior ou igual a 70%", statsAfterPass.averageScoreAttempted >= 70)
        assertTrue(statsAfterPass.disciplinesMastery.isNotEmpty())

        val penalDisciplineStats = statsAfterPass.disciplinesMastery.first { it.disciplineId == "direito_penal" }
        assertEquals(1, penalDisciplineStats.masteredPhases)
        assertTrue(penalDisciplineStats.masteryPercentage > 0)
    }

    @Test
    fun vadeMecumIndexAndReaderStateVerification() {
        val sections = com.example.ui.pdf.VadeMecumIndex.sections
        assertTrue("Vade Mecum deve conter seções indexadas", sections.size >= 25)

        // Verifica legislação essencial para concursos policiais
        val cf = sections.firstOrNull { it.title.contains("Constituição", ignoreCase = true) }
        assertNotNull("Constituição Federal deve constar no Vade Mecum", cf)
        assertEquals(11, cf?.page)

        val cp = sections.firstOrNull { it.title == "Código Penal" }
        assertNotNull("Código Penal deve constar no Vade Mecum", cp)
        assertEquals(321, cp?.page)

        val cpp = sections.firstOrNull { it.title == "Código de Processo Penal" }
        assertNotNull("Código de Processo Penal deve constar no Vade Mecum", cpp)
        assertEquals(372, cpp?.page)

        val drogas = sections.firstOrNull { it.title == "Lei Antidrogas" }
        assertNotNull("Lei Antidrogas deve constar no Vade Mecum", drogas)
        assertEquals(690, drogas?.page)

        // Filtro por termo
        val penalFiltered = com.example.ui.pdf.VadeMecumIndex.filter("penal")
        assertTrue("Filtro por penal deve retornar leis penais", penalFiltered.isNotEmpty())

        // Teste do PdfReaderState
        val state = com.example.ui.pdf.PdfReaderState(initialPage = 1, initialNightMode = true)
        assertEquals(1, state.currentPage)
        assertTrue(state.isNightMode)

        state.jumpToPage(321)
        assertEquals(321, state.currentPage)

        state.nextPage()
        assertEquals(322, state.currentPage)

        state.prevPage()
        assertEquals(321, state.currentPage)

        state.toggleNightMode()
        assertFalse(state.isNightMode)
    }

    @Test
    fun patenteHierarchyOrderAndExactNomenclatureVerification() {
        val expectedHierarchy = listOf(
            "Recruta",
            "Soldado",
            "Cabo",
            "3º Sargento",
            "2º Sargento",
            "1º Sargento",
            "Subtenente",
            "Aspirante a Oficial",
            "2º Tenente",
            "1º Tenente",
            "Capitão",
            "Major",
            "Tenente-Coronel",
            "Coronel",
            "General de Brigada",
            "General de Divisão",
            "General de Exército",
            "Marechal"
        )

        val actualHierarchy = com.example.model.PatenteExercitoBrasileiro.hierarquiaOrdenada.map { it.titulo }
        assertEquals(expectedHierarchy.size, actualHierarchy.size)
        assertEquals(expectedHierarchy, actualHierarchy)

        // Verificações explícitas dos requisitos:
        // Aspirante a Oficial antes de 2º Tenente, e 2º Tenente antes de 1º Tenente
        val aspiranteIdx = actualHierarchy.indexOf("Aspirante a Oficial")
        val segundoTenenteIdx = actualHierarchy.indexOf("2º Tenente")
        val primeiroTenenteIdx = actualHierarchy.indexOf("1º Tenente")

        assertTrue("Aspirante a Oficial deve vir antes de 2º Tenente", aspiranteIdx < segundoTenenteIdx)
        assertTrue("2º Tenente deve vir antes de 1º Tenente", segundoTenenteIdx < primeiroTenenteIdx)

        // Ordinais obrigatórios (sem 1 tenente ou 2 tenente)
        assertTrue(actualHierarchy.contains("1º Tenente"))
        assertTrue(actualHierarchy.contains("2º Tenente"))
        assertFalse(actualHierarchy.contains("1 Tenente"))
        assertFalse(actualHierarchy.contains("2 Tenente"))
        assertFalse(actualHierarchy.contains("1 tenente"))
        assertFalse(actualHierarchy.contains("2 tenente"))

        // Marechal é o último posto
        assertEquals("Marechal", actualHierarchy.last())
        assertEquals("Marechal", com.example.model.PatenteExercitoBrasileiro.MARECHAL.titulo)
    }

    @Test
    fun linearRankPromotionAndMaxRankClamping() {
        val hierarquia = com.example.model.PatenteExercitoBrasileiro.hierarquiaOrdenada
        val dummyDisciplines = listOf(
            com.example.data.db.entity.DisciplineEntity(
                disciplineId = "direito_penal",
                categoryId = "juridica",
                title = "Direito Penal",
                shortName = "DP",
                description = "Direito Penal para Concursos",
                iconName = "gavel",
                displayOrder = 1
            )
        )

        // 1. Zero fases vencidas = Recruta (próxima: Soldado)
        val initialPhases = listOf(
            com.example.data.db.entity.PhaseEntity(
                id = "p1",
                disciplineId = "direito_penal",
                phaseNumber = 1,
                title = "Fase 1",
                subtitle = "Sub 1",
                focusDescription = "Foco",
                isUnlocked = true,
                completed = false
            )
        )
        val progress0 = com.example.model.PatenteProgressoCalculator.calcular(initialPhases, dummyDisciplines)
        assertEquals(com.example.model.PatenteExercitoBrasileiro.RECRUTA, progress0.patenteInfo.patenteAtual)
        assertEquals(com.example.model.PatenteExercitoBrasileiro.SOLDADO, progress0.patenteInfo.proximaPatente)
        assertFalse(progress0.patenteInfo.isMaxPatente)
        assertEquals(0, progress0.fasesVencidas.size)
        assertEquals(1, progress0.fasesAbertas.size)

        // 2. Fases apenas abertas NÃO promovem patente
        val openPhases = (1..5).map { i ->
            com.example.data.db.entity.PhaseEntity(
                id = "p$i",
                disciplineId = "direito_penal",
                phaseNumber = i,
                title = "Fase $i",
                subtitle = "Sub $i",
                focusDescription = "Foco",
                isUnlocked = true,
                completed = false
            )
        }
        val progressAbertas = com.example.model.PatenteProgressoCalculator.calcular(openPhases, dummyDisciplines)
        assertEquals("Fases abertas não devem promover patente", com.example.model.PatenteExercitoBrasileiro.RECRUTA, progressAbertas.patenteInfo.patenteAtual)
        assertEquals(0, progressAbertas.fasesVencidas.size)
        assertEquals(5, progressAbertas.fasesAbertas.size)

        // 3. Promoção linear: cada fase vencida avança exatamente 1 patente
        for (fasesVencidas in 1..17) {
            val phasesList = (1..fasesVencidas).map { i ->
                com.example.data.db.entity.PhaseEntity(
                    id = "p$i",
                    disciplineId = "direito_penal",
                    phaseNumber = i,
                    title = "Fase $i",
                    subtitle = "Sub $i",
                    focusDescription = "Foco",
                    isUnlocked = true,
                    completed = true,
                    bestScorePercent = 80
                )
            }
            val prog = com.example.model.PatenteProgressoCalculator.calcular(phasesList, dummyDisciplines)
            val expectedRank = hierarquia[fasesVencidas]
            assertEquals("Promoção linear para $fasesVencidas fases", expectedRank, prog.patenteInfo.patenteAtual)
            if (fasesVencidas < 17) {
                assertEquals(hierarquia[fasesVencidas + 1], prog.patenteInfo.proximaPatente)
                assertFalse(prog.patenteInfo.isMaxPatente)
            } else {
                // 17 fases = Marechal
                assertTrue("Deve indicar que atingiu a patente máxima", prog.patenteInfo.isMaxPatente)
                assertEquals(null, prog.patenteInfo.proximaPatente)
                assertEquals("Patente máxima alcançada", prog.patenteInfo.mensagemStatus)
                assertTrue(prog.patenteInfo.criterioNecessario.contains("Patente máxima alcançada"))
            }
        }

        // 4. Se houver mais fases do que patentes (ex: 25 fases vencidas)
        val excessivePhases = (1..25).map { i ->
            com.example.data.db.entity.PhaseEntity(
                id = "p$i",
                disciplineId = "direito_penal",
                phaseNumber = i,
                title = "Fase $i",
                subtitle = "Sub $i",
                focusDescription = "Foco",
                isUnlocked = true,
                completed = true,
                bestScorePercent = 85
            )
        }
        val progExcess = com.example.model.PatenteProgressoCalculator.calcular(excessivePhases, dummyDisciplines)
        assertEquals("Marechal deve ser o limite máximo", com.example.model.PatenteExercitoBrasileiro.MARECHAL, progExcess.patenteInfo.patenteAtual)
        assertTrue(progExcess.patenteInfo.isMaxPatente)
        assertEquals(null, progExcess.patenteInfo.proximaPatente)
        assertEquals("Patente máxima alcançada", progExcess.patenteInfo.mensagemStatus)
        assertTrue(progExcess.patenteInfo.criterioNecessario.contains("progressão máxima"))
    }

    @Test
    fun fasesVencidasAndAbertasStateMigrationAndAdminReset() = runBlocking {
        repository.ensureSeeded()

        // Estado inicial
        var allPhases = repository.getAllPhases().first()
        val disciplines = repository.getAllDisciplines().first()
        var prog = com.example.model.PatenteProgressoCalculator.calcular(allPhases, disciplines)

        assertEquals(0, prog.fasesVencidas.size)
        assertTrue("Deve haver fases abertas inicialmente", prog.fasesAbertas.isNotEmpty())
        assertEquals(com.example.model.PatenteExercitoBrasileiro.RECRUTA, prog.patenteInfo.patenteAtual)

        // 1. Ao concluir uma fase aberta com >= 70%, ela deve migrar automaticamente para Fases Vencidas
        val (passed, _) = repository.savePhaseResult(
            disciplineId = "lingua_portuguesa",
            phaseId = "portugues_fase_1",
            scorePercent = 85,
            durationSeconds = 120,
            totalQuestions = 20,
            correctCount = 17
        )
        assertTrue(passed)

        allPhases = repository.getAllPhases().first()
        prog = com.example.model.PatenteProgressoCalculator.calcular(allPhases, disciplines)

        assertEquals("Fase concluída deve estar em fasesVencidas", 1, prog.fasesVencidas.size)
        val vencida = prog.fasesVencidas.first()
        assertEquals("portugues_fase_1", vencida.id)
        assertTrue(vencida.isVencida)
        assertFalse(vencida.isAberta)
        assertNotNull(vencida.dataConclusaoFormatada)

        // A fase vencida promove de Recruta para Soldado
        assertEquals(com.example.model.PatenteExercitoBrasileiro.SOLDADO, prog.patenteInfo.patenteAtual)
        assertEquals(com.example.model.PatenteExercitoBrasileiro.CABO, prog.patenteInfo.proximaPatente)

        // A próxima fase (portugues_fase_2) agora foi liberada e está em fasesAbertas
        assertTrue(prog.fasesAbertas.any { it.id == "portugues_fase_2" })

        // 2. Não permitir que uma fase vencida volte para aberta em tentativa subsequente com nota menor
        repository.savePhaseResult(
            disciplineId = "lingua_portuguesa",
            phaseId = "portugues_fase_1",
            scorePercent = 40, // Reprovou na repetição
            durationSeconds = 50,
            totalQuestions = 20,
            correctCount = 8
        )
        allPhases = repository.getAllPhases().first()
        prog = com.example.model.PatenteProgressoCalculator.calcular(allPhases, disciplines)

        val vencidaAinda = prog.fasesVencidas.firstOrNull { it.id == "portugues_fase_1" }
        assertNotNull("Fase vencida não pode regredir para aberta", vencidaAinda)
        assertEquals(com.example.model.PatenteExercitoBrasileiro.SOLDADO, prog.patenteInfo.patenteAtual)

        // 3. Ação administrativa de reset restaura o estado inicial do concurso
        repository.resetPhasesAdmin()

        allPhases = repository.getAllPhases().first()
        prog = com.example.model.PatenteProgressoCalculator.calcular(allPhases, disciplines)

        assertEquals("Após reset administrativo, não deve haver fases vencidas", 0, prog.fasesVencidas.size)
        assertEquals("Após reset, volta a Recruta", com.example.model.PatenteExercitoBrasileiro.RECRUTA, prog.patenteInfo.patenteAtual)
        assertEquals(com.example.model.PatenteExercitoBrasileiro.SOLDADO, prog.patenteInfo.proximaPatente)
    }

    @Test
    fun testLoginInitialStateAndNavigation() {
        // App must start on Screen.Login initially, NOT on Screen.Home directly
        val initialState = com.example.viewmodel.QuizUiState()
        assertEquals(com.example.model.Screen.Login, initialState.screen)

        // After login success, screen transitions to Screen.Home
        val loggedInState = initialState.copy(screen = com.example.model.Screen.Home)
        assertEquals(com.example.model.Screen.Home, loggedInState.screen)
    }

    @Test
    fun testUserAuthenticationAndProfiles() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val userManager = com.example.data.UserManager(context)

        // 1. Contas de teste prontas
        val presets = userManager.getPresetTestAccounts()
        assertTrue("Deve haver contas de teste prontas", presets.isNotEmpty())
        assertTrue("Deve ter conta admin", presets.any { it.role == com.example.model.UserRole.ADMIN })
        assertTrue("Deve ter conta usuario", presets.any { it.role == com.example.model.UserRole.USUARIO })

        // 2. Login correto com perfil Admin (Perfil 1)
        val adminResult = userManager.authenticate("admin@policia.gov.br", "admin123")
        assertTrue("Login de Admin deve ter sucesso", adminResult is com.example.data.UserAuthResult.Success)
        val adminUser = (adminResult as com.example.data.UserAuthResult.Success).user
        assertEquals("Comandante Silva", adminUser.name)
        assertEquals(com.example.model.UserRole.ADMIN, adminUser.role)

        // 3. Login correto com perfil Concurseiro (Perfil 2)
        val userResult = userManager.authenticate("recruta@policia.gov.br", "recruta123")
        assertTrue("Login de Usuário deve ter sucesso", userResult is com.example.data.UserAuthResult.Success)
        val normalUser = (userResult as com.example.data.UserAuthResult.Success).user
        assertEquals("Agente Santos", normalUser.name)
        assertEquals(com.example.model.UserRole.USUARIO, normalUser.role)

        // 4. Credenciais erradas mostram exatamente 'E-mail ou senha incorretos'
        val wrongResult = userManager.authenticate("admin@policia.gov.br", "senha_errada")
        assertTrue("Senha errada deve falhar", wrongResult is com.example.data.UserAuthResult.Failure)
        assertEquals("E-mail ou senha incorretos", (wrongResult as com.example.data.UserAuthResult.Failure).message)

        val nonExistentResult = userManager.authenticate("fantasma@policia.gov.br", "123456")
        assertTrue("Usuário inexistente deve falhar", nonExistentResult is com.example.data.UserAuthResult.Failure)
        assertEquals("E-mail ou senha incorretos", (nonExistentResult as com.example.data.UserAuthResult.Failure).message)

        // 5. Cadastro de novo usuário
        val newEmail = "delegado.teste@policia.gov.br"
        val registerResult = userManager.registerUser(
            name = "Delegado Teste",
            email = newEmail,
            password = "senhaSegura123",
            role = com.example.model.UserRole.ADMIN
        )
        assertTrue("Cadastro deve ter sucesso", registerResult is com.example.data.UserAuthResult.Success)

        // 6. Novo usuário cadastrado consegue logar normalmente
        val loginNewResult = userManager.authenticate(newEmail, "senhaSegura123")
        assertTrue("Novo usuário deve conseguir logar", loginNewResult is com.example.data.UserAuthResult.Success)
        val loggedNewUser = (loginNewResult as com.example.data.UserAuthResult.Success).user
        assertEquals("Delegado Teste", loggedNewUser.name)
        assertEquals(com.example.model.UserRole.ADMIN, loggedNewUser.role)

        // 7. Perfil salvo na sessão ativa
        val currentSessionUser = userManager.getCurrentUser()
        assertNotNull("Deve haver usuário na sessão ativa", currentSessionUser)
        assertEquals(newEmail, currentSessionUser?.email)
        assertEquals(com.example.model.UserRole.ADMIN, currentSessionUser?.role)
    }

    @Test
    fun testPasso3RoleDifferentiationAndLogout() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val userManager = com.example.data.UserManager(context)
        val viewModel = com.example.viewmodel.QuizViewModel(
            repository = repository,
            userManager = userManager
        )

        // 1. Initial State: Screen.Login
        assertEquals(com.example.model.Screen.Login, viewModel.uiState.value.screen)

        // 2. Login as Perfil 1 (Admin)
        val adminError = viewModel.login("admin@policia.gov.br", "admin123")
        assertEquals(null, adminError)
        assertEquals(com.example.model.Screen.Home, viewModel.uiState.value.screen)
        val loggedAdmin = viewModel.uiState.value.currentUser
        assertNotNull(loggedAdmin)
        assertEquals("Comandante Silva", loggedAdmin?.name)
        assertEquals("admin@policia.gov.br", loggedAdmin?.email)
        assertEquals(com.example.model.UserRole.ADMIN, loggedAdmin?.role)

        // Perfil 1 tem acesso à listagem completa de usuários para gestão
        val allUsers = viewModel.getAllUsers()
        assertTrue("Admin deve ter acesso à lista de usuários cadastrados", allUsers.size >= 3)
        assertTrue(allUsers.any { it.email == "admin@policia.gov.br" })
        assertTrue(allUsers.any { it.email == "recruta@policia.gov.br" })

        // 3. Test Logout from Perfil 1
        viewModel.logout()
        assertEquals(com.example.model.Screen.Login, viewModel.uiState.value.screen)
        assertEquals(null, viewModel.uiState.value.currentUser)
        assertEquals(null, userManager.getCurrentUser())

        // 4. Login as Perfil 2 (Usuário Concurseiro)
        val userError = viewModel.login("recruta@policia.gov.br", "recruta123")
        assertEquals(null, userError)
        assertEquals(com.example.model.Screen.Home, viewModel.uiState.value.screen)
        val loggedUser = viewModel.uiState.value.currentUser
        assertNotNull(loggedUser)
        assertEquals("Agente Santos", loggedUser?.name)
        assertEquals("recruta@policia.gov.br", loggedUser?.email)
        assertEquals(com.example.model.UserRole.USUARIO, loggedUser?.role)

        // 5. Test Logout from Perfil 2
        viewModel.logout()
        assertEquals(com.example.model.Screen.Login, viewModel.uiState.value.screen)
        assertEquals(null, viewModel.uiState.value.currentUser)
        assertEquals(null, userManager.getCurrentUser())
    }
}


