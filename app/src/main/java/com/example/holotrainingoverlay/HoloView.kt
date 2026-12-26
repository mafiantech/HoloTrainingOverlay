package com.example.holotrainingoverlay

import android.content.Context
import android.graphics.Canvas
import android.graphics.Paint
import android.graphics.Color
import android.view.View

class HoloView(context: Context) : View(context) {
    private val p = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.CYAN
        style = Paint.Style.STROKE
        strokeWidth = 3f
        setShadowLayer(12f, 0f, 0f, Color.CYAN)
    }
    override fun onDraw(c: Canvas) {
        super.onDraw(c)
        val cx = width / 2f
        val top = height * .12f
        val head = width * .16f
        c.drawCircle(cx, top + head, head, p)
        c.drawRoundRect(cx - width*.23f, top + head*2.2f, cx + width*.23f, height*.84f, 24f, 24f, p)
        c.drawLine(cx, top + head*2.2f, cx, height*.84f, p)
        c.drawLine(cx-width*.23f, height*.42f, cx+width*.23f, height*.42f, p)
        p.strokeWidth = 2f
        c.drawCircle(cx, top + head, head*.28f, p)
        c.drawLine(cx-width*.10f, height*.42f, cx+width*.10f, height*.42f, p)
    }
}