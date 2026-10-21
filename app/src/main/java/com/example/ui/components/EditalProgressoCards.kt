package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.LockOpen
import androidx.compose.material.icons.filled.MilitaryTech
import androidx.compose.material.icons.filled.RestartAlt
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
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
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.EditalProgressoCompleto
import com.example.model.FaseItemEdital
import com.example.model.PatenteExercitoBrasileiro
import com.example.model.PatenteProgressoInfo
import com.example.ui.theme.PoliceBlue
import com.example.ui.theme.PoliceGold
import com.example.ui.theme.PoliceGoldLight
import com.example.ui.theme.PoliceSuccess

/**
 * Card Visual 1: PATENTE (Hierarquia do Exército Brasileiro).
 * Exibe a patente atual, próxima patente, insígnia textual, barra de progresso
 * e critério necessário para promoção linear por fases vencidas.
 */
@Composable
fun PatenteCard(
    patenteInfo: PatenteProgressoInfo,
    isDarkMode: Boolean,
    modifier: Modifier = Modifier,
    onClose: (() -> Unit)? = null,
    onOpenQuadroMedalhas: (() -> Unit)? = null
) {
    var showHierarchyModal by remember { mutableStateOf(false) }

    val animatedProgress by animateFloatAsState(
        targetValue = patenteInfo.progressoFracaoCarreira,
        animationSpec = tween(durationMillis = 800),
        label = "patente_progress_anim"
    )

    Card(
        modifier = modifier
            .fillMaxWidth()
            .testTag("patente_card"),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        border = BorderStroke(1.dp, PoliceGold.copy(alpha = 0.5f)),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Header: Título + Badge / Insígnia Textual + Platina Militar Oficial
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    InsigniaMilitarPlatina(
                        patente = patenteInfo.patenteAtual,
                        isConquistada = true,
                        isAtual = true,
                        modifier = Modifier
                            .width(36.dp)
                            .height(52.dp)
                    )

                    Column {
                        Text(
                            text = patenteInfo.patenteAtual.titulo,
                            style = MaterialTheme.typography.titleLarge.copy(
                                color = MaterialTheme.colorScheme.onSurface,
                                fontWeight = FontWeight.ExtraBold
                            )
                        )
                        Text(
                            text = patenteInfo.patenteAtual.descricaoDivisa,
                            style = MaterialTheme.typography.bodySmall.copy(
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                fontSize = 11.sp
                            ),
                            maxLines = 2
                        )
                    }
                }

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    // Insígnia Textual da Patente
                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = PoliceGold.copy(alpha = 0.2f),
                        border = BorderStroke(1.dp, PoliceGold.copy(alpha = 0.6f)),
                        modifier = Modifier.testTag("patente_insignia_badge")
                    ) {
                        Text(
                            text = patenteInfo.patenteAtual.insignia,
                            style = MaterialTheme.typography.labelMedium.copy(
                                fontWeight = FontWeight.ExtraBold,
                                color = if (isDarkMode) PoliceGoldLight else PoliceGold,
                                fontSize = 11.sp
                            ),
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                        )
                    }

                    if (onClose != null) {
                        IconButton(
                            onClick = onClose,
                            modifier = Modifier.size(32.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Close,
                                contentDescription = "Fechar card da patente",
                                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    }
                }
            }

            // Bloco de Patente Atual e Próxima Patente
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(14.dp),
                color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.3f))
            ) {
                Column(
                    modifier = Modifier.padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column {
                            Text(
                                text = "Patente Atual",
                                style = MaterialTheme.typography.labelSmall.copy(
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            )
                            Text(
                                text = patenteInfo.patenteAtual.titulo,
                                style = MaterialTheme.typography.titleLarge.copy(
                                    fontWeight = FontWeight.ExtraBold,
                                    color = MaterialTheme.colorScheme.onSurface
                                ),
                                modifier = Modifier.testTag("patente_atual_text")
                            )
                        }

                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = PoliceBlue.copy(alpha = 0.15f),
                            border = BorderStroke(1.dp, PoliceBlue.copy(alpha = 0.3f))
                        ) {
                            Text(
                                text = patenteInfo.patenteAtual.categoriaMilitar,
                                style = MaterialTheme.typography.labelSmall.copy(
                                    color = PoliceBlue,
                                    fontWeight = FontWeight.Bold
                                ),
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                            )
                        }
                    }

                    HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.2f))

                    // Próxima Patente
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = "Próxima Patente:",
                            style = MaterialTheme.typography.bodyMedium.copy(
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        )

                        if (patenteInfo.isMaxPatente) {
                            Surface(
                                shape = RoundedCornerShape(8.dp),
                                color = PoliceGold.copy(alpha = 0.25f),
                                border = BorderStroke(1.dp, PoliceGold)
                            ) {
                                Text(
                                    text = "Patente máxima alcançada",
                                    style = MaterialTheme.typography.labelMedium.copy(
                                        color = if (isDarkMode) PoliceGoldLight else PoliceGold,
                                        fontWeight = FontWeight.ExtraBold
                                    ),
                                    modifier = Modifier
                                        .padding(horizontal = 10.dp, vertical = 4.dp)
                                        .testTag("patente_maxima_text")
                                )
                            }
                        } else {
                            Text(
                                text = patenteInfo.proximaPatente?.titulo ?: "",
                                style = MaterialTheme.typography.titleMedium.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = if (isDarkMode) PoliceGoldLight else PoliceGold
                                ),
                                modifier = Modifier.testTag("proxima_patente_text")
                            )
                        }
                    }

                    if (patenteInfo.extraPatenteXp > 0 || patenteInfo.streakDays > 0) {
                        HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.2f))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Surface(
                                shape = RoundedCornerShape(6.dp),
                                color = PoliceGold.copy(alpha = 0.2f)
                            ) {
                                Text(
                                    text = "⚡ XP BÔNUS (CHECK-IN): +${patenteInfo.extraPatenteXp} XP",
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        color = if (isDarkMode) PoliceGoldLight else PoliceGold,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 10.sp
                                    ),
                                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 3.dp)
                                )
                            }

                            if (patenteInfo.streakDays > 0) {
                                Surface(
                                    shape = RoundedCornerShape(6.dp),
                                    color = Color(0xFFF97316).copy(alpha = 0.2f)
                                ) {
                                    Text(
                                        text = "🔥 ${patenteInfo.streakDays} dias seguidos",
                                        style = MaterialTheme.typography.labelSmall.copy(
                                            color = Color(0xFFF97316),
                                            fontWeight = FontWeight.Bold,
                                            fontSize = 10.sp
                                        ),
                                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 3.dp)
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Barra de Progresso da Carreira Militar
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Progresso:",
                        style = MaterialTheme.typography.labelSmall.copy(
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    )
                    Text(
                        text = "${patenteInfo.fasesVencidasCount} de ${PatenteExercitoBrasileiro.hierarquiaOrdenada.size - 1} promoções (${patenteInfo.progressoPercentualCarreira}%)",
                        style = MaterialTheme.typography.labelSmall.copy(
                            color = PoliceGold,
                            fontWeight = FontWeight.Bold
                        ),
                        modifier = Modifier.testTag("patente_progresso_numerico")
                    )
                }

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(14.dp)
                        .clip(RoundedCornerShape(7.dp))
                        .background(MaterialTheme.colorScheme.surfaceVariant)
                        .testTag("patente_progress_bar")
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth(fraction = animatedProgress.coerceAtLeast(0.02f))
                            .fillMaxSize()
                            .clip(RoundedCornerShape(7.dp))
                            .background(
                                Brush.horizontalGradient(
                                    colors = listOf(
                                        PoliceBlue,
                                        Color(0xFF2563EB),
                                        PoliceGold,
                                        PoliceSuccess
                                    )
                                )
                            )
                    )
                }
            }

            // Critério Necessário para Promoção
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(10.dp),
                color = if (patenteInfo.isMaxPatente) PoliceSuccess.copy(alpha = 0.12f) else PoliceGold.copy(alpha = 0.12f),
                border = BorderStroke(
                    1.dp,
                    if (patenteInfo.isMaxPatente) PoliceSuccess.copy(alpha = 0.4f) else PoliceGold.copy(alpha = 0.4f)
                )
            ) {
                Row(
                    modifier = Modifier.padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Icon(
                        imageVector = if (patenteInfo.isMaxPatente) Icons.Default.Verified else Icons.Default.Shield,
                        contentDescription = null,
                        tint = if (patenteInfo.isMaxPatente) PoliceSuccess else PoliceGold,
                        modifier = Modifier.size(20.dp)
                    )

                    Column {
                        Text(
                            text = "CRITÉRIO DE PROMOÇÃO",
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontWeight = FontWeight.Bold,
                                color = if (patenteInfo.isMaxPatente) PoliceSuccess else (if (isDarkMode) PoliceGoldLight else PoliceGold),
                                fontSize = 10.sp
                            )
                        )
                        Text(
                            text = patenteInfo.criterioNecessario,
                            style = MaterialTheme.typography.bodySmall.copy(
                                color = MaterialTheme.colorScheme.onSurface,
                                fontWeight = FontWeight.Medium
                            ),
                            modifier = Modifier.testTag("patente_criterio_text")
                        )
                    }
                }
            }

            // Botão Direto para o Quadro de Medalhas do Exército
            if (onOpenQuadroMedalhas != null) {
                OutlinedButton(
                    onClick = onOpenQuadroMedalhas,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("patente_abrir_quadro_button"),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.outlinedButtonColors(
                        contentColor = PoliceGold
                    ),
                    border = BorderStroke(1.dp, PoliceGold.copy(alpha = 0.6f))
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.MilitaryTech,
                            contentDescription = null,
                            tint = PoliceGold,
                            modifier = Modifier.size(20.dp)
                        )
                        Text(
                            text = "Abrir Quadro de Medalhas & Divisas",
                            style = MaterialTheme.typography.titleSmall.copy(
                                fontWeight = FontWeight.Bold,
                                color = if (isDarkMode) PoliceGoldLight else PoliceGold
                            )
                        )
                    }
                }
            }

            // Botão para ver a hierarquia completa ordenada do Exército Brasileiro
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(8.dp))
                    .clickable { showHierarchyModal = !showHierarchyModal }
                    .padding(vertical = 4.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = if (showHierarchyModal) "Ocultar hierarquia" else "Ver toda hierarquia de patentes (18 postos)",
                    style = MaterialTheme.typography.labelSmall.copy(
                        color = PoliceBlue,
                        fontWeight = FontWeight.Bold
                    )
                )
                Icon(
                    imageVector = if (showHierarchyModal) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                    contentDescription = null,
                    tint = PoliceBlue,
                    modifier = Modifier.size(18.dp)
                )
            }

            AnimatedVisibility(visible = showHierarchyModal) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 4.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    PatenteExercitoBrasileiro.hierarquiaOrdenada.forEachIndexed { index, patente ->
                        val isReached = patenteInfo.fasesVencidasCount >= index
                        val isCurrent = patenteInfo.patenteAtual == patente

                        Surface(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(8.dp),
                            color = when {
                                isCurrent -> PoliceGold.copy(alpha = 0.2f)
                                isReached -> PoliceSuccess.copy(alpha = 0.1f)
                                else -> MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.3f)
                            },
                            border = BorderStroke(
                                1.dp,
                                when {
                                    isCurrent -> PoliceGold
                                    isReached -> PoliceSuccess.copy(alpha = 0.3f)
                                    else -> Color.Transparent
                                }
                            )
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Text(
                                        text = "${index + 1}º",
                                        style = MaterialTheme.typography.labelSmall.copy(
                                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                                            fontWeight = FontWeight.Bold
                                        )
                                    )
                                    Text(
                                        text = patente.titulo,
                                        style = MaterialTheme.typography.labelMedium.copy(
                                            fontWeight = if (isCurrent) FontWeight.ExtraBold else FontWeight.Medium,
                                            color = if (isCurrent) (if (isDarkMode) PoliceGoldLight else PoliceGold) else MaterialTheme.colorScheme.onSurface
                                        )
                                    )
                                }

                                Text(
                                    text = when {
                                        isCurrent -> "ATUAL"
                                        isReached -> "CONQUISTADO"
                                        else -> "Exige ${index} fases"
                                    },
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        color = if (isCurrent) PoliceGold else (if (isReached) PoliceSuccess else MaterialTheme.colorScheme.onSurfaceVariant),
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 10.sp
                                    )
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

/**
 * Card Visual 2: FASES VENCIDAS.
 * Exibe as fases já concluídas pelo usuário, com nome da fase, data de conclusão,
 * status "Vencida/Concluída" e garantia de não retrocesso.
 */
@Composable
fun FasesVencidasCard(
    fasesVencidas: List<FaseItemEdital>,
    isDarkMode: Boolean,
    onResetPhasesAdmin: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    var showAdminResetDialog by remember { mutableStateOf(false) }

    Card(
        modifier = modifier
            .fillMaxWidth()
            .testTag("fases_vencidas_card"),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        border = BorderStroke(1.dp, PoliceSuccess.copy(alpha = 0.5f)),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Header: Título + Badge de contagem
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
                        shape = RoundedCornerShape(12.dp),
                        color = PoliceSuccess.copy(alpha = 0.18f),
                        border = BorderStroke(1.dp, PoliceSuccess.copy(alpha = 0.4f))
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = Icons.Default.CheckCircle,
                                contentDescription = "Fases Vencidas",
                                tint = PoliceSuccess,
                                modifier = Modifier.size(24.dp)
                            )
                        }
                    }

                    Column {
                        Text(
                            text = "FASES VENCIDAS",
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontWeight = FontWeight.ExtraBold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        )
                        Text(
                            text = "Fases concluídas com êxito (acerto ≥ 70%)",
                            style = MaterialTheme.typography.bodySmall.copy(
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        )
                    }
                }

                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = PoliceSuccess.copy(alpha = 0.2f),
                    border = BorderStroke(1.dp, PoliceSuccess.copy(alpha = 0.5f))
                ) {
                    Text(
                        text = "${fasesVencidas.size} Concluídas",
                        style = MaterialTheme.typography.labelSmall.copy(
                            color = PoliceSuccess,
                            fontWeight = FontWeight.ExtraBold
                        ),
                        modifier = Modifier
                            .padding(horizontal = 8.dp, vertical = 4.dp)
                            .testTag("fases_vencidas_count_badge")
                    )
                }
            }

            // Lista de Fases Vencidas ou Estado Vazio
            if (fasesVencidas.isEmpty()) {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.2f))
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(20.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "Nenhuma fase vencida ainda. Vença as fases abertas com 70% ou mais para consolidar seus avanços e subir de patente!",
                            style = MaterialTheme.typography.bodySmall.copy(
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                lineHeight = 18.sp
                            )
                        )
                    }
                }
            } else {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    fasesVencidas.forEach { item ->
                        FaseVencidaItemRow(item = item, isDarkMode = isDarkMode)
                    }
                }

                Text(
                    text = "🔒 Bloqueio de retrocesso ativo: Fases já vencidas permanecem concluídas permanentemente.",
                    style = MaterialTheme.typography.labelSmall.copy(
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        fontSize = 11.sp
                    )
                )
            }

            // Ação administrativa de reset (atende ao requisito: "Não permitir que uma fase vencida volte para 'aberta', salvo ação administrativa de reset")
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End
            ) {
                TextButton(
                    onClick = { showAdminResetDialog = true },
                    modifier = Modifier.testTag("admin_reset_button")
                ) {
                    Icon(
                        imageVector = Icons.Default.RestartAlt,
                        contentDescription = null,
                        modifier = Modifier.size(16.dp),
                        tint = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(modifier = Modifier.size(4.dp))
                    Text(
                        text = "Ação Administrativa de Reset",
                        style = MaterialTheme.typography.labelSmall.copy(
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    )
                }
            }
        }
    }

    if (showAdminResetDialog) {
        AlertDialog(
            onDismissRequest = { showAdminResetDialog = false },
            title = { Text("Reset Administrativo de Fases") },
            text = {
                Text("Esta é uma ação administrativa. Deseja reiniciar todas as fases para o estado inicial? As fases vencidas voltarão para o início.")
            },
            confirmButton = {
                Button(
                    onClick = {
                        onResetPhasesAdmin()
                        showAdminResetDialog = false
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error)
                ) {
                    Text("Confirmar Reset")
                }
            },
            dismissButton = {
                TextButton(onClick = { showAdminResetDialog = false }) {
                    Text("Cancelar")
                }
            }
        )
    }
}

@Composable
private fun FaseVencidaItemRow(
    item: FaseItemEdital,
    isDarkMode: Boolean
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("fase_vencida_${item.id}"),
        shape = RoundedCornerShape(12.dp),
        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
        border = BorderStroke(1.dp, PoliceSuccess.copy(alpha = 0.35f))
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "${item.disciplineTitle} • Fase ${item.phaseNumber}",
                        style = MaterialTheme.typography.labelSmall.copy(
                            color = PoliceSuccess,
                            fontWeight = FontWeight.Bold
                        )
                    )
                    Text(
                        text = item.title,
                        style = MaterialTheme.typography.titleSmall.copy(
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface
                        ),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }

                // Status Vencida/Concluída
                Surface(
                    shape = RoundedCornerShape(6.dp),
                    color = PoliceSuccess.copy(alpha = 0.2f),
                    border = BorderStroke(1.dp, PoliceSuccess.copy(alpha = 0.5f)),
                    modifier = Modifier.testTag("status_vencida_${item.id}")
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.CheckCircle,
                            contentDescription = null,
                            tint = PoliceSuccess,
                            modifier = Modifier.size(12.dp)
                        )
                        Text(
                            text = "Vencida/Concluída",
                            style = MaterialTheme.typography.labelSmall.copy(
                                color = PoliceSuccess,
                                fontWeight = FontWeight.Bold,
                                fontSize = 10.sp
                            )
                        )
                    }
                }
            }

            // Linha com Data de Conclusão e Aproveitamento
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.DateRange,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(14.dp)
                    )
                    Text(
                        text = item.dataConclusaoFormatada ?: "Concluída",
                        style = MaterialTheme.typography.bodySmall.copy(
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            fontSize = 11.sp
                        ),
                        modifier = Modifier.testTag("data_conclusao_${item.id}")
                    )
                }

                if (item.bestScorePercent > 0) {
                    Text(
                        text = "Score: ${item.bestScorePercent}%",
                        style = MaterialTheme.typography.labelSmall.copy(
                            color = PoliceSuccess,
                            fontWeight = FontWeight.Bold
                        )
                    )
                }
            }
        }
    }
}

/**
 * Card Visual 3: FASES ABERTAS.
 * Exibe as fases disponíveis para estudo, status "Aberta/Disponível" e critério para conclusão.
 * Ao concluir uma fase aberta, ela migra automaticamente para "Fases Vencidas" e libera a próxima fase.
 */
@Composable
fun FasesAbertasCard(
    fasesAbertas: List<FaseItemEdital>,
    isDarkMode: Boolean,
    onSelectPhase: (String, String) -> Unit, // disciplineId, phaseId
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .testTag("fases_abertas_card"),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        border = BorderStroke(1.dp, PoliceGold.copy(alpha = 0.5f)),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Header: Título + Badge de contagem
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
                        shape = RoundedCornerShape(12.dp),
                        color = PoliceGold.copy(alpha = 0.18f),
                        border = BorderStroke(1.dp, PoliceGold.copy(alpha = 0.4f))
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = Icons.Default.LockOpen,
                                contentDescription = "Fases Abertas",
                                tint = PoliceGold,
                                modifier = Modifier.size(24.dp)
                            )
                        }
                    }

                    Column {
                        Text(
                            text = "FASES ABERTAS",
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontWeight = FontWeight.ExtraBold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        )
                        Text(
                            text = "Fases disponíveis para estudo e progressão",
                            style = MaterialTheme.typography.bodySmall.copy(
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        )
                    }
                }

                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = PoliceGold.copy(alpha = 0.2f),
                    border = BorderStroke(1.dp, PoliceGold.copy(alpha = 0.5f))
                ) {
                    Text(
                        text = "${fasesAbertas.size} Disponíveis",
                        style = MaterialTheme.typography.labelSmall.copy(
                            color = if (isDarkMode) PoliceGoldLight else PoliceGold,
                            fontWeight = FontWeight.ExtraBold
                        ),
                        modifier = Modifier
                            .padding(horizontal = 8.dp, vertical = 4.dp)
                            .testTag("fases_abertas_count_badge")
                    )
                }
            }

            // Lista de Fases Abertas ou Estado Vazio
            if (fasesAbertas.isEmpty()) {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.2f))
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(20.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "Parabéns! Todas as fases abertas já foram vencidas.",
                            style = MaterialTheme.typography.bodySmall.copy(
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        )
                    }
                }
            } else {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    fasesAbertas.forEach { item ->
                        FaseAbertaItemRow(
                            item = item,
                            isDarkMode = isDarkMode,
                            onClick = { onSelectPhase(item.disciplineId, item.id) }
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun FaseAbertaItemRow(
    item: FaseItemEdital,
    isDarkMode: Boolean,
    onClick: () -> Unit
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("fase_aberta_${item.id}"),
        shape = RoundedCornerShape(12.dp),
        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
        border = BorderStroke(1.dp, PoliceGold.copy(alpha = 0.35f))
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "${item.disciplineTitle} • Fase ${item.phaseNumber}",
                        style = MaterialTheme.typography.labelSmall.copy(
                            color = if (isDarkMode) PoliceGoldLight else PoliceGold,
                            fontWeight = FontWeight.Bold
                        )
                    )
                    Text(
                        text = item.title,
                        style = MaterialTheme.typography.titleSmall.copy(
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface
                        ),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }

                // Status Aberta/Disponível
                Surface(
                    shape = RoundedCornerShape(6.dp),
                    color = PoliceGold.copy(alpha = 0.2f),
                    border = BorderStroke(1.dp, PoliceGold.copy(alpha = 0.5f)),
                    modifier = Modifier.testTag("status_aberta_${item.id}")
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.LockOpen,
                            contentDescription = null,
                            tint = PoliceGold,
                            modifier = Modifier.size(12.dp)
                        )
                        Text(
                            text = "Aberta/Disponível",
                            style = MaterialTheme.typography.labelSmall.copy(
                                color = if (isDarkMode) PoliceGoldLight else PoliceGold,
                                fontWeight = FontWeight.Bold,
                                fontSize = 10.sp
                            )
                        )
                    }
                }
            }

            // Critério para Conclusão
            Surface(
                shape = RoundedCornerShape(6.dp),
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.2f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "Critério de aprovação: Acertar ≥ 70% das questões",
                        style = MaterialTheme.typography.bodySmall.copy(
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            fontSize = 11.sp
                        ),
                        modifier = Modifier.testTag("criterio_fase_${item.id}")
                    )

                    Button(
                        onClick = onClick,
                        shape = RoundedCornerShape(8.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = PoliceGold),
                        contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp),
                        modifier = Modifier
                            .defaultMinSize(minHeight = 32.dp)
                            .testTag("iniciar_fase_${item.id}")
                    ) {
                        Text(
                            text = "Jogar Fase",
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontWeight = FontWeight.Bold,
                                color = Color.Black
                            )
                        )
                        Spacer(modifier = Modifier.size(4.dp))
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                            contentDescription = null,
                            tint = Color.Black,
                            modifier = Modifier.size(12.dp)
                        )
                    }
                }
            }
        }
    }
}
