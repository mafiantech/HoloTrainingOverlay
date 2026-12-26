package com.example.holotrainingoverlay

import android.content.Context
import android.graphics.Canvas
import android.graphics.Paint
import android.graphics.Color
import android.view.View

class ReticleView(context: Context) : View(context) {
    private val paint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.CYAN
        style = Paint.Style.STROKE
        strokeWidth = 3f
        setShadowLayer(10f, 0f, 0f, Color.CYAN)
    }
    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)
        val x = width / 2f
        val y = height / 2f
        canvas.drawCircle(x, y, 24f, paint)
        canvas.drawLine(x - 42, y, x - 12, y, paint)
        canvas.drawLine(x + 12, y, x + 42, y, paint)
        canvas.drawLine(x, y - 42, x, y - 12, paint)
        canvas.drawLine(x, y + 12, x, y + 42, paint)
        canvas.drawCircle(x, y, 3f, paint)
    }
}