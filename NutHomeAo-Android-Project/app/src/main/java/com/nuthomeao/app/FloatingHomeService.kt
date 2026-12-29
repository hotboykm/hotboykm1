package com.nuthomeao.app

import android.accessibilityservice.AccessibilityService
import android.graphics.Color
import android.graphics.PixelFormat
import android.graphics.drawable.GradientDrawable
import android.view.Gravity
import android.view.MotionEvent
import android.view.View
import android.view.ViewConfiguration
import android.view.WindowManager
import android.view.accessibility.AccessibilityEvent
import android.widget.FrameLayout
import kotlin.math.abs

class FloatingHomeService : AccessibilityService() {

    private var windowManager: WindowManager? = null
    private var floatingButton: FrameLayout? = null

    override fun onServiceConnected() {
        super.onServiceConnected()
        if (floatingButton != null) return

        windowManager = getSystemService(WINDOW_SERVICE) as WindowManager
        val density = resources.displayMetrics.density
        val outerSizePx = (54 * density).toInt()
        val innerSizePx = (26 * density).toInt()
        val touchSlop = ViewConfiguration.get(this).scaledTouchSlop

        val outerBg = GradientDrawable().apply {
            shape = GradientDrawable.OVAL
            setColor(Color.parseColor("#78000000"))
            setStroke((1.5f * density).toInt(), Color.parseColor("#66FFFFFF"))
        }

        val innerBg = GradientDrawable().apply {
            shape = GradientDrawable.OVAL
            setColor(Color.parseColor("#DDFFFFFF"))
        }

        val innerDot = View(this).apply {
            background = innerBg
        }

        val container = FrameLayout(this).apply {
            background = outerBg
            alpha = 0.75f
            val innerParams = FrameLayout.LayoutParams(innerSizePx, innerSizePx).apply {
                gravity = Gravity.CENTER
            }
            addView(innerDot, innerParams)
        }

        val params = WindowManager.LayoutParams(
            outerSizePx,
            outerSizePx,
            WindowManager.LayoutParams.TYPE_ACCESSIBILITY_OVERLAY,
            WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE or
                    WindowManager.LayoutParams.FLAG_LAYOUT_IN_SCREEN,
            PixelFormat.TRANSLUCENT
        ).apply {
            gravity = Gravity.TOP or Gravity.START
            x = (16 * density).toInt()
            y = (resources.displayMetrics.heightPixels * 0.45f).toInt()
        }

        var initialX = 0
        var initialY = 0
        var initialTouchX = 0f
        var initialTouchY = 0f
        var isDragging = false

        container.setOnTouchListener { v, event ->
            when (event.action) {
                MotionEvent.ACTION_DOWN -> {
                    initialX = params.x
                    initialY = params.y
                    initialTouchX = event.rawX
                    initialTouchY = event.rawY
                    isDragging = false
                    v.alpha = 1.0f
                    true
                }
                MotionEvent.ACTION_MOVE -> {
                    val dx = (event.rawX - initialTouchX).toInt()
                    val dy = (event.rawY - initialTouchY).toInt()
                    if (abs(dx) > touchSlop || abs(dy) > touchSlop) {
                        isDragging = true
                    }
                    params.x = initialX + dx
                    params.y = initialY + dy
                    windowManager?.updateViewLayout(container, params)
                    true
                }
                MotionEvent.ACTION_UP, MotionEvent.ACTION_CANCEL -> {
                    v.alpha = 0.75f
                    if (!isDragging && event.action == MotionEvent.ACTION_UP) {
                        performGlobalAction(GLOBAL_ACTION_HOME)
                    }
                    true
                }
                else -> false
            }
        }

        try {
            windowManager?.addView(container, params)
            floatingButton = container
        } catch (_: Exception) {
        }
    }

    override fun onAccessibilityEvent(event: AccessibilityEvent?) {
        // Khong doc du lieu man hinh
    }

    override fun onInterrupt() {}

    override fun onDestroy() {
        super.onDestroy()
        floatingButton?.let {
            try {
                windowManager?.removeView(it)
            } catch (_: Exception) {
            }
        }
        floatingButton = null
    }
}
