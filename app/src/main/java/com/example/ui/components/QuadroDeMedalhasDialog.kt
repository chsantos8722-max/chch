package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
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
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.model.PatenteExercitoBrasileiro
import com.example.model.PatenteProgressoInfo
import com.example.ui.theme.PoliceBlue
import com.example.ui.theme.PoliceGold
import com.example.ui.theme.PoliceGoldLight
import com.example.ui.theme.PoliceSuccess

/**
 * Diálogo do Quadro de Medalhas e Postos do Exército Brasileiro.
 * Apresenta todas as 18 patentes/insígnias com divisas oficiais,
 * destacando a patente atual, divisas conquistadas e próximas promoções.
 */
@Composable
fun QuadroDeMedalhasDialog(
    patenteInfo: PatenteProgressoInfo,
    isDarkMode: Boolean,
    onDismiss: () -> Unit
) {
    var selectedPatenteForDetail by remember { mutableStateOf<PatenteExercitoBrasileiro?>(null) }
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
                // Topo: Cabeçalho Militar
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
                        .padding(horizontal = 16.dp, vertical = 14.dp)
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
                                    text = "POSTOS E GRADUAÇÕES",
                                    style = MaterialTheme.typography.titleMedium.copy(
                                        fontWeight = FontWeight.ExtraBold,
                                        color = if (isDarkMode) PoliceGoldLight else PoliceGold,
                                        letterSpacing = 1.sp
                                    )
                                )
                                Text(
                                    text = "Quadro de Medalhas & Divisas do Exército",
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

                // Conteúdo: Grid de Patentes e Platinas
                LazyVerticalGrid(
                    columns = GridCells.Adaptive(minSize = 96.dp),
                    modifier = Modifier
                        .weight(1f)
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
                                        Surface(
                                            shape = RoundedCornerShape(6.dp),
                                            color = PoliceGold.copy(alpha = 0.15f),
                                            modifier = Modifier.padding(top = 2.dp)
                                        ) {
                                            Text(
                                                text = "🎯 Próxima Divisa: ${patenteInfo.proximaPatente.titulo} (ao vencer 1 fase com ≥ 70%)",
                                                style = MaterialTheme.typography.labelSmall.copy(
                                                    fontWeight = FontWeight.Bold,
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

                    // Item Span: Título da Seção do Quadro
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
                            onClick = { selectedPatenteForDetail = patente }
                        )
                    }
                }

                // Rodapé com instrução tática
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    color = if (isDarkMode) Color(0xFF1E293B).copy(alpha = 0.8f) else Color(0xFFE2E8F0)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 10.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = "💡 Cada fase vencida com ≥ 70% promove você à próxima graduação!",
                            style = MaterialTheme.typography.bodySmall.copy(
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                fontSize = 11.sp
                            )
                        )
                        TextButton(onClick = onDismiss) {
                            Text("Fechar", fontWeight = FontWeight.Bold, color = PoliceGold)
                        }
                    }
                }
            }
        }
    }

    // Modal de Detalhe ao tocar em uma medalha / platina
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
