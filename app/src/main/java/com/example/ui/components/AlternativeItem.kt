package com.example.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.Alternative
import com.example.ui.theme.PoliceError
import com.example.ui.theme.PoliceGold
import com.example.ui.theme.PoliceSuccess
import com.example.ui.theme.TacticalBorder
import com.example.ui.theme.TacticalSurface
import com.example.ui.theme.TextPrimary

@Composable
fun AlternativeItem(
    alternative: Alternative,
    isSelected: Boolean,
    isCorrect: Boolean,
    hasAnswered: Boolean,
    onSelect: () -> Unit,
    modifier: Modifier = Modifier
) {
    // Determine card background and border color based on state
    val backgroundColor by animateColorAsState(
        targetValue = when {
            hasAnswered && isCorrect -> Color(0xFF064E3B).copy(alpha = 0.8f) // Green container
            hasAnswered && isSelected && !isCorrect -> Color(0xFF7F1D1D).copy(alpha = 0.8f) // Red container
            isSelected -> Color(0xFF1E293B)
            else -> TacticalSurface
        },
        label = "alternative_bg_color"
    )

    val borderColor by animateColorAsState(
        targetValue = when {
            hasAnswered && isCorrect -> PoliceSuccess
            hasAnswered && isSelected && !isCorrect -> PoliceError
            isSelected -> PoliceGold
            else -> TacticalBorder
        },
        label = "alternative_border_color"
    )

    val letterBadgeBg = when {
        hasAnswered && isCorrect -> PoliceSuccess
        hasAnswered && isSelected && !isCorrect -> PoliceError
        isSelected -> PoliceGold
        else -> Color(0xFF21262D)
    }

    val letterTextColor = when {
        hasAnswered && isCorrect -> Color.White
        hasAnswered && isSelected && !isCorrect -> Color.White
        isSelected -> Color.Black
        else -> TextPrimary
    }

    Card(
        modifier = modifier
            .fillMaxWidth()
            .defaultMinSize(minHeight = 56.dp)
            .testTag("alternative_${alternative.letter.lowercase()}")
            .clickable(enabled = !hasAnswered) { onSelect() },
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = backgroundColor),
        border = BorderStroke(1.5.dp, borderColor),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Letter Circle Badge
            Surface(
                modifier = Modifier.size(36.dp),
                shape = CircleShape,
                color = letterBadgeBg
            ) {
                Box(contentAlignment = Alignment.Center) {
                    if (hasAnswered && isCorrect) {
                        Icon(
                            imageVector = Icons.Default.Check,
                            contentDescription = "Correta",
                            tint = Color.White,
                            modifier = Modifier.size(20.dp)
                        )
                    } else if (hasAnswered && isSelected && !isCorrect) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = "Incorreta",
                            tint = Color.White,
                            modifier = Modifier.size(20.dp)
                        )
                    } else {
                        Text(
                            text = alternative.letter,
                            style = MaterialTheme.typography.labelLarge.copy(
                                fontWeight = FontWeight.Bold,
                                color = letterTextColor,
                                fontSize = 15.sp
                            )
                        )
                    }
                }
            }

            // Alternative text
            Text(
                text = alternative.text,
                style = MaterialTheme.typography.bodyLarge.copy(
                    color = TextPrimary,
                    lineHeight = 22.sp
                ),
                modifier = Modifier.weight(1f)
            )
        }
    }
}
