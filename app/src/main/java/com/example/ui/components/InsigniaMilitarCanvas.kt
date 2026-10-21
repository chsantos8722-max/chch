package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.MilitaryTech
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Fill
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.PatenteExercitoBrasileiro
import com.example.ui.theme.PoliceGold
import com.example.ui.theme.PoliceGoldLight
import com.example.ui.theme.PoliceSuccess
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

/**
 * Desenha a platina militar oficial com suas divisas, estrelas ou rosetas
 * exatamente de acordo com o modelo de Postos e Graduações do Exército Brasileiro.
 */
@Composable
fun InsigniaMilitarPlatina(
    patente: PatenteExercitoBrasileiro,
    modifier: Modifier = Modifier,
    isConquistada: Boolean = true,
    isAtual: Boolean = false,
    showBorderGlow: Boolean = false
) {
    val militaryGreen = if (isConquistada) Color(0xFF233827) else Color(0xFF1E2820)
    val militaryGreenDark = if (isConquistada) Color(0xFF162419) else Color(0xFF141A15)
    val insigniaWhite = if (isConquistada) Color(0xFFF8FAFC) else Color(0xFF64748B)
    val goldColor = if (isConquistada) PoliceGold else Color(0xFF64748B)
    val borderColor = when {
        isAtual -> PoliceGold
        isConquistada -> Color(0xFFCBD5E1)
        else -> Color(0xFF334155)
    }

    Box(
        modifier = modifier
            .clip(RoundedCornerShape(6.dp))
            .background(
                Brush.verticalGradient(
                    colors = listOf(militaryGreen, militaryGreenDark)
                )
            ),
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val w = size.width
            val h = size.height

            // 1. Moldura externa da platina
            val strokeW = (w * 0.045f).coerceIn(1.5f, 4f)
            drawRoundRect(
                color = borderColor,
                topLeft = Offset(strokeW / 2, strokeW / 2),
                size = Size(w - strokeW, h - strokeW),
                cornerRadius = CornerRadius(w * 0.08f, w * 0.08f),
                style = Stroke(width = strokeW)
            )

            // Linha interna fina tática
            drawRoundRect(
                color = if (isAtual) PoliceGold.copy(alpha = 0.5f) else Color.Black.copy(alpha = 0.35f),
                topLeft = Offset(strokeW * 1.5f, strokeW * 1.5f),
                size = Size(w - strokeW * 3f, h - strokeW * 3f),
                cornerRadius = CornerRadius(w * 0.06f, w * 0.06f),
                style = Stroke(width = 1f)
            )

            val centerX = w / 2f
            val centerY = h / 2f

            // 2. Desenho específico de cada tipo de insígnia
            when {
                // RECRUTA: Tarjeta ou ombreira inicial limpa com detalhe sutil
                patente == PatenteExercitoBrasileiro.RECRUTA -> {
                    drawCircle(
                        color = insigniaWhite.copy(alpha = 0.35f),
                        radius = w * 0.16f,
                        center = Offset(centerX, centerY),
                        style = Stroke(width = strokeW * 0.8f)
                    )
                }

                // GRADUAÇÕES DE PRAÇAS: SOLDADO A 1º SARGENTO (DIVISAS CHEVRON ^)
                patente.chevronCount > 0 -> {
                    desenharDivisasChevrons(
                        scope = this,
                        count = patente.chevronCount,
                        color = insigniaWhite,
                        strokeWidth = strokeW * 1.15f
                    )
                }

                // SUBTENENTE: LOSANGO VAZADO (◇)
                patente.hasLosango -> {
                    desenharLosangoSubtenente(
                        scope = this,
                        color = insigniaWhite,
                        strokeWidth = strokeW * 1.2f
                    )
                }

                // ASPIRANTE A OFICIAL: 1 ESTRELA CHEIA
                patente.estrelaCount == 1 -> {
                    desenharEstrela(
                        scope = this,
                        centerX = centerX,
                        centerY = centerY,
                        outerRadius = w * 0.28f,
                        innerRadius = w * 0.12f,
                        color = insigniaWhite,
                        isFilled = true
                    )
                }

                // OFICIAIS SUBALTERNOS E INTERMEDIÁRIOS (2º TEN, 1º TEN, CAPITÃO)
                patente.rosetaCount == 0 && !patente.hasResplendor && patente.estrelaOficialCount in 1..3 -> {
                    desenharEstrelasOficiais(
                        scope = this,
                        count = patente.estrelaOficialCount,
                        color = insigniaWhite,
                        strokeWidth = strokeW
                    )
                }

                // OFICIAIS SUPERIORES (MAJOR, TENENTE CORONEL, CORONEL): ROSETAS + ESTRELAS
                patente.rosetaCount > 0 && !patente.hasResplendor -> {
                    desenharOficiaisSuperiores(
                        scope = this,
                        rosetas = patente.rosetaCount,
                        estrelas = patente.estrelaOficialCount,
                        color = insigniaWhite,
                        goldColor = goldColor,
                        strokeWidth = strokeW
                    )
                }

                // OFICIAIS GENERAIS (GEN BRIGADA, GEN DIVISÃO, GEN EXÉRCITO, MARECHAL): RESPLENDOR + ESTRELAS
                patente.hasResplendor -> {
                    desenharGenerais(
                        scope = this,
                        estrelas = patente.estrelaOficialCount,
                        color = insigniaWhite,
                        goldColor = goldColor,
                        strokeWidth = strokeW
                    )
                }
            }
        }
    }
}

/**
 * Desenha as divisas do Exército (1 a 5 divisas sobrepostas em formato ^)
 */
private fun desenharDivisasChevrons(
    scope: DrawScope,
    count: Int,
    color: Color,
    strokeWidth: Float
) {
    val w = scope.size.width
    val h = scope.size.height
    val centerX = w / 2f

    val chevronWidth = w * 0.62f
    val chevronHeight = h * 0.14f
    val left = centerX - chevronWidth / 2f
    val right = centerX + chevronWidth / 2f

    // Espaçamento vertical entre cada divisa
    val spacing = when (count) {
        1 -> 0f
        2 -> h * 0.18f
        3 -> h * 0.15f
        4 -> h * 0.12f
        else -> h * 0.10f
    }

    val totalSpan = (count - 1) * spacing + chevronHeight
    val startY = (h - totalSpan) / 2f

    for (i in 0 until count) {
        val y = startY + i * spacing
        val path = Path().apply {
            moveTo(left, y + chevronHeight)
            lineTo(centerX, y)
            lineTo(right, y + chevronHeight)
        }
        scope.drawPath(
            path = path,
            color = color,
            style = Stroke(
                width = strokeWidth,
                cap = StrokeCap.Round,
                join = StrokeJoin.Round
            )
        )
    }
}

/**
 * Desenha o losango característico de Subtenente
 */
private fun desenharLosangoSubtenente(
    scope: DrawScope,
    color: Color,
    strokeWidth: Float
) {
    val w = scope.size.width
    val h = scope.size.height
    val cx = w / 2f
    val cy = h / 2f

    val halfW = w * 0.28f
    val halfH = h * 0.32f

    val path = Path().apply {
        moveTo(cx, cy - halfH)
        lineTo(cx + halfW, cy)
        lineTo(cx, cy + halfH)
        lineTo(cx - halfW, cy)
        close()
    }

    scope.drawPath(
        path = path,
        color = color,
        style = Stroke(
            width = strokeWidth,
            join = StrokeJoin.Miter
        )
    )
}

/**
 * Desenha estrelas verticais para 1º/2º Tenente e Capitão
 */
private fun desenharEstrelasOficiais(
    scope: DrawScope,
    count: Int,
    color: Color,
    strokeWidth: Float
) {
    val w = scope.size.width
    val h = scope.size.height
    val cx = w / 2f

    val starOuterR = (w * 0.17f).coerceAtMost(h * 0.12f)
    val starInnerR = starOuterR * 0.45f

    val positions = when (count) {
        1 -> listOf(h / 2f)
        2 -> listOf(h * 0.35f, h * 0.65f)
        3 -> listOf(h * 0.25f, h * 0.50f, h * 0.75f)
        else -> listOf(h / 2f)
    }

    for (y in positions) {
        desenharEstrela(
            scope = scope,
            centerX = cx,
            centerY = y,
            outerRadius = starOuterR,
            innerRadius = starInnerR,
            color = color,
            isFilled = true
        )
        // Círculo central da estrela de oficial
        scope.drawCircle(
            color = Color(0xFF162419),
            radius = starInnerR * 0.7f,
            center = Offset(cx, y),
            style = Fill
        )
        scope.drawCircle(
            color = color,
            radius = starInnerR * 0.45f,
            center = Offset(cx, y),
            style = Fill
        )
    }
}

/**
 * Desenha oficiais superiores: Major (1 roseta + 2 estrelas), Ten Cel (2 rosetas + 1 estrela), Coronel (3 rosetas)
 */
private fun desenharOficiaisSuperiores(
    scope: DrawScope,
    rosetas: Int,
    estrelas: Int,
    color: Color,
    goldColor: Color,
    strokeWidth: Float
) {
    val w = scope.size.width
    val h = scope.size.height
    val cx = w / 2f

    val totalItems = rosetas + estrelas
    val itemRadius = (w * 0.16f).coerceAtMost(h * 0.11f)
    val positions = when (totalItems) {
        1 -> listOf(h * 0.5f)
        2 -> listOf(h * 0.35f, h * 0.65f)
        3 -> listOf(h * 0.24f, h * 0.50f, h * 0.76f)
        else -> listOf(h * 0.5f)
    }

    // Desenha rosetas primeiro (no topo)
    for (i in 0 until rosetas) {
        val y = positions[i]
        desenharRoseta(
            scope = scope,
            centerX = cx,
            centerY = y,
            radius = itemRadius,
            color = color,
            centerColor = goldColor
        )
    }

    // Desenha estrelas abaixo das rosetas
    for (i in 0 until estrelas) {
        val y = positions[rosetas + i]
        desenharEstrela(
            scope = scope,
            centerX = cx,
            centerY = y,
            outerRadius = itemRadius * 0.95f,
            innerRadius = itemRadius * 0.42f,
            color = color,
            isFilled = true
        )
    }
}

/**
 * Desenha oficiais generais: Brasão/Resplendor no topo + estrelas
 */
private fun desenharGenerais(
    scope: DrawScope,
    estrelas: Int,
    color: Color,
    goldColor: Color,
    strokeWidth: Float
) {
    val w = scope.size.width
    val h = scope.size.height
    val cx = w / 2f

    // 1. Resplendor / Brasão da República no topo
    val resplendorY = h * 0.30f
    desenharResplendor(
        scope = scope,
        centerX = cx,
        centerY = resplendorY,
        radius = w * 0.22f,
        color = color,
        goldColor = goldColor
    )

    // 2. Estrelas de General
    val starR = (w * 0.11f).coerceAtMost(h * 0.08f)
    val innerR = starR * 0.42f

    when (estrelas) {
        2 -> { // General de Brigada
            desenharEstrela(scope, cx - w * 0.18f, h * 0.70f, starR, innerR, color, true)
            desenharEstrela(scope, cx + w * 0.18f, h * 0.70f, starR, innerR, color, true)
        }
        3 -> { // General de Divisão
            desenharEstrela(scope, cx, h * 0.58f, starR, innerR, color, true)
            desenharEstrela(scope, cx - w * 0.20f, h * 0.75f, starR, innerR, color, true)
            desenharEstrela(scope, cx + w * 0.20f, h * 0.75f, starR, innerR, color, true)
        }
        4 -> { // General de Exército (em cruz)
            desenharEstrela(scope, cx, h * 0.56f, starR, innerR, color, true)
            desenharEstrela(scope, cx - w * 0.20f, h * 0.69f, starR, innerR, color, true)
            desenharEstrela(scope, cx + w * 0.20f, h * 0.69f, starR, innerR, color, true)
            desenharEstrela(scope, cx, h * 0.82f, starR, innerR, color, true)
        }
        5 -> { // Marechal (em coroa)
            desenharEstrela(scope, cx, h * 0.54f, starR, innerR, goldColor, true)
            desenharEstrela(scope, cx - w * 0.22f, h * 0.66f, starR, innerR, goldColor, true)
            desenharEstrela(scope, cx + w * 0.22f, h * 0.66f, starR, innerR, goldColor, true)
            desenharEstrela(scope, cx - w * 0.14f, h * 0.80f, starR, innerR, goldColor, true)
            desenharEstrela(scope, cx + w * 0.14f, h * 0.80f, starR, innerR, goldColor, true)
        }
    }
}

/**
 * Utilitário de desenho vetorial de estrela de 5 pontas
 */
private fun desenharEstrela(
    scope: DrawScope,
    centerX: Float,
    centerY: Float,
    outerRadius: Float,
    innerRadius: Float,
    color: Color,
    isFilled: Boolean
) {
    val path = Path()
    val step = PI / 5.0
    var angle = -PI / 2.0

    path.moveTo(
        (centerX + outerRadius * cos(angle)).toFloat(),
        (centerY + outerRadius * sin(angle)).toFloat()
    )

    for (i in 1..5) {
        angle += step
        path.lineTo(
            (centerX + innerRadius * cos(angle)).toFloat(),
            (centerY + innerRadius * sin(angle)).toFloat()
        )
        angle += step
        path.lineTo(
            (centerX + outerRadius * cos(angle)).toFloat(),
            (centerY + outerRadius * sin(angle)).toFloat()
        )
    }
    path.close()

    if (isFilled) {
        scope.drawPath(path, color, style = Fill)
    } else {
        scope.drawPath(path, color, style = Stroke(width = outerRadius * 0.18f))
    }
}

/**
 * Desenha a roseta militar (emblema floral de oficial superior)
 */
private fun desenharRoseta(
    scope: DrawScope,
    centerX: Float,
    centerY: Float,
    radius: Float,
    color: Color,
    centerColor: Color
) {
    // 8 pétalas irradiando
    val petals = 8
    val petalRadius = radius * 0.38f
    val dist = radius * 0.55f

    for (i in 0 until petals) {
        val angle = (2 * PI / petals) * i
        val px = centerX + (dist * cos(angle)).toFloat()
        val py = centerY + (dist * sin(angle)).toFloat()
        scope.drawCircle(
            color = color,
            radius = petalRadius,
            center = Offset(px, py),
            style = Stroke(width = radius * 0.12f)
        )
    }

    // Círculo central
    scope.drawCircle(
        color = centerColor,
        radius = radius * 0.32f,
        center = Offset(centerX, centerY),
        style = Fill
    )
    scope.drawCircle(
        color = Color(0xFF162419),
        radius = radius * 0.15f,
        center = Offset(centerX, centerY),
        style = Fill
    )
}

/**
 * Desenha o Resplendor das Armas Nacionais dos Oficiais Generais
 */
private fun desenharResplendor(
    scope: DrawScope,
    centerX: Float,
    centerY: Float,
    radius: Float,
    color: Color,
    goldColor: Color
) {
    // Raios do resplendor
    val rays = 12
    for (i in 0 until rays) {
        val angle = (2 * PI / rays) * i
        val startX = centerX + (radius * 0.55f * cos(angle)).toFloat()
        val startY = centerY + (radius * 0.55f * sin(angle)).toFloat()
        val endX = centerX + (radius * 0.95f * cos(angle)).toFloat()
        val endY = centerY + (radius * 0.95f * sin(angle)).toFloat()
        scope.drawLine(
            color = color.copy(alpha = 0.85f),
            start = Offset(startX, startY),
            end = Offset(endX, endY),
            strokeWidth = radius * 0.10f,
            cap = StrokeCap.Round
        )
    }

    // Escudo central das armas
    scope.drawCircle(
        color = goldColor,
        radius = radius * 0.52f,
        center = Offset(centerX, centerY),
        style = Fill
    )
    scope.drawCircle(
        color = Color(0xFF162419),
        radius = radius * 0.40f,
        center = Offset(centerX, centerY),
        style = Fill
    )
    // Pequena estrela interna
    desenharEstrela(
        scope = scope,
        centerX = centerX,
        centerY = centerY,
        outerRadius = radius * 0.28f,
        innerRadius = radius * 0.12f,
        color = color,
        isFilled = true
    )
}

/**
 * Item individual no Quadro de Medalhas e Postos Militares
 */
@Composable
fun ItemQuadroMedalha(
    patente: PatenteExercitoBrasileiro,
    isConquistada: Boolean,
    isAtual: Boolean,
    fasesConcluidas: Int,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val borderColor = when {
        isAtual -> PoliceGold
        isConquistada -> PoliceSuccess.copy(alpha = 0.6f)
        else -> MaterialTheme.colorScheme.outline.copy(alpha = 0.25f)
    }

    val cardBg = when {
        isAtual -> PoliceGold.copy(alpha = 0.12f)
        isConquistada -> MaterialTheme.colorScheme.surface
        else -> MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f)
    }

    Card(
        modifier = modifier
            .clip(RoundedCornerShape(12.dp))
            .clickable { onClick() }
            .testTag("item_quadro_${patente.name.lowercase()}"),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = cardBg),
        border = BorderStroke(if (isAtual) 1.5.dp else 1.dp, borderColor)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            // Platina Militar Desenhada em Canvas
            InsigniaMilitarPlatina(
                patente = patente,
                isConquistada = isConquistada,
                isAtual = isAtual,
                modifier = Modifier
                    .width(52.dp)
                    .height(76.dp)
            )

            // Nome do Posto / Graduação
            Text(
                text = patente.nomeQuadro,
                style = MaterialTheme.typography.labelSmall.copy(
                    fontWeight = FontWeight.Bold,
                    fontSize = 10.sp,
                    color = if (isAtual) PoliceGold else (if (isConquistada) MaterialTheme.colorScheme.onSurface else MaterialTheme.colorScheme.onSurfaceVariant)
                ),
                maxLines = 1,
                textAlign = TextAlign.Center
            )

            // Status da Conquista
            when {
                isAtual -> {
                    Surface(
                        shape = RoundedCornerShape(4.dp),
                        color = PoliceGold.copy(alpha = 0.25f)
                    ) {
                        Text(
                            text = "ATUAL",
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontWeight = FontWeight.ExtraBold,
                                color = PoliceGold,
                                fontSize = 8.5.sp
                            ),
                            modifier = Modifier.padding(horizontal = 4.dp, vertical = 2.dp)
                        )
                    }
                }
                isConquistada -> {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(2.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.CheckCircle,
                            contentDescription = "Conquistada",
                            tint = PoliceSuccess,
                            modifier = Modifier.size(11.dp)
                        )
                        Text(
                            text = "GANHA",
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontWeight = FontWeight.Bold,
                                color = PoliceSuccess,
                                fontSize = 8.5.sp
                            )
                        )
                    }
                }
                else -> {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(2.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Lock,
                            contentDescription = "Bloqueada",
                            tint = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.6f),
                            modifier = Modifier.size(10.dp)
                        )
                        Text(
                            text = "${patente.nivel} fases",
                            style = MaterialTheme.typography.labelSmall.copy(
                                color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f),
                                fontSize = 8.5.sp
                            )
                        )
                    }
                }
            }
        }
    }
}
