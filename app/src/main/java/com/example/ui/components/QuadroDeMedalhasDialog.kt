package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.MilitaryTech
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.WorkspacePremium
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.model.CategoriaMedalha
import com.example.model.GrauMedalha
import com.example.model.Medalha
import com.example.model.MedalhaStats
import com.example.model.MedalhasCalculator
import com.example.model.PatenteExercitoBrasileiro
import com.example.model.PatenteProgressoInfo
import com.example.ui.theme.PoliceBlue
import com.example.ui.theme.PoliceGold
import com.example.ui.theme.PoliceGoldLight
import com.example.ui.theme.PoliceSuccess

/**
 * Abas do Diálogo Militar.
 */
enum class QuadroAba(val rotulo: String, val icone: String) {
    MEDALHAS("Condecorações & Medalhas", "🏅"),
    PATENTES("Postos & Graduações", "🔰")
}

/**
 * Diálogo do Quadro de Medalhas & Honras Militares.
 * Apresenta:
 * 1. Medalhas táticas conquistadas e em andamento baseadas em:
 *    - Assiduidade (dias totais de estudo)
 *    - Ofensiva (dias consecutivos)
 *    - Tiro Certeiro (sequência máxima de acertos consecutivos sem errar)
 *    - Dominação do Assunto (fases e disciplinas com ≥ 70% de acertos)
 *    - Resiliência Tática (superação de questões no Caderno de Erros)
 *    - Foco Operacional & Simulados (blocos Pomodoro e simulados com tempo limite)
 * 2. Hierarquia de Postos e Platinas Militares do Exército Brasileiro com divisas oficiais.
 */
@Composable
fun QuadroDeMedalhasDialog(
    patenteInfo: PatenteProgressoInfo,
    isDarkMode: Boolean,
    medalhasStats: MedalhaStats = MedalhaStats(),
    medalhas: List<Medalha> = emptyList(),
    onDismiss: () -> Unit
) {
    var abaSelecionada by remember { mutableStateOf(QuadroAba.MEDALHAS) }
    var categoriaFiltro by remember { mutableStateOf(CategoriaMedalha.TODAS) }
    var selectedMedalhaForDetail by remember { mutableStateOf<Medalha?>(null) }
    var selectedPatenteForDetail by remember { mutableStateOf<PatenteExercitoBrasileiro?>(null) }

    // Calcula a lista de medalhas com fallback caso venha vazia
    val todasMedalhas = remember(medalhas, medalhasStats) {
        if (medalhas.isNotEmpty()) medalhas else MedalhasCalculator.buildMedalhas(medalhasStats)
    }

    val medalhasFiltradas = remember(todasMedalhas, categoriaFiltro) {
        if (categoriaFiltro == CategoriaMedalha.TODAS) {
            todasMedalhas
        } else {
            todasMedalhas.filter { it.categoria == categoriaFiltro }
        }
    }

    val conquistadasCount = todasMedalhas.count { it.isConquistada }
    val totalMedalhasCount = todasMedalhas.size
    val totalXpConquistado = todasMedalhas.filter { it.isConquistada }.sumOf { it.xpRecompensa }
    val percentualConquistado = if (totalMedalhasCount > 0) {
        ((conquistadasCount.toFloat() / totalMedalhasCount.toFloat()) * 100).toInt()
    } else 0

    val hierarquia = PatenteExercitoBrasileiro.hierarquiaOrdenada
    val nivelAtual = patenteInfo.patenteAtual.nivel

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Surface(
            modifier = Modifier
                .fillMaxWidth(0.96f)
                .fillMaxHeight(0.92f)
                .testTag("quadro_de_medalhas_dialog"),
            shape = RoundedCornerShape(22.dp),
            color = if (isDarkMode) Color(0xFF0F172A) else Color(0xFFF8FAFC),
            border = BorderStroke(1.5.dp, PoliceGold.copy(alpha = 0.6f))
        ) {
            Column(modifier = Modifier.fillMaxSize()) {
                // ==========================================
                // CABEÇALHO MILITAR PRINCIPAL
                // ==========================================
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(
                                    Color(0xFF1B281E),
                                    Color(0xFF0F172A)
                                )
                            )
                        )
                        .padding(horizontal = 16.dp, vertical = 12.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Surface(
                                modifier = Modifier.size(42.dp),
                                shape = RoundedCornerShape(10.dp),
                                color = PoliceGold.copy(alpha = 0.2f),
                                border = BorderStroke(1.dp, PoliceGold.copy(alpha = 0.5f))
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Icon(
                                        imageVector = Icons.Default.MilitaryTech,
                                        contentDescription = null,
                                        tint = PoliceGold,
                                        modifier = Modifier.size(26.dp)
                                    )
                                }
                            }

                            Column {
                                Text(
                                    text = "QUADRO DE HONRA MILITAR",
                                    style = MaterialTheme.typography.titleMedium.copy(
                                        fontWeight = FontWeight.ExtraBold,
                                        color = if (isDarkMode) PoliceGoldLight else PoliceGold,
                                        letterSpacing = 1.sp
                                    )
                                )
                                Text(
                                    text = "Condecorações Operacionais & Postos do Exército",
                                    style = MaterialTheme.typography.bodySmall.copy(
                                        color = Color(0xFF94A3B8),
                                        fontSize = 11.sp
                                    )
                                )
                            }
                        }

                        IconButton(
                            onClick = onDismiss,
                            modifier = Modifier.size(36.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Close,
                                contentDescription = "Fechar quadro",
                                tint = Color(0xFF94A3B8)
                            )
                        }
                    }
                }

                HorizontalDivider(color = PoliceGold.copy(alpha = 0.3f))

                // ==========================================
                // SELETOR DE ABAS (MEDALHAS vs PATENTES)
                // ==========================================
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(if (isDarkMode) Color(0xFF1E293B) else Color(0xFFE2E8F0))
                        .padding(horizontal = 12.dp, vertical = 6.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    QuadroAba.values().forEach { aba ->
                        val isSelected = aba == abaSelecionada
                        val containerColor by animateColorAsState(
                            targetValue = if (isSelected) PoliceGold else Color.Transparent,
                            label = "tab_color"
                        )
                        val textColor = if (isSelected) Color.Black else if (isDarkMode) Color(0xFF94A3B8) else Color(0xFF475569)

                        Surface(
                            modifier = Modifier
                                .weight(1f)
                                .height(38.dp)
                                .clip(RoundedCornerShape(8.dp))
                                .clickable { abaSelecionada = aba }
                                .testTag("quadro_tab_${aba.name.lowercase()}"),
                            shape = RoundedCornerShape(8.dp),
                            color = containerColor,
                            border = if (!isSelected) BorderStroke(1.dp, Color(0xFF475569).copy(alpha = 0.4f)) else null
                        ) {
                            Row(
                                modifier = Modifier.fillMaxSize(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.Center
                            ) {
                                Text(
                                    text = "${aba.icone} ${aba.rotulo}",
                                    style = MaterialTheme.typography.labelMedium.copy(
                                        fontWeight = if (isSelected) FontWeight.ExtraBold else FontWeight.SemiBold,
                                        color = textColor,
                                        fontSize = 12.sp
                                    ),
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                        }
                    }
                }

                HorizontalDivider(color = PoliceGold.copy(alpha = 0.2f))

                // ==========================================
                // CONTEÚDO DA ABA SELECIONADA
                // ==========================================
                when (abaSelecionada) {
                    QuadroAba.MEDALHAS -> {
                        MedalhasConteudo(
                            medalhas = medalhasFiltradas,
                            todasMedalhas = todasMedalhas,
                            conquistadasCount = conquistadasCount,
                            totalMedalhasCount = totalMedalhasCount,
                            totalXpConquistado = totalXpConquistado,
                            percentualConquistado = percentualConquistado,
                            stats = medalhasStats,
                            categoriaFiltro = categoriaFiltro,
                            isDarkMode = isDarkMode,
                            onSelectCategoria = { categoriaFiltro = it },
                            onSelectMedalha = { selectedMedalhaForDetail = it }
                        )
                    }

                    QuadroAba.PATENTES -> {
                        PatentesConteudo(
                            patenteInfo = patenteInfo,
                            hierarquia = hierarquia,
                            nivelAtual = nivelAtual,
                            isDarkMode = isDarkMode,
                            onSelectPatente = { selectedPatenteForDetail = it }
                        )
                    }
                }

                // ==========================================
                // RODAPÉ COM DICA TÁTICA
                // ==========================================
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    color = if (isDarkMode) Color(0xFF1E293B).copy(alpha = 0.85f) else Color(0xFFE2E8F0)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = if (abaSelecionada == QuadroAba.MEDALHAS) {
                                "🎖️ Mantenha sua assiduidade e ofensiva para desbloquear condecorações de elite!"
                            } else {
                                "💡 Cada fase vencida com ≥ 70% promove você à próxima graduação do Exército!"
                            },
                            style = MaterialTheme.typography.bodySmall.copy(
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                fontSize = 11.sp
                            ),
                            modifier = Modifier.weight(1f)
                        )
                        TextButton(onClick = onDismiss) {
                            Text("Fechar", fontWeight = FontWeight.Bold, color = PoliceGold)
                        }
                    }
                }
            }
        }
    }

    // Modal de Detalhe da Condecoração / Medalha
    selectedMedalhaForDetail?.let { medalha ->
        MedalhaDetailDialog(
            medalha = medalha,
            isDarkMode = isDarkMode,
            onDismiss = { selectedMedalhaForDetail = null }
        )
    }

    // Modal de Detalhe ao tocar em uma Platina Militar
    selectedPatenteForDetail?.let { patente ->
        val isConquistada = patente.nivel <= nivelAtual
        val isAtual = patente.nivel == nivelAtual

        AlertDialog(
            onDismissRequest = { selectedPatenteForDetail = null },
            icon = {
                InsigniaMilitarPlatina(
                    patente = patente,
                    isConquistada = isConquistada,
                    isAtual = isAtual,
                    modifier = Modifier
                        .width(62.dp)
                        .height(92.dp)
                )
            },
            title = {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = patente.titulo,
                        style = MaterialTheme.typography.titleLarge.copy(
                            fontWeight = FontWeight.ExtraBold,
                            color = if (isAtual) PoliceGold else MaterialTheme.colorScheme.onSurface
                        ),
                        textAlign = TextAlign.Center
                    )
                    Text(
                        text = patente.categoriaMilitar,
                        style = MaterialTheme.typography.bodySmall.copy(
                            color = Color(0xFF94A3B8),
                            fontWeight = FontWeight.Medium
                        ),
                        textAlign = TextAlign.Center
                    )
                }
            },
            text = {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = when {
                            isAtual -> PoliceGold.copy(alpha = 0.2f)
                            isConquistada -> PoliceSuccess.copy(alpha = 0.15f)
                            else -> MaterialTheme.colorScheme.surfaceVariant
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = when {
                                isAtual -> "⭐ SUA PATENTE ATUAL"
                                isConquistada -> "✅ MEDALHA / DIVISA JÁ CONQUISTADA"
                                else -> "🔒 REQUER ${patente.fasesNecessarias} FASES VENCIDAS"
                            },
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontWeight = FontWeight.ExtraBold,
                                color = when {
                                    isAtual -> PoliceGold
                                    isConquistada -> PoliceSuccess
                                    else -> MaterialTheme.colorScheme.onSurfaceVariant
                                },
                                textAlign = TextAlign.Center
                            ),
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 6.dp)
                        )
                    }

                    Text(
                        text = patente.descricaoDivisa,
                        style = MaterialTheme.typography.bodyMedium.copy(
                            color = MaterialTheme.colorScheme.onSurface,
                            lineHeight = 20.sp
                        )
                    )

                    HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.2f))

                    Text(
                        text = "Critério de Promoção: Concluir ${patente.fasesNecessarias} fases do edital com nota ≥ 70% (Regra dos 70%).",
                        style = MaterialTheme.typography.bodySmall.copy(
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            fontSize = 11.sp
                        )
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = { selectedPatenteForDetail = null },
                    colors = ButtonDefaults.buttonColors(containerColor = PoliceGold)
                ) {
                    Text("Entendido", color = Color.Black, fontWeight = FontWeight.Bold)
                }
            }
        )
    }
}

/**
 * Conteúdo completo da aba de Condecorações & Medalhas.
 */
@Composable
private fun MedalhasConteudo(
    medalhas: List<Medalha>,
    todasMedalhas: List<Medalha>,
    conquistadasCount: Int,
    totalMedalhasCount: Int,
    totalXpConquistado: Int,
    percentualConquistado: Int,
    stats: MedalhaStats,
    categoriaFiltro: CategoriaMedalha,
    isDarkMode: Boolean,
    onSelectCategoria: (CategoriaMedalha) -> Unit,
    onSelectMedalha: (Medalha) -> Unit
) {
    LazyVerticalGrid(
        columns = GridCells.Adaptive(minSize = 150.dp),
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 12.dp),
        contentPadding = PaddingValues(top = 12.dp, bottom = 18.dp),
        horizontalArrangement = Arrangement.spacedBy(10.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        // Banner Superior de Prestígio e Resumo Operacional
        item(span = { GridItemSpan(maxLineSpan) }) {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("medalhas_prestigio_card"),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(
                    containerColor = if (isDarkMode) Color(0xFF1E293B) else Color(0xFFF1F5F9)
                ),
                border = BorderStroke(1.5.dp, PoliceGold.copy(alpha = 0.7f))
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Text(text = "🎖️", fontSize = 24.sp)
                            Column {
                                Text(
                                    text = "CONDECORAÇÕES CONQUISTADAS",
                                    style = MaterialTheme.typography.titleSmall.copy(
                                        fontWeight = FontWeight.ExtraBold,
                                        color = if (isDarkMode) PoliceGoldLight else PoliceGold,
                                        letterSpacing = 0.5.sp
                                    )
                                )
                                Text(
                                    text = "$conquistadasCount de $totalMedalhasCount condecorações ($percentualConquistado%)",
                                    style = MaterialTheme.typography.bodySmall.copy(
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        fontSize = 11.sp
                                    )
                                )
                            }
                        }

                        Surface(
                            shape = RoundedCornerShape(6.dp),
                            color = PoliceGold.copy(alpha = 0.2f),
                            border = BorderStroke(1.dp, PoliceGold.copy(alpha = 0.5f))
                        ) {
                            Text(
                                text = "+$totalXpConquistado XP",
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontWeight = FontWeight.ExtraBold,
                                    color = PoliceGold,
                                    fontSize = 11.sp
                                ),
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                            )
                        }
                    }

                    // Barra de Progresso Geral das Medalhas
                    LinearProgressIndicator(
                        progress = { percentualConquistado / 100f },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(8.dp)
                            .clip(RoundedCornerShape(4.dp)),
                        color = PoliceGold,
                        trackColor = PoliceGold.copy(alpha = 0.15f),
                        strokeCap = StrokeCap.Round
                    )

                    // Métricas Rápidas Operacionais
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        MetricPill(icone = "📅", rotulo = "Assiduidade", valor = "${stats.totalAssiduidadeDays}d")
                        MetricPill(icone = "🔥", rotulo = "Ofensiva", valor = "${stats.consecutiveDays}d seguidos")
                        MetricPill(icone = "🎯", rotulo = "Tiro Certeiro", valor = "${stats.maxConsecutiveCorrectAnswers} acertos")
                        MetricPill(icone = "🏆", rotulo = "Domínio 70%", valor = "${stats.masteredPhasesCount} fases")
                        MetricPill(icone = "🛡️", rotulo = "Caderno", valor = "${stats.mistakesResolvedCount} superados")
                        MetricPill(icone = "⏱️", rotulo = "Pomodoros", valor = "${stats.pomodoroBlocksCompleted} blocos")
                    }
                }
            }
        }

        // Filtro por Categoria em Carrossel Horizontal
        item(span = { GridItemSpan(maxLineSpan) }) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState())
                    .padding(vertical = 4.dp),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                CategoriaMedalha.values().forEach { cat ->
                    val isSelected = cat == categoriaFiltro
                    val count = if (cat == CategoriaMedalha.TODAS) todasMedalhas.size else todasMedalhas.count { it.categoria == cat }

                    Surface(
                        shape = RoundedCornerShape(20.dp),
                        color = if (isSelected) PoliceGold else (if (isDarkMode) Color(0xFF1E293B) else Color(0xFFE2E8F0)),
                        border = BorderStroke(
                            1.dp,
                            if (isSelected) PoliceGold else Color(0xFF475569).copy(alpha = 0.4f)
                        ),
                        modifier = Modifier
                            .clip(RoundedCornerShape(20.dp))
                            .clickable { onSelectCategoria(cat) }
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Text(text = cat.emoji, fontSize = 12.sp)
                            Text(
                                text = "${cat.titulo} ($count)",
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontWeight = if (isSelected) FontWeight.ExtraBold else FontWeight.Medium,
                                    color = if (isSelected) Color.Black else MaterialTheme.colorScheme.onSurface,
                                    fontSize = 11.sp
                                )
                            )
                        }
                    }
                }
            }
        }

        // Grade de Medalhas
        items(medalhas, key = { it.id }) { medalha ->
            ItemCardMedalha(
                medalha = medalha,
                isDarkMode = isDarkMode,
                onClick = { onSelectMedalha(medalha) }
            )
        }
    }
}

/**
 * Pílula informativa de estatística tática.
 */
@Composable
private fun MetricPill(icone: String, rotulo: String, valor: String) {
    Surface(
        shape = RoundedCornerShape(8.dp),
        color = Color(0xFF0F172A).copy(alpha = 0.6f),
        border = BorderStroke(1.dp, PoliceGold.copy(alpha = 0.3f))
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text(text = icone, fontSize = 11.sp)
            Text(
                text = "$rotulo: ",
                style = MaterialTheme.typography.labelSmall.copy(
                    color = Color(0xFF94A3B8),
                    fontSize = 10.sp
                )
            )
            Text(
                text = valor,
                style = MaterialTheme.typography.labelSmall.copy(
                    fontWeight = FontWeight.ExtraBold,
                    color = PoliceGold,
                    fontSize = 10.sp
                )
            )
        }
    }
}

/**
 * Card individual de Condecoração / Medalha.
 */
@Composable
private fun ItemCardMedalha(
    medalha: Medalha,
    isDarkMode: Boolean,
    onClick: () -> Unit
) {
    val isConquistada = medalha.isConquistada
    val grau = medalha.grau

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(14.dp))
            .clickable { onClick() }
            .testTag("medalha_card_${medalha.id}"),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (isConquistada) {
                if (isDarkMode) grau.containerCor.copy(alpha = 0.25f) else grau.containerCor.copy(alpha = 0.35f)
            } else {
                if (isDarkMode) Color(0xFF1E293B).copy(alpha = 0.65f) else Color(0xFFF1F5F9)
            }
        ),
        border = BorderStroke(
            width = if (isConquistada) 1.5.dp else 1.dp,
            color = if (isConquistada) grau.bordaCor else MaterialTheme.colorScheme.outline.copy(alpha = 0.25f)
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(10.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            // Linha Superior: Emblema da Medalha + Grau + Status
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                // Emblema Circular da Medalha
                Surface(
                    shape = CircleShape,
                    color = if (isConquistada) grau.medalhaCor.copy(alpha = 0.25f) else Color(0xFF334155),
                    border = BorderStroke(
                        width = 1.5.dp,
                        color = if (isConquistada) grau.bordaCor else Color(0xFF64748B)
                    ),
                    modifier = Modifier.size(36.dp)
                ) {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = if (isConquistada) medalha.emoji else "🔒",
                            fontSize = 18.sp
                        )
                    }
                }

                // Grau Badge
                Surface(
                    shape = RoundedCornerShape(4.dp),
                    color = grau.medalhaCor.copy(alpha = 0.18f),
                    border = BorderStroke(0.8.dp, grau.bordaCor.copy(alpha = 0.6f))
                ) {
                    Text(
                        text = "${grau.icone} ${grau.rotulo}",
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontWeight = FontWeight.Bold,
                            color = if (isDarkMode) grau.medalhaCor else Color(0xFF1E293B),
                            fontSize = 9.sp
                        ),
                        modifier = Modifier.padding(horizontal = 5.dp, vertical = 2.dp)
                    )
                }
            }

            // Título e Subtítulo
            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Text(
                    text = medalha.titulo,
                    style = MaterialTheme.typography.titleSmall.copy(
                        fontWeight = FontWeight.ExtraBold,
                        color = if (isConquistada) MaterialTheme.colorScheme.onSurface else MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f),
                        fontSize = 12.sp,
                        lineHeight = 16.sp
                    ),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = medalha.subtitulo,
                    style = MaterialTheme.typography.bodySmall.copy(
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        fontSize = 10.sp,
                        lineHeight = 13.sp
                    ),
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }

            // Barra de Progresso
            Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
                LinearProgressIndicator(
                    progress = { medalha.progressoFraction },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(5.dp)
                        .clip(RoundedCornerShape(3.dp)),
                    color = if (isConquistada) PoliceSuccess else PoliceGold,
                    trackColor = if (isDarkMode) Color(0xFF334155) else Color(0xFFCBD5E1),
                    strokeCap = StrokeCap.Round
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = if (isConquistada) "Concluído!" else "${medalha.progressoAtual}/${medalha.meta} ${medalha.unidade}",
                        style = MaterialTheme.typography.labelSmall.copy(
                            color = if (isConquistada) PoliceSuccess else Color(0xFF94A3B8),
                            fontSize = 9.sp,
                            fontWeight = if (isConquistada) FontWeight.Bold else FontWeight.Normal
                        )
                    )
                    Text(
                        text = "+${medalha.xpRecompensa} XP",
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontWeight = FontWeight.ExtraBold,
                            color = PoliceGold,
                            fontSize = 9.sp
                        )
                    )
                }
            }
        }
    }
}

/**
 * Diálogo com citação e detalhes solenes da condecoração militar.
 */
@Composable
private fun MedalhaDetailDialog(
    medalha: Medalha,
    isDarkMode: Boolean,
    onDismiss: () -> Unit
) {
    val isConquistada = medalha.isConquistada
    val grau = medalha.grau

    AlertDialog(
        onDismissRequest = onDismiss,
        icon = {
            Surface(
                shape = CircleShape,
                color = if (isConquistada) grau.medalhaCor.copy(alpha = 0.25f) else Color(0xFF334155),
                border = BorderStroke(2.dp, if (isConquistada) grau.bordaCor else Color(0xFF64748B)),
                modifier = Modifier.size(64.dp)
            ) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = medalha.emoji,
                        fontSize = 32.sp
                    )
                }
            }
        },
        title = {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = medalha.titulo,
                    style = MaterialTheme.typography.titleLarge.copy(
                        fontWeight = FontWeight.ExtraBold,
                        color = if (isConquistada) PoliceGold else MaterialTheme.colorScheme.onSurface
                    ),
                    textAlign = TextAlign.Center
                )
                Text(
                    text = "${grau.icone} Grau ${grau.rotulo} • Categoria ${medalha.categoria.titulo}",
                    style = MaterialTheme.typography.bodySmall.copy(
                        color = Color(0xFF94A3B8),
                        fontWeight = FontWeight.Medium
                    ),
                    textAlign = TextAlign.Center
                )
            }
        },
        text = {
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                // Status da Conquista
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = if (isConquistada) PoliceSuccess.copy(alpha = 0.15f) else MaterialTheme.colorScheme.surfaceVariant,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = if (isConquistada) "🎖️ CONDECORAÇÃO CONQUISTADA COM LOUVOR" else "🔒 EM ANDAMENTO (${medalha.progressoPercent}%)",
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontWeight = FontWeight.ExtraBold,
                            color = if (isConquistada) PoliceSuccess else MaterialTheme.colorScheme.onSurfaceVariant,
                            textAlign = TextAlign.Center
                        ),
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 6.dp)
                    )
                }

                // Citação Militar Solene
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = Color(0xFF0F172A).copy(alpha = 0.5f),
                    border = BorderStroke(1.dp, PoliceGold.copy(alpha = 0.3f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(10.dp)) {
                        Text(
                            text = "Boletim Militar Especial:",
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontWeight = FontWeight.Bold,
                                color = PoliceGold,
                                fontSize = 10.sp
                            )
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = medalha.citacaoMilitar,
                            style = MaterialTheme.typography.bodySmall.copy(
                                color = Color(0xFFE2E8F0),
                                fontStyle = androidx.compose.ui.text.font.FontStyle.Italic,
                                fontSize = 11.sp,
                                lineHeight = 15.sp
                            )
                        )
                    }
                }

                // Descrição da Missão
                Text(
                    text = medalha.descricao,
                    style = MaterialTheme.typography.bodyMedium.copy(
                        color = MaterialTheme.colorScheme.onSurface,
                        lineHeight = 20.sp
                    )
                )

                HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.2f))

                // Requisitos e Recompensa
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            text = "Meta Operacional:",
                            style = MaterialTheme.typography.labelSmall.copy(color = Color(0xFF94A3B8), fontSize = 10.sp)
                        )
                        Text(
                            text = "${medalha.meta} ${medalha.unidade}",
                            style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onSurface)
                        )
                    }

                    Column(horizontalAlignment = Alignment.End) {
                        Text(
                            text = "Recompensa Militar:",
                            style = MaterialTheme.typography.labelSmall.copy(color = Color(0xFF94A3B8), fontSize = 10.sp)
                        )
                        Text(
                            text = "+${medalha.xpRecompensa} XP na Patente",
                            style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.ExtraBold, color = PoliceGold)
                        )
                    }
                }
            }
        },
        confirmButton = {
            Button(
                onClick = onDismiss,
                colors = ButtonDefaults.buttonColors(containerColor = PoliceGold)
            ) {
                Text("Entendido", color = Color.Black, fontWeight = FontWeight.Bold)
            }
        }
    )
}

/**
 * Conteúdo completo da aba de Postos e Platinas Militares do Exército Brasileiro.
 */
@Composable
private fun PatentesConteudo(
    patenteInfo: PatenteProgressoInfo,
    hierarquia: List<PatenteExercitoBrasileiro>,
    nivelAtual: Int,
    isDarkMode: Boolean,
    onSelectPatente: (PatenteExercitoBrasileiro) -> Unit
) {
    LazyVerticalGrid(
        columns = GridCells.Adaptive(minSize = 96.dp),
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 14.dp),
        contentPadding = PaddingValues(top = 14.dp, bottom = 20.dp),
        horizontalArrangement = Arrangement.spacedBy(10.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Item Span: Card de Destaque da Patente Atual
        item(span = { GridItemSpan(maxLineSpan) }) {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("quadro_status_atual_card"),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(
                    containerColor = if (isDarkMode) Color(0xFF1E293B) else Color(0xFFF1F5F9)
                ),
                border = BorderStroke(1.5.dp, PoliceGold.copy(alpha = 0.7f))
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    // Platina Militar Atual em Destaque
                    InsigniaMilitarPlatina(
                        patente = patenteInfo.patenteAtual,
                        isConquistada = true,
                        isAtual = true,
                        modifier = Modifier
                            .width(58.dp)
                            .height(86.dp)
                    )

                    Column(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Surface(
                                shape = RoundedCornerShape(4.dp),
                                color = PoliceGold.copy(alpha = 0.2f)
                            ) {
                                Text(
                                    text = "PATENTE ATUAL",
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        fontWeight = FontWeight.ExtraBold,
                                        color = PoliceGold,
                                        fontSize = 9.sp
                                    ),
                                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                )
                            }

                            Text(
                                text = patenteInfo.patenteAtual.categoriaMilitar,
                                style = MaterialTheme.typography.labelSmall.copy(
                                    color = Color(0xFF94A3B8),
                                    fontSize = 10.sp
                                )
                            )
                        }

                        Text(
                            text = patenteInfo.patenteAtual.titulo,
                            style = MaterialTheme.typography.titleLarge.copy(
                                fontWeight = FontWeight.ExtraBold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        )

                        Text(
                            text = patenteInfo.patenteAtual.descricaoDivisa,
                            style = MaterialTheme.typography.bodySmall.copy(
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                fontSize = 11.sp,
                                lineHeight = 15.sp
                            )
                        )

                        if (!patenteInfo.isMaxPatente && patenteInfo.proximaPatente != null) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Text(
                                    text = "Próxima promoção:",
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        color = Color(0xFF94A3B8),
                                        fontSize = 11.sp
                                    )
                                )
                                Text(
                                    text = patenteInfo.proximaPatente.titulo,
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        fontWeight = FontWeight.ExtraBold,
                                        color = PoliceGold,
                                        fontSize = 11.sp
                                    )
                                )
                            }

                            val proxNecessarias = patenteInfo.proximaPatente.fasesNecessarias
                            val fasesRestantes = (proxNecessarias - patenteInfo.fasesVencidasCount).coerceAtLeast(0)
                            val proxFraction = if (proxNecessarias > 0) {
                                (patenteInfo.fasesVencidasCount.toFloat() / proxNecessarias.toFloat()).coerceIn(0f, 1f)
                            } else 1f

                            LinearProgressIndicator(
                                progress = { proxFraction },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(6.dp)
                                    .clip(RoundedCornerShape(3.dp)),
                                color = PoliceGold,
                                trackColor = PoliceGold.copy(alpha = 0.2f),
                                strokeCap = StrokeCap.Round
                            )

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(
                                    text = "Faltam $fasesRestantes fase(s) com ≥ 70%",
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        fontSize = 10.sp
                                    )
                                )
                                Text(
                                    text = "${patenteInfo.fasesVencidasCount} de ${patenteInfo.proximaPatente.fasesNecessarias}",
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        fontWeight = FontWeight.Bold,
                                        color = if (isDarkMode) PoliceGoldLight else PoliceGold,
                                        fontSize = 10.sp
                                    )
                                )
                            }
                        } else {
                            Surface(
                                shape = RoundedCornerShape(4.dp),
                                color = PoliceGold.copy(alpha = 0.25f)
                            ) {
                                Text(
                                    text = "👑 GRADUAÇÃO MÁXIMA MILITAR ALCANÇADA!",
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        fontWeight = FontWeight.ExtraBold,
                                        color = if (isDarkMode) PoliceGoldLight else PoliceGold,
                                        fontSize = 10.sp
                                    ),
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                )
                            }
                        }
                    }
                }
            }
        }

        // Título da Seção do Quadro de Postos
        item(span = { GridItemSpan(maxLineSpan) }) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp, bottom = 2.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "Todas as Graduações e Postos",
                    style = MaterialTheme.typography.titleSmall.copy(
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                )
                Text(
                    text = "${patenteInfo.fasesVencidasCount} de 17 promoções",
                    style = MaterialTheme.typography.labelSmall.copy(
                        fontWeight = FontWeight.Bold,
                        color = PoliceGold
                    )
                )
            }
        }

        // Renderiza as 18 patentes/medalhas
        items(hierarquia, key = { it.name }) { patente ->
            val isConquistada = patente.nivel <= nivelAtual
            val isAtual = patente.nivel == nivelAtual

            ItemQuadroMedalha(
                patente = patente,
                isConquistada = isConquistada,
                isAtual = isAtual,
                fasesConcluidas = patenteInfo.fasesVencidasCount,
                onClick = { onSelectPatente(patente) }
            )
        }
    }
}
