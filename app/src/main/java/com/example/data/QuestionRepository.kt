package com.example.data

import com.example.data.db.AppDatabase
import com.example.data.db.entity.CadernoDeErros
import com.example.data.db.entity.CategoryEntity
import com.example.data.db.entity.DisciplineEntity
import com.example.data.db.entity.PhaseEntity
import com.example.data.db.entity.ProgressRecordEntity
import com.example.data.db.entity.QuestionEntity
import com.example.data.db.entity.UserMistakeEntity
import com.example.data.seed.InformaticaQuestionsSeed
import com.example.data.seed.PenalQuestionsSeed
import com.example.data.seed.PortugueseQuestionsSeed
import com.example.data.seed.penal.QuestoesPenalFase1
import com.example.data.seed.portugues.QuestoesPortugues
import com.example.data.repository.SimuladoQuestionRepository
import com.example.model.Alternative
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext

class QuestionRepository(
    private val database: AppDatabase,
    private val context: android.content.Context? = null
) : SimuladoQuestionRepository {
    private val categoryDao = database.categoryDao()
    private val disciplineDao = database.disciplineDao()
    private val phaseDao = database.phaseDao()
    private val questionDao = database.questionDao()
    private val progressRecordDao = database.progressRecordDao()
    private val userMistakeDao = database.userMistakeDao()
    private val cadernoDeErrosDao = database.cadernoDeErrosDao()
    val offlineManager = OfflineQuestionPersistenceManager(database, context)

    override fun getAllDisciplines(): Flow<List<DisciplineEntity>> =
        disciplineDao.getAllDisciplines()

    override fun getDiscipline(disciplineId: String): Flow<DisciplineEntity?> =
        disciplineDao.getDiscipline(disciplineId)

    override suspend fun getDisciplineSync(disciplineId: String): DisciplineEntity? =
        withContext(Dispatchers.IO) {
            disciplineDao.getDisciplineSync(disciplineId)
        }

    override fun getPhasesByDiscipline(disciplineId: String): Flow<List<PhaseEntity>> =
        phaseDao.getPhasesByDiscipline(disciplineId)

    fun getAllPhases(): Flow<List<PhaseEntity>> =
        phaseDao.getAllPhases()

    fun getAllProgressRecords(): Flow<List<ProgressRecordEntity>> =
        progressRecordDao.getAllRecords()

    suspend fun resetPhasesAdmin() = withContext(Dispatchers.IO) {
        phaseDao.resetAllPhasesAdmin()
    }

    override fun getPhase(phaseId: String): Flow<PhaseEntity?> =
        phaseDao.getPhase(phaseId)

    override suspend fun getPhaseSync(phaseId: String): PhaseEntity? =
        withContext(Dispatchers.IO) {
            phaseDao.getPhaseSync(phaseId)
        }

    override fun getQuestionsByPhase(phaseId: String): Flow<List<QuestionEntity>> =
        questionDao.getQuestionsByPhase(phaseId)

    override suspend fun getQuestionsByPhaseSync(phaseId: String): List<QuestionEntity> =
        withContext(Dispatchers.IO) {
            questionDao.getQuestionsByPhaseSync(phaseId)
        }

    override fun getQuestionsByDiscipline(disciplineId: String): Flow<List<QuestionEntity>> =
        questionDao.getQuestionsByDiscipline(disciplineId)

    override suspend fun getQuestionsByDisciplineSync(disciplineId: String): List<QuestionEntity> =
        withContext(Dispatchers.IO) {
            questionDao.getQuestionsByDisciplineSync(disciplineId)
        }

    override fun getAllQuestions(): Flow<List<QuestionEntity>> =
        questionDao.getAllQuestions()

    override suspend fun getAllQuestionsSync(): List<QuestionEntity> =
        withContext(Dispatchers.IO) {
            questionDao.getAllQuestionsSync()
        }

    override suspend fun getRandomQuestionsForDiscipline(disciplineId: String, limit: Int): List<QuestionEntity> =
        withContext(Dispatchers.IO) {
            questionDao.getRandomQuestionsByDiscipline(disciplineId, limit)
        }

    override suspend fun getRandomQuestions(disciplineId: String?, limit: Int): List<QuestionEntity> =
        withContext(Dispatchers.IO) {
            if (disciplineId.isNullOrBlank() || disciplineId == "misto_geral") {
                questionDao.getRandomQuestionsAllDisciplines(limit)
            } else {
                questionDao.getRandomQuestionsByDiscipline(disciplineId, limit)
            }
        }

    override fun getWrongQuestionsByDiscipline(disciplineId: String): Flow<List<QuestionEntity>> =
        questionDao.getWrongQuestionsByDiscipline(disciplineId)

    override fun getWrongQuestions(): Flow<List<QuestionEntity>> =
        questionDao.getWrongQuestions()

    fun getWrongQuestionsCount(): Flow<Int> =
        questionDao.getWrongQuestionsCount()

    fun getAllMistakes(): Flow<List<UserMistakeEntity>> =
        userMistakeDao.getAllMistakes()

    fun getUnresolvedMistakes(): Flow<List<UserMistakeEntity>> =
        userMistakeDao.getUnresolvedMistakes()

    override fun getCadernoDeErros(): Flow<List<CadernoDeErros>> =
        cadernoDeErrosDao.getUnresolvedMistakes()

    fun getAllCadernoDeErros(): Flow<List<CadernoDeErros>> =
        cadernoDeErrosDao.getAllMistakes()

    fun getCadernoDeErrosCount(): Flow<Int> =
        cadernoDeErrosDao.getUnresolvedCount()

    override suspend fun getQuestionById(questionId: String): QuestionEntity? =
        withContext(Dispatchers.IO) {
            questionDao.getQuestionById(questionId)
        }

    override suspend fun insertQuestions(questions: List<QuestionEntity>): Unit =
        withContext(Dispatchers.IO) {
            questionDao.insertQuestions(questions)
        }

    override suspend fun recordAnswer(
        questionId: String,
        chosenLetter: String,
        isCorrect: Boolean,
        disciplineId: String,
        phaseId: String
    ): Unit = withContext(Dispatchers.IO) {
        context?.let { ctx ->
            MedalhasManager.getInstance(ctx).recordAnswer(isCorrect)
        }
        if (isCorrect) {
            recordCorrectAnswer(questionId)
        } else {
            recordWrongAnswer(
                questionId = questionId,
                chosenLetter = chosenLetter,
                correctLetter = "",
                disciplineId = disciplineId,
                phaseId = phaseId
            )
        }
    }

    override suspend fun recordWrongAnswer(
        questionId: String,
        chosenLetter: String,
        correctLetter: String,
        disciplineId: String,
        phaseId: String
    ): Unit = withContext(Dispatchers.IO) {
        questionDao.recordWrongAnswer(questionId)
        val question = questionDao.getQuestionById(questionId)

        val actualChosen = chosenLetter
        val actualCorrect = when {
            correctLetter.isNotBlank() -> correctLetter
            question != null -> question.correctLetter
            else -> ""
        }
        val actualDiscipline = when {
            disciplineId.isNotBlank() -> disciplineId
            question != null -> question.disciplineId
            else -> ""
        }
        val actualPhase = when {
            phaseId.isNotBlank() -> phaseId
            question != null -> question.phaseId
            else -> ""
        }
        val commentary = question?.wrongAlternativesReasons?.get(actualChosen)
            ?: question?.legalBasis
            ?: "Aprofunde a leitura dos artigos e jurisprudência desta questão."
        val legalBasis = question?.legalBasis ?: ""
        val legalArticle = question?.legalArticleOrPrecedent ?: ""
        val statement = question?.statement ?: ""

        userMistakeDao.insertMistake(
            UserMistakeEntity(
                questionId = questionId,
                disciplineId = actualDiscipline,
                phaseId = actualPhase,
                chosenLetter = actualChosen,
                correctLetter = actualCorrect,
                comentarioExplicativo = commentary,
                fundamentacaoJuridica = legalBasis
            )
        )

        cadernoDeErrosDao.insertCadernoErro(
            CadernoDeErros(
                questionId = questionId,
                disciplineId = actualDiscipline,
                phaseId = actualPhase,
                statement = statement,
                chosenLetter = actualChosen,
                correctLetter = actualCorrect,
                comentarioExplicativo = commentary,
                fundamentacaoJuridica = legalBasis,
                artigoOuPrecedente = legalArticle
            )
        )
    }

    override suspend fun removeWrongAnswer(questionId: String): Unit = withContext(Dispatchers.IO) {
        context?.let { ctx ->
            MedalhasManager.getInstance(ctx).recordMistakeResolved()
        }
        questionDao.removeWrongAnswer(questionId)
        cadernoDeErrosDao.markMistakeResolved(questionId)
        userMistakeDao.markMistakeResolved(questionId)
    }

    override suspend fun toggleMistakeResolved(item: CadernoDeErros): Unit = withContext(Dispatchers.IO) {
        if (!item.isResolved) {
            removeWrongAnswer(item.questionId)
        } else {
            cadernoDeErrosDao.markMistakeUnresolved(item.questionId)
            questionDao.recordWrongAnswer(item.questionId)
        }
    }

    override suspend fun recordCorrectAnswer(questionId: String): Unit = withContext(Dispatchers.IO) {
        questionDao.recordCorrectAnswer(questionId)
    }

    override suspend fun savePhaseResult(
        disciplineId: String,
        phaseId: String,
        scorePercent: Int,
        durationSeconds: Long,
        totalQuestions: Int,
        correctCount: Int
    ): Pair<Boolean, String?> = withContext(Dispatchers.IO) {
        context?.let { ctx ->
            MedalhasManager.getInstance(ctx).recordSimuladoCompleted()
        }
        val isApproved = scorePercent >= 70

        // 1. Record session progress
        progressRecordDao.insertRecord(
            ProgressRecordEntity(
                disciplineId = disciplineId,
                phaseId = phaseId,
                scorePercent = scorePercent,
                correctCount = correctCount,
                totalCount = totalQuestions,
                durationSeconds = durationSeconds
            )
        )

        // 2. Update phase statistics
        phaseDao.recordPhaseResult(
            id = phaseId,
            scorePercent = scorePercent,
            durationSeconds = durationSeconds,
            completed = isApproved
        )

        // 3. 70% Rule progression: unlock the next phase and advanced phases in this discipline if approved
        var nextPhaseId: String? = null
        if (isApproved) {
            val phases = phaseDao.getPhasesByDisciplineSync(disciplineId)
            val currentPhase = phases.firstOrNull { it.id == phaseId }
            if (currentPhase != null) {
                val nextPhase = phases.firstOrNull { it.phaseNumber == currentPhase.phaseNumber + 1 }
                if (nextPhase != null) {
                    phaseDao.updatePhaseUnlock(nextPhase.id, true)
                    nextPhaseId = nextPhase.id
                }

                // Regra dos 70% para liberação de Fases Avançadas do Estudo (Fase 4 e Fase 5):
                // Ao aprovar na fase de consolidação (Fase 3) com >= 70% ou qualquer fase superior,
                // desbloqueia o acesso às Fases Avançadas desta matéria no edital
                if (currentPhase.phaseNumber >= 3) {
                    val advancedPhases = phases.filter { it.phaseNumber >= 4 && !it.isUnlocked }
                    if (advancedPhases.isNotEmpty()) {
                        phaseDao.updatePhasesUnlock(advancedPhases.map { it.id }, true)
                    }
                }
            }
        }

        Pair(isApproved, nextPhaseId)
    }

    override suspend fun updatePhaseUnlock(phaseId: String, isUnlocked: Boolean): Unit =
        withContext(Dispatchers.IO) {
            phaseDao.updatePhaseUnlock(phaseId, isUnlocked)
        }

    override suspend fun updatePhasesUnlock(phaseIds: List<String>, isUnlocked: Boolean): Unit =
        withContext(Dispatchers.IO) {
            if (phaseIds.isNotEmpty()) {
                phaseDao.updatePhasesUnlock(phaseIds, isUnlocked)
            }
        }

    override fun getProgressRecordsByDiscipline(disciplineId: String): Flow<List<ProgressRecordEntity>> =
        progressRecordDao.getRecordsByDiscipline(disciplineId)

    override suspend fun getProgressRecordsByDisciplineSync(disciplineId: String): List<ProgressRecordEntity> =
        withContext(Dispatchers.IO) {
            progressRecordDao.getRecordsByDisciplineSync(disciplineId)
        }

    override suspend fun deleteCadernoErro(item: CadernoDeErros): Unit = withContext(Dispatchers.IO) {
        cadernoDeErrosDao.deleteCadernoErro(item)
        questionDao.clearErrorNotebookFlag(item.questionId)
        userMistakeDao.markMistakeResolved(item.questionId)
    }

    override suspend fun clearAllCadernoDeErros(): Unit = withContext(Dispatchers.IO) {
        cadernoDeErrosDao.clearAll()
        questionDao.clearAllErrorNotebookFlags()
        userMistakeDao.markAllResolved()
    }

    override suspend fun persistDownloadedQuestions(disciplineId: String, questions: List<QuestionEntity>): Int =
        offlineManager.persistDownloadedQuestions(disciplineId, questions)

    override fun getDownloadedQuestionsCount(): Flow<Int> =
        questionDao.getDownloadedQuestionsCount()

    override suspend fun getDownloadedQuestionsCountSync(): Int =
        withContext(Dispatchers.IO) {
            questionDao.getDownloadedQuestionsCountSync()
        }

    override fun getDownloadedQuestionsByDiscipline(disciplineId: String): Flow<List<QuestionEntity>> =
        questionDao.getDownloadedQuestionsByDiscipline(disciplineId)

    override suspend fun getDownloadedQuestionsByDisciplineSync(disciplineId: String): List<QuestionEntity> =
        withContext(Dispatchers.IO) {
            questionDao.getDownloadedQuestionsByDisciplineSync(disciplineId)
        }

    override suspend fun verifyAndEnsureAllQuestionsPersistedOffline(): OfflineStorageSummary =
        offlineManager.verifyAndEnsureAllQuestionsPersistedOffline()

    override fun observeOfflineSummary(): Flow<OfflineStorageSummary> =
        offlineManager.observeOfflineSummary()

    suspend fun ensureSeeded() = withContext(Dispatchers.IO) {
        ensureDisciplinesImportanceOrder()
        if (categoryDao.getCategoryCount() > 0 && disciplineDao.getDisciplineCount() > 0 && questionDao.getQuestionCount() > 0) {
            val portugueseQuestions = questionDao.getQuestionsByPhaseSync("portugues_fase_1")
            if (portugueseQuestions.isEmpty()) {
                phaseDao.insertPhases(PortugueseQuestionsSeed.getPhases())
                questionDao.insertQuestions(PortugueseQuestionsSeed.getQuestions())
            }
            val penalQuestions = questionDao.getQuestionsByPhaseSync("penal_fase_1")
            if (penalQuestions.size < 23) {
                phaseDao.insertPhases(PenalQuestionsSeed.getPhases())
                questionDao.insertQuestions(PenalQuestionsSeed.getQuestions())
            }
            val informaticaQuestions = questionDao.getQuestionsByPhaseSync("info_fase_1")
            if (informaticaQuestions.size < 20) {
                phaseDao.insertPhases(InformaticaQuestionsSeed.getPhases())
                questionDao.insertQuestions(InformaticaQuestionsSeed.getQuestions())
            }
            loadDynamicDisciplineAssets()
            ensureCadernoDeErrosInitialData()
            offlineManager.verifyAndEnsureAllQuestionsPersistedOffline()
            return@withContext
        }

        // Categories
        val category = CategoryEntity(
            categoryId = "bloco_geral_agente",
            title = "Futuro Policial (Carreiras Policiais)",
            subtitle = "11 Disciplinas Oficiais - Padrão Cebraspe",
            displayOrder = 1
        )
        categoryDao.insertCategories(listOf(category))

        // 11 Disciplinas Oficiais organizadas por ordem tática de importância
        // 1º Língua Portuguesa (Base eliminatória e maior peso no concurso)
        val disciplines = listOf(
            DisciplineEntity(
                disciplineId = "lingua_portuguesa",
                categoryId = category.categoryId,
                title = "Língua Portuguesa",
                shortName = "Português",
                description = "Interpretação textual, Sintaxe do período, Crase, Regência e Pontuação",
                iconName = "auto_stories",
                displayOrder = 1
            ),
            DisciplineEntity(
                disciplineId = "direito_penal",
                categoryId = category.categoryId,
                title = "Direito Penal",
                shortName = "Penal",
                description = "Teoria do Crime, Ilicitude, Crimes contra o Patrimônio e Adm. Pública",
                iconName = "gavel",
                displayOrder = 2
            ),
            DisciplineEntity(
                disciplineId = "direito_processual_penal",
                categoryId = category.categoryId,
                title = "Direito Processual Penal",
                shortName = "Proc. Penal",
                description = "Inquérito Policial, Ação Penal, Prisão em Flagrante e Provas",
                iconName = "shield",
                displayOrder = 3
            ),
            DisciplineEntity(
                disciplineId = "direito_constitucional",
                categoryId = category.categoryId,
                title = "Direito Constitucional",
                shortName = "Const.",
                description = "Art. 5º Direitos Fundamentais, Segurança Pública (Art. 144) e Remédios",
                iconName = "account_balance",
                displayOrder = 4
            ),
            DisciplineEntity(
                disciplineId = "direito_administrativo",
                categoryId = category.categoryId,
                title = "Direito Administrativo",
                shortName = "Adm.",
                description = "Poderes Administrativos, Responsabilidade Civil do Estado e Improbidade",
                iconName = "business_center",
                displayOrder = 5
            ),
            DisciplineEntity(
                disciplineId = "legislacao_extravagante",
                categoryId = category.categoryId,
                title = "Legislação Extravagante",
                shortName = "Legislação",
                description = "Desarmamento (Lei 10.826), Abuso de Autoridade (13.869) e Drogas (11.343)",
                iconName = "menu_book",
                displayOrder = 6
            ),
            DisciplineEntity(
                disciplineId = "informatica",
                categoryId = category.categoryId,
                title = "Informática",
                shortName = "Informática",
                description = "Segurança da Informação, Redes, Malwares, Nuvem e Sistemas Operacionais",
                iconName = "computer",
                displayOrder = 7
            ),
            DisciplineEntity(
                disciplineId = "raciocinio_logico",
                categoryId = category.categoryId,
                title = "Raciocínio Lógico",
                shortName = "R. Lógico",
                description = "Lógica Proposicional, Equivalências, Negações, Tabelas-Verdade e Diagramas",
                iconName = "psychology",
                displayOrder = 8
            ),
            DisciplineEntity(
                disciplineId = "estatistica",
                categoryId = category.categoryId,
                title = "Estatística",
                shortName = "Estatística",
                description = "Medidas de tendência central, Dispersão, Probabilidade e Amostragem",
                iconName = "analytics",
                displayOrder = 9
            ),
            DisciplineEntity(
                disciplineId = "contabilidade",
                categoryId = category.categoryId,
                title = "Contabilidade e Arquivologia",
                shortName = "Contabilidade",
                description = "Balanço Patrimonial, DRE, Livros Contábeis e Gestão de Documentos",
                iconName = "receipt_long",
                displayOrder = 10
            ),
            DisciplineEntity(
                disciplineId = "atualidades",
                categoryId = category.categoryId,
                title = "Atualidades (Segurança Pública)",
                shortName = "Atualidades",
                description = "Políticas Públicas de Segurança, Inteligência Policial e Combate ao Crime",
                iconName = "public",
                displayOrder = 11
            )
        )
        disciplineDao.insertDisciplines(disciplines)

        // Seed Phases for all disciplines
        val phases = mutableListOf<PhaseEntity>()
        val questions = mutableListOf<QuestionEntity>()

        // 1. Direito Penal Phases & Questions (Organizadas no pacote com.example.data.seed.penal)
        phases.addAll(PenalQuestionsSeed.getPhases())
        questions.addAll(PenalQuestionsSeed.getQuestions())

        // 2. Direito Processual Penal Phases
        phases.add(
            PhaseEntity(
                id = "proc_penal_fase_1",
                disciplineId = "direito_processual_penal",
                phaseNumber = 1,
                title = "Fase 01: Inquérito Policial e Prisão em Flagrante",
                subtitle = "3 Questões Essenciais",
                focusDescription = "Indisponibilidade do IP, Espécies de Flagrante e Provas Ilícitas",
                requiredScorePercent = 70,
                isUnlocked = true
            )
        )
        phases.add(
            PhaseEntity(
                id = "proc_penal_fase_2",
                disciplineId = "direito_processual_penal",
                phaseNumber = 2,
                title = "Fase 02: Ação Penal e Medidas Cautelares",
                subtitle = "Desbloqueio com 70% de acerto",
                focusDescription = "Busca Domiciliar, ANPP (Art. 28-A) e Prisão Preventiva",
                requiredScorePercent = 70,
                isUnlocked = false
            )
        )

        // Questions for proc_penal_fase_1
        questions.add(
            QuestionEntity(
                questionId = "proc_q1",
                phaseId = "proc_penal_fase_1",
                disciplineId = "direito_processual_penal",
                statement = "Após a instauração de inquérito policial e a colheita de depoimentos, o Delegado de Polícia constata que o indiciado agiu acobertado por legítima defesa inequívoca. Diante disso, nos termos estritos do Código de Processo Penal, a Autoridade Policial:",
                alternatives = listOf(
                    Alternative("A", "Deve determinar o arquivamento imediato do inquérito policial mediante despacho fundamentado."),
                    Alternative("B", "Não poderá mandar arquivar autos de inquérito policial, cabendo a decisão ao juiz a requerimento ministerial."),
                    Alternative("C", "Poderá trancar o inquérito de ofício mediante decisão administrativa irrecorrível."),
                    Alternative("D", "Deve remeter os autos à Defensoria Pública para homologação do perdão."),
                    Alternative("E", "Poderá absolver sumariamente o investigado.")
                ),
                correctLetter = "B",
                legalBasis = "O Art. 17 do Código de Processo Penal estabelece expressamente o princípio da indisponibilidade do inquérito policial pela autoridade policial: 'A autoridade policial não poderá mandar arquivar autos de inquérito'. O arquivamento é ato complexo dependente de manifestação do Ministério Público e decisão judicial.",
                legalArticleOrPrecedent = "Art. 17 do CPP e jurisprudência pacífica dos Tribunais Superiores.",
                wrongAlternativesReasons = mapOf(
                    "A" to "O Delegado de Polícia é terminantemente proibido pelo art. 17 do CPP de arquivar inquérito policial.",
                    "C" to "O trancamento de inquérito é medida jurisdicional (habeas corpus), vedada a delegado.",
                    "D" to "A Defensoria Pública não possui competência arquivística ou homologatória de arquivamento.",
                    "E" to "Absolvição sumária é instituto estritamente jurisdicional privativo do magistrado (Art. 397 do CPP)."
                )
            )
        )
        questions.add(
            QuestionEntity(
                questionId = "proc_q2",
                phaseId = "proc_penal_fase_1",
                disciplineId = "direito_processual_penal",
                statement = "Policiais militares encontram Pedro correndo com um televisor nos braços 15 minutos após o alarme de uma residência tocar. Testemunhas apontam Pedro como o autor do arrombamento. Pedro é capturado e conduzido à delegacia. Trata-se de hipótese legal de flagrante:",
                alternatives = listOf(
                    Alternative("A", "Próprio ou perfeito (Art. 302, I)."),
                    Alternative("B", "Impróprio ou quase-flagrante (Art. 302, III)."),
                    Alternative("C", "Presumido ou ficto (Art. 302, IV)."),
                    Alternative("D", "Preparado e nulo (Súmula 145/STF)."),
                    Alternative("E", "Provocado por agente infiltrado.")
                ),
                correctLetter = "B",
                legalBasis = "Art. 302, III, do CPP: Considera-se em flagrante delito quem 'é perseguido, logo após, pela autoridade, pelo ofendido ou por qualquer pessoa, em situação que faça presumir ser autor da infração'. Este é o clássico flagrante impróprio ou quase-flagrante.",
                legalArticleOrPrecedent = "Art. 302, III do Código de Processo Penal.",
                wrongAlternativesReasons = mapOf(
                    "A" to "Flagrante próprio ocorre quando o agente está cometendo a infração ou acaba de cometê-la no próprio local.",
                    "C" to "Flagrante presumido (inciso IV) ocorre quando o agente é encontrado, logo depois, com instrumentos, armas ou objetos, sem perseguição imediata iniciada logo após.",
                    "D" to "Não houve qualquer provocação ou preparação policial ardilosa para induzir o cometimento do crime.",
                    "E" to "Não houve infiltração policial disfarçada."
                )
            )
        )
        questions.add(
            QuestionEntity(
                questionId = "proc_q3",
                phaseId = "proc_penal_fase_1",
                disciplineId = "direito_processual_penal",
                statement = "Uma confissão foi obtida mediante tortura física perpetrada contra o investigado em uma sala reservada. Com base nas informações fornecidas nessa confissão forçada, a equipe policial localizou o paradeiro de um carregamento de entorpecentes em um galpão. Conforme a disciplina do Art. 157 do CPP:",
                alternatives = listOf(
                    Alternative("A", "A apreensão dos entorpecentes é plenamente válida pelo princípio da verdade real."),
                    Alternative("B", "A apreensão dos entorpecentes é ilícita por derivação (frutos da árvore envenenada), devendo ser desentranhada do processo."),
                    Alternative("C", "As provas derivadas são convalidadas caso o réu seja reincidente específico."),
                    Alternative("D", "A tortura configura mera irregularidade administrativa sanável."),
                    Alternative("E", "A apreensão do material independe da legalidade do interrogatório prévio.")
                ),
                correctLetter = "B",
                legalBasis = "O Art. 157, § 1º do CPP prevê: 'São também inadmissíveis as provas derivadas das ilícitas, salvo quando não evidenciado o nexo de causalidade entre umas e outras, ou quando as derivadas puderem ser obtidas por uma fonte independente'. Trata-se da consagração da teoria dos frutos da árvore envenenada (fruits of the poisonous tree doctrine).",
                legalArticleOrPrecedent = "Art. 157, § 1º do CPP e Art. 5º, LVI da Constituição Federal.",
                wrongAlternativesReasons = mapOf(
                    "A" to "O princípio da verdade real não tem o condão de legitimar provas maculadas por violação à integridade física constitucional.",
                    "C" to "A reincidência não tem aptidão jurídica para convalidar nulidade absoluta e prova ilícita.",
                    "D" to "A tortura é crime inafiançável e insuscetível de graça ou anistia (Art. 5º, XLIII da CF), jamais mera irregularidade.",
                    "E" to "A apreensão decorreu causalmente e de forma direta da tortura, sem fonte independente demonstrada."
                )
            )
        )

        // Questions for proc_penal_fase_2
        questions.add(
            QuestionEntity(
                questionId = "proc_q4",
                phaseId = "proc_penal_fase_2",
                disciplineId = "direito_processual_penal",
                statement = "O Acordo de Não Persecução Penal (ANPP), introduzido pela Lei Anticrime no Art. 28-A do CPP, é cabível quando investigado delito:",
                alternatives = listOf(
                    Alternative("A", "Com pena máxima superior a 4 anos e praticado com violência contra a mulher."),
                    Alternative("B", "Sem violência ou grave ameaça e com pena mínima inferior a 4 anos, tendo o investigado confessado formal e circunstancialmente."),
                    Alternative("C", "Exclusivamente hediondo praticado por réu primário."),
                    Alternative("D", "De trânsito culposo com morte em que haja reincidência específica."),
                    Alternative("E", "Em que o indiciado tenha sido beneficiado por outro ANPP há 2 anos.")
                ),
                correctLetter = "B",
                legalBasis = "Art. 28-A do CPP: 'Não sendo caso de arquivamento e tendo o investigado confessado formal e circunstancialmente a prática de infração penal sem violência ou grave ameaça e com pena mínima inferior a 4 (quatro) anos, o Ministério Público poderá propor acordo de não persecução penal...'.",
                legalArticleOrPrecedent = "Art. 28-A do Código de Processo Penal (Lei 13.964/2019).",
                wrongAlternativesReasons = mapOf(
                    "A" to "O ANPP é expressamente vedado se o crime for cometido com violência contra a pessoa ou no âmbito de violência doméstica/familiar contra a mulher.",
                    "C" to "Crimes hediondos não admitem o ANPP pela severidade e incompatibilidade.",
                    "D" to "Reincidência em crime doloso afasta o ANPP (Art. 28-A, § 2º, II).",
                    "E" to "É vedado a quem já foi beneficiado nos 5 anos anteriores (Art. 28-A, § 2º, III)."
                )
            )
        )

        // 3. Direito Constitucional Phases
        phases.add(
            PhaseEntity(
                id = "const_fase_1",
                disciplineId = "direito_constitucional",
                phaseNumber = 1,
                title = "Fase 01: Segurança Pública e Direitos Individuais",
                subtitle = "3 Questões Essenciais",
                focusDescription = "Inviolabilidade Domiciliar (Tema 280 STF), Art. 144 CF e Remédios",
                requiredScorePercent = 70,
                isUnlocked = true
            )
        )
        phases.add(
            PhaseEntity(
                id = "const_fase_2",
                disciplineId = "direito_constitucional",
                phaseNumber = 2,
                title = "Fase 02: Organização do Estado e Poderes",
                subtitle = "Desbloqueio com 70% de acerto",
                focusDescription = "Competências Federativas e Direitos Políticos",
                requiredScorePercent = 70,
                isUnlocked = false
            )
        )

        questions.add(
            QuestionEntity(
                questionId = "const_q1",
                phaseId = "const_fase_1",
                disciplineId = "direito_constitucional",
                statement = "Policiais recebem denúncia anônima de tráfico e invadem um domicílio à noite sem mandado judicial e sem justa causa prévia demonstrada em elementos objetivos. No local, encontram 500g de cocaína. Conforme a tese fixada pelo Supremo Tribunal Federal no Tema 280 com repercussão geral:",
                alternatives = listOf(
                    Alternative("A", "O encontro de drogas convalida a entrada forçada, pois o tráfico é crime permanente."),
                    Alternative("B", "A entrada forçada é legítima mesmo sem justa causa prévia se ocorrida durante o período noturno."),
                    Alternative("C", "A entrada forçada em domicílio sem mandado é legítima, mesmo à noite, somente quando amparada em fundadas razões, devidamente justificadas pelas circunstâncias do caso concreto."),
                    Alternative("D", "Denúncia anônima isolada autoriza o ingresso domiciliar sem necessidade de diligências investigativas prévias."),
                    Alternative("E", "A garantia da inviolabilidade do domicílio só se aplica a imóveis comerciais.")
                ),
                correctLetter = "C",
                legalBasis = "Tema 280/STF: 'A entrada forçada em domicílio sem mandado judicial só é lícita, mesmo em período noturno, quando amparada em fundadas razões, devidamente justificadas a posteriori, que indiquem que dentro da casa ocorre situação de flagrante delito, sob pena de responsabilidade disciplinar, civil e penal do agente ou da autoridade e de nulidade dos atos praticados'.",
                legalArticleOrPrecedent = "Tema 280 da Repercussão Geral do STF (RE 603.616/RO).",
                wrongAlternativesReasons = mapOf(
                    "A" to "O STF fixou expressamente que o sucesso da busca posterior não convalida a ilegalidade da invasão sem justa causa antecedente.",
                    "B" to "A inviolabilidade domiciliar noturna exige ainda maior rigor; a ausência de justa causa contamina a busca.",
                    "D" to "Denúncia anônima desacompanhada de diligências confirmatórias não constitui fundada razão suficiente.",
                    "E" to "A proteção do Art. 5º, XI abrange residência, habitação particular e compartimentos fechados de trabalho."
                )
            )
        )
        questions.add(
            QuestionEntity(
                questionId = "const_q2",
                phaseId = "const_fase_1",
                disciplineId = "direito_constitucional",
                statement = "Nos termos do Artigo 144 da Constituição Federal de 1988, integram os órgãos responsáveis pela Segurança Pública, no âmbito estadual, subordinados ao Governador do Estado:",
                alternatives = listOf(
                    Alternative("A", "Apenas a Polícia Rodoviária Federal e a Polícia Federal."),
                    Alternative("B", "A Polícia Civil, a Polícia Militar e os Corpos de Bombeiros Militares, além das Polícias Penais estaduais."),
                    Alternative("C", "A Guarda Municipal e a Agência Brasileira de Inteligência privativamente."),
                    Alternative("D", "As Forças Armadas no exercício ordinário do patrulhamento urbano."),
                    Alternative("E", "A Receita Federal e a Polícia Judiciária Eleitoral.")
                ),
                correctLetter = "B",
                legalBasis = "Art. 144 da CF/88, § 6º: 'As polícias militares e os corpos de bombeiros militares, forças auxiliares e reserva do Exército subordinam-se, juntamente com as polícias civis e as polícias penais estaduais e distrital, aos Governadores dos Estados, do Distrito Federal e dos Territórios'. (Redação dada pela EC 104/2019).",
                legalArticleOrPrecedent = "Art. 144 da Constituição da República Federativa do Brasil.",
                wrongAlternativesReasons = mapOf(
                    "A" to "PF e PRF são órgãos policiais federais subordinados ao Presidente da República e Ministério da Justiça.",
                    "C" to "Guardas Municipais não constam no rol dos incisos do caput do art. 144 (possuem previsão no § 8º para proteção de bens e instalações municipais).",
                    "D" to "As Forças Armadas destinam-se à defesa da Pátria e garantia dos poderes constitucionais (Art. 142).",
                    "E" to "Receita Federal é órgão tributário fiscalizatório, não de segurança pública."
                )
            )
        )

        // 4. Direito Administrativo (Carregado dinamicamente via assets/direito_administrativo)
        // 650 questões divididas em 33 fases progressivas com fundamentação jurídica oficial

        // 5. Legislação Extravagante (Carregado dinamicamente via assets/legislacao_extravagante)
        // 320 questões divididas em 16 fases táticas progressivas


        // 6. Língua Portuguesa (65 questões reais divididas em 4 fases progressivas)
        phases.addAll(PortugueseQuestionsSeed.getPhases())
        questions.addAll(PortugueseQuestionsSeed.getQuestions())

        // 7. Informática (100 questões reais divididas em 5 fases progressivas)
        phases.addAll(InformaticaQuestionsSeed.getPhases())
        questions.addAll(InformaticaQuestionsSeed.getQuestions())

        // Seed 1 phase for other disciplines as well to make all 11 subjects functional
        val remainingDisciplines = disciplines.filter {
            it.disciplineId !in listOf(
                "direito_penal",
                "direito_processual_penal",
                "direito_constitucional",
                "direito_administrativo",
                "legislacao_extravagante",
                "contabilidade",
                "lingua_portuguesa",
                "informatica"
            )
        }

        for (d in remainingDisciplines) {
            val pId = "${d.disciplineId}_fase_1"
            phases.add(
                PhaseEntity(
                    id = pId,
                    disciplineId = d.disciplineId,
                    phaseNumber = 1,
                    title = "Fase 01: Fundamentos Futuro Policial",
                    subtitle = "Nível Inicial - Padrão Cebraspe",
                    focusDescription = "Conceitos-chave e pegadinhas recorrentes em provas de Agente",
                    requiredScorePercent = 70,
                    isUnlocked = true
                )
            )
            phases.add(
                PhaseEntity(
                    id = "${d.disciplineId}_fase_2",
                    disciplineId = d.disciplineId,
                    phaseNumber = 2,
                    title = "Fase 02: Aprofundamento Tático",
                    subtitle = "Desbloqueio com 70% de acerto",
                    focusDescription = "Questões de alto nível de exigência da banca",
                    requiredScorePercent = 70,
                    isUnlocked = false
                )
            )

            // Seed sample high-yield question
            questions.add(
                QuestionEntity(
                    questionId = "${d.disciplineId}_q1",
                    phaseId = pId,
                    disciplineId = d.disciplineId,
                    statement = "No contexto de ${d.title} para concursos de carreiras policiais, assinale a opção correta quanto às diretrizes teóricas e práticas adotadas pelas bancas examinadoras policiais:",
                    alternatives = listOf(
                        Alternative("A", "O entendimento consolidado da jurisprudência e da doutrina majoritária tem primazia na resolução de questões objetivas."),
                        Alternative("B", "Teorias superadas e enunciados cancelados continuam sendo o padrão de gabarito definitivo."),
                        Alternative("C", "A interpretação literal isolada afasta a aplicação dos princípios informadores da disciplina."),
                        Alternative("D", "Pegadinhas de banca decorrem de omissão intencional de prazos prescricionais legais."),
                        Alternative("E", "Não há critério de correção uniforme em bancas examinadoras de carreiras de segurança.")
                    ),
                    correctLetter = "A",
                    legalBasis = "Nas provas de carreiras policiais coordenadas pelo Cebraspe/FGV, a cobrança se concentra na jurisprudência dos Tribunais Superiores (Súmulas vinculantes, temas repetitivos) e doutrina dominante, aliada à literalidade dos dispositivos normativos e regras aplicáveis.",
                    legalArticleOrPrecedent = "Edital Oficial de Carreiras Policiais e Padrão Cebraspe de Correção.",
                    wrongAlternativesReasons = mapOf(
                        "B" to "Enunciados cancelados ou teses superadas tornam a questão nula por vício de fundamentação.",
                        "C" to "A interpretação sistemática e principiológica é basilar.",
                        "D" to "Pegadinhas exploram troca de palavras-chave ('prescindível' vs 'imprescindível', 'dolo' vs 'culpa', etc.).",
                        "E" to "Há rigor e padrão estrito de correção estabelecido em edital e critérios de avaliação."
                    )
                )
            )
        }

        phaseDao.insertPhases(phases)
        questionDao.insertQuestions(questions)
        loadDynamicDisciplineAssets()
        ensureCadernoDeErrosInitialData()
        offlineManager.verifyAndEnsureAllQuestionsPersistedOffline()
    }

    private suspend fun loadDynamicDisciplineAssets() {
        val ctx = context ?: return
        val prefs = ctx.getSharedPreferences("asset_loader_cache", android.content.Context.MODE_PRIVATE)
        try {
            val disciplines = disciplineDao.getAllDisciplinesSync()
            for (discipline in disciplines) {
                val currentCount = questionDao.getQuestionsByDisciplineCount(discipline.disciplineId)
                val currentSig = AssetQuestionsLoader.getFolderSignature(ctx, discipline.disciplineId)
                val cachedSig = prefs.getString("sig_${discipline.disciplineId}", null)

                // OTIMIZAÇÃO CRÍTICA: Se a assinatura da pasta não mudou e já existem questões no banco, pula instantaneamente
                if (currentCount > 0 && cachedSig == currentSig) {
                    continue
                }

                val assetQuestions = AssetQuestionsLoader.loadQuestionsForDiscipline(ctx, discipline.disciplineId)
                if (assetQuestions.isNotEmpty()) {
                    if (currentCount < assetQuestions.size || cachedSig != currentSig) {
                        val phases = AssetQuestionsLoader.buildPhasesForQuestions(
                            disciplineId = discipline.disciplineId,
                            disciplineTitle = discipline.title,
                            questions = assetQuestions
                        )
                        val existingPhases = phaseDao.getPhasesByDisciplineSync(discipline.disciplineId).associateBy { it.id }
                        val phasesToInsert = phases.map { newPhase ->
                            val existing = existingPhases[newPhase.id]
                            if (existing != null) {
                                newPhase.copy(
                                    isUnlocked = existing.isUnlocked || newPhase.isUnlocked,
                                    completed = existing.completed,
                                    bestScorePercent = existing.bestScorePercent,
                                    lastStudyDurationSeconds = existing.lastStudyDurationSeconds
                                )
                            } else {
                                newPhase
                            }
                        }
                        if (discipline.disciplineId == "legislacao_extravagante") {
                            questionDao.deleteQuestionById("leg_q1")
                            phaseDao.deletePhaseById("leg_fase_1")
                            phaseDao.deletePhaseById("leg_fase_2")
                        } else if (discipline.disciplineId == "contabilidade") {
                            questionDao.deleteQuestionById("contabilidade_q1")
                            questionDao.deleteQuestionById("contabilidade_asset_1_1")
                            phaseDao.deletePhaseById("contabilidade_fase_1")
                            phaseDao.deletePhaseById("contabilidade_fase_2")
                        }
                        phaseDao.insertPhases(phasesToInsert)
                        questionDao.insertQuestions(assetQuestions)
                    }
                    prefs.edit().putString("sig_${discipline.disciplineId}", currentSig).apply()
                }
            }
        } catch (e: Exception) {
            android.util.Log.e("QuestionRepository", "Error in loadDynamicDisciplineAssets", e)
        }
    }

    private suspend fun ensureDisciplinesImportanceOrder() {
        try {
            val orderMap = mapOf(
                "lingua_portuguesa" to 1,
                "direito_penal" to 2,
                "direito_processual_penal" to 3,
                "direito_constitucional" to 4,
                "direito_administrativo" to 5,
                "legislacao_extravagante" to 6,
                "informatica" to 7,
                "raciocinio_logico" to 8,
                "estatistica" to 9,
                "contabilidade" to 10,
                "atualidades" to 11
            )
            val existing = disciplineDao.getAllDisciplinesSync()
            for (disc in existing) {
                val desiredOrder = orderMap[disc.disciplineId]
                if (desiredOrder != null && disc.displayOrder != desiredOrder) {
                    disciplineDao.updateDiscipline(disc.copy(displayOrder = desiredOrder))
                }
            }
        } catch (e: Exception) {
            android.util.Log.e("QuestionRepository", "Error in ensureDisciplinesImportanceOrder", e)
        }
    }

    private suspend fun ensureCadernoDeErrosInitialData() {
        try {
            val prefs = context?.getSharedPreferences("app_seed_prefs", android.content.Context.MODE_PRIVATE)
            if (prefs?.getBoolean("caderno_initial_cleanup_v3", false) == true) {
                return
            }

            // Clean up old placeholder IDs if present
            cadernoDeErrosDao.deleteByQuestionId("direito_constitucional_q1")
            cadernoDeErrosDao.deleteByQuestionId("direito_processual_penal_q1")
            questionDao.removeWrongAnswer("direito_constitucional_q1")
            questionDao.removeWrongAnswer("direito_processual_penal_q1")
            userMistakeDao.markMistakeResolved("direito_constitucional_q1")
            userMistakeDao.markMistakeResolved("direito_processual_penal_q1")

            // Clean up old adm placeholder IDs to let the 650 real questions load
            questionDao.deleteQuestionById("adm_q1")
            phaseDao.deletePhaseById("adm_fase_1")
            phaseDao.deletePhaseById("adm_fase_2")

            // Clean up old leg placeholder IDs to let the 320 real questions load
            questionDao.deleteQuestionById("leg_q1")
            phaseDao.deletePhaseById("leg_fase_1")
            phaseDao.deletePhaseById("leg_fase_2")

            // Clean up old contabilidade placeholder IDs to let the 246 real questions load
            questionDao.deleteQuestionById("contabilidade_q1")
            questionDao.deleteQuestionById("contabilidade_asset_1_1")
            phaseDao.deletePhaseById("contabilidade_fase_1")
            phaseDao.deletePhaseById("contabilidade_fase_2")

            prefs?.edit()?.putBoolean("caderno_initial_cleanup_v3", true)?.apply()
        } catch (e: Exception) {
            android.util.Log.e("QuestionRepository", "Error in ensureCadernoDeErrosInitialData", e)
        }
    }
}
