package com.example.appusingfrag.ui



import android.animation.ValueAnimator
import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.util.AttributeSet
import android.view.View
import android.view.animation.LinearInterpolator
import kotlin.math.sin
import kotlin.random.Random

class ConfettiView @JvmOverloads constructor(
    context: Context, attrs: AttributeSet? = null
) : View(context, attrs) {

    private val pieces = mutableListOf<Piece>()
    private val paint = Paint()
    private val colors = listOf(
        Color.parseColor("#FF6B6B"), Color.parseColor("#FFD93D"),
        Color.parseColor("#6BCB77"), Color.parseColor("#4D96FF"),
        Color.parseColor("#FF6FC8"), Color.parseColor("#C77DFF")
    )
    private var animator: ValueAnimator? = null

    data class Piece(
        var x: Float, var y: Float,
        val size: Float, val color: Int,
        val speed: Float, val angle: Float,
        val rotation: Float, var currentRotation: Float = 0f,
        var alpha: Float = 1f
    )

    fun burst() {
        pieces.clear()
        repeat(60) {
            pieces.add(Piece(
                x = width * Random.nextFloat(),
                y = -20f,
                size = Random.nextFloat() * 14f + 6f,
                color = colors.random(),
                speed = Random.nextFloat() * 8f + 4f,
                angle = Random.nextFloat() * 360f,
                rotation = Random.nextFloat() * 8f - 4f
            ))
        }
        animator?.cancel()
        animator = ValueAnimator.ofFloat(0f, 1f).apply {
            duration = 2500
            interpolator = LinearInterpolator()
            addUpdateListener {
                val t = it.animatedFraction
                pieces.forEach { p ->
                    p.y += p.speed
                    p.x += sin(Math.toRadians(p.angle.toDouble())).toFloat() * 2f
                    p.currentRotation += p.rotation
                    p.alpha = if (t > 0.6f) 1f - ((t - 0.6f) / 0.4f) else 1f
                }
                invalidate()
            }
            start()
        }
    }

    override fun onDraw(canvas: Canvas) {
        pieces.forEach { p ->
            paint.color = p.color
            paint.alpha = (p.alpha * 255).toInt()
            canvas.save()
            canvas.rotate(p.currentRotation, p.x, p.y)
            canvas.drawRect(p.x, p.y, p.x + p.size, p.y + p.size * 0.5f, paint)
            canvas.restore()
        }
    }
}