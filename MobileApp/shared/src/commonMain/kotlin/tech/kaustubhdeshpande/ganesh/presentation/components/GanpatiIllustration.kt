package tech.kaustubhdeshpande.ganesh.presentation.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.scale
import androidx.compose.ui.graphics.drawscope.translate
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import tech.kaustubhdeshpande.ganesh.designsystem.theme.AppTheme

@Composable
fun GanpatiIllustration(
    modifier: Modifier = Modifier.size(240.dp),
    contentDescription: String = "Illustration of Lord Ganpati",
) {
    val accent = AppTheme.colors.primary
    val dark = Color(0xFF542B1B)
    val gold = Color(0xFFF2B94B)
    val face = Color(0xFFFFD6A0)
    val cream = Color(0xFFFFF8E9)
    val vermilion = Color(0xFFB63D24)

    Canvas(modifier = modifier.semantics { this.contentDescription = contentDescription }) {
        val scale = minOf(size.width, size.height) / 300f
        val left = (size.width - 300f * scale) / 2f
        val top = (size.height - 300f * scale) / 2f

        translate(left, top) {
            scale(scale, pivot = Offset.Zero) {
                drawCircle(color = Color(0xFFFFE6B8), radius = 145f, center = Offset(150f, 150f))
                drawCircle(
                    color = gold.copy(alpha = 0.75f),
                    radius = 132f,
                    center = Offset(150f, 150f),
                    style = Stroke(width = 2.5f),
                )
                for (index in 0 until 12) {
                    val angle = index * (kotlin.math.PI / 6.0)
                    val point = Offset(
                        x = 150f + kotlin.math.cos(angle).toFloat() * 138f,
                        y = 150f + kotlin.math.sin(angle).toFloat() * 138f,
                    )
                    drawCircle(color = gold, radius = 3.5f, center = point)
                }

                val leftEar = Path().apply {
                    moveTo(112f, 112f)
                    cubicTo(85f, 80f, 54f, 73f, 42f, 96f)
                    cubicTo(40f, 126f, 63f, 153f, 105f, 166f)
                    close()
                }
                val rightEar = Path().apply {
                    moveTo(188f, 112f)
                    cubicTo(215f, 80f, 246f, 73f, 258f, 96f)
                    cubicTo(260f, 126f, 237f, 153f, 195f, 166f)
                    close()
                }
                drawPath(leftEar, color = accent)
                drawPath(rightEar, color = accent)
                drawPath(leftEar, color = dark.copy(alpha = 0.65f), style = Stroke(width = 3f))
                drawPath(rightEar, color = dark.copy(alpha = 0.65f), style = Stroke(width = 3f))

                val crown = Path().apply {
                    moveTo(103f, 78f)
                    cubicTo(105f, 35f, 132f, 25f, 150f, 25f)
                    cubicTo(168f, 25f, 195f, 35f, 197f, 78f)
                    close()
                }
                drawPath(crown, color = gold)
                drawPath(crown, color = dark, style = Stroke(width = 4f, join = StrokeJoin.Round))
                drawCircle(color = vermilion, radius = 8f, center = Offset(150f, 43f))
                drawLine(dark, Offset(119f, 67f), Offset(181f, 67f), strokeWidth = 3f)

                drawOval(
                    color = face,
                    topLeft = Offset(84f, 61f),
                    size = Size(132f, 164f),
                )
                drawOval(
                    color = dark,
                    topLeft = Offset(84f, 61f),
                    size = Size(132f, 164f),
                    style = Stroke(width = 4f),
                )

                drawLine(dark, Offset(111f, 132f), Offset(134f, 132f), strokeWidth = 5f, cap = StrokeCap.Round)
                drawLine(dark, Offset(166f, 132f), Offset(189f, 132f), strokeWidth = 5f, cap = StrokeCap.Round)

                val leftTusk = Path().apply {
                    moveTo(111f, 164f)
                    cubicTo(105f, 178f, 107f, 191f, 120f, 196f)
                }
                val rightTusk = Path().apply {
                    moveTo(189f, 164f)
                    cubicTo(195f, 178f, 193f, 191f, 180f, 196f)
                }
                drawPath(leftTusk, color = cream, style = Stroke(width = 8f, cap = StrokeCap.Round))
                drawPath(rightTusk, color = cream, style = Stroke(width = 8f, cap = StrokeCap.Round))

                val trunk = Path().apply {
                    moveTo(150f, 119f)
                    cubicTo(151f, 148f, 153f, 160f, 169f, 176f)
                    cubicTo(184f, 193f, 178f, 215f, 158f, 218f)
                    cubicTo(143f, 220f, 132f, 211f, 136f, 199f)
                }
                drawPath(
                    trunk,
                    color = accent,
                    style = Stroke(width = 20f, cap = StrokeCap.Round, join = StrokeJoin.Round),
                )
                drawPath(
                    trunk,
                    color = dark,
                    style = Stroke(width = 3f, cap = StrokeCap.Round, join = StrokeJoin.Round),
                )

                drawLine(vermilion, Offset(150f, 88f), Offset(150f, 105f), strokeWidth = 6f, cap = StrokeCap.Round)
                drawLine(gold, Offset(116f, 231f), Offset(184f, 231f), strokeWidth = 4f, cap = StrokeCap.Round)
                drawCircle(color = vermilion, radius = 5f, center = Offset(150f, 231f))
            }
        }
    }
}
