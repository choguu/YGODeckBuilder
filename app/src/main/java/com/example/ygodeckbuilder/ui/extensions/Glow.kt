import android.graphics.BlurMaskFilter
import androidx.compose.animation.core.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.graphics.*
import androidx.compose.ui.graphics.drawscope.drawIntoCanvas
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.lerp

enum class GlowPlacement { Behind, Over, Both }

/** Base glow that does NOT affect layout size */
fun Modifier.glow(
    color: Color = Color(0xFFFFD700),
    radius: Dp = 24.dp,
    alpha: Float = 0.9f,
    shape: Shape = RoundedCornerShape(16.dp),
    placement: GlowPlacement = GlowPlacement.Both
): Modifier = this.drawWithContent {
    val outline = shape.createOutline(size, layoutDirection, this)

    fun drawGlow() {
        val frameworkPaint = Paint().asFrameworkPaint().apply {
            isAntiAlias = true
            this.color = color.copy(alpha = alpha).toArgb()
            maskFilter = BlurMaskFilter(radius.toPx(), BlurMaskFilter.Blur.NORMAL)
        }
        drawIntoCanvas { canvas ->
            when (outline) {
                is Outline.Rectangle -> {
                    canvas.nativeCanvas.drawRect(0f, 0f, size.width, size.height, frameworkPaint)
                }
                is Outline.Rounded -> {
                    val r = outline.roundRect
                    canvas.nativeCanvas.drawRoundRect(
                        r.left, r.top, r.right, r.bottom,
                        r.topLeftCornerRadius.x, r.topLeftCornerRadius.y,
                        frameworkPaint
                    )
                }
                is Outline.Generic -> {
                    canvas.nativeCanvas.drawPath(outline.path.asAndroidPath(), frameworkPaint)
                }
            }
        }
    }

    if (placement != GlowPlacement.Over) drawGlow() // behind
    drawContent()
    if (placement != GlowPlacement.Behind) drawGlow() // over (covers content)
}

/** Pulsing version that does NOT affect layout size */
@Composable
fun Modifier.pulsingGlow(
    color: Color = Color(0xFFFFD700),
    minAlpha: Float = 0.3f,
    maxAlpha: Float = 0.6f,
    minRadius: Dp = 5.dp,
    maxRadius: Dp = 10.dp,
    durationMillis: Int = 1000,
    shape: Shape = RoundedCornerShape(16.dp),
    placement: GlowPlacement = GlowPlacement.Both,
    easing: Easing = FastOutLinearInEasing
): Modifier = composed {
    val transition = rememberInfiniteTransition(label = "glowPulse")
    val t by transition.animateFloat(
        0f, 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis, 0, easing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "glowPulseT"
    )
    val alpha = minAlpha + (maxAlpha - minAlpha) * t
    val radius = lerp(minRadius, maxRadius, t)

    this.glow(
        color = color,
        radius = radius,
        alpha = alpha,
        shape = shape,
        placement = placement
    )
}
