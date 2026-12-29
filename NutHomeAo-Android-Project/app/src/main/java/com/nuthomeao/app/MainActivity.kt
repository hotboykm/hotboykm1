package com.nuthomeao.app

import android.app.Activity
import android.content.Intent
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.os.Bundle
import android.provider.Settings
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {

    private lateinit var statusView: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val density = resources.displayMetrics.density
        val pad = (24 * density).toInt()

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setBackgroundColor(Color.parseColor("#F5F7FA"))
            setPadding(pad, pad, pad, pad)
        }

        val titleView = TextView(this).apply {
            text = "Nút Home Ảo"
            textSize = 26f
            setTypeface(null, Typeface.BOLD)
            setTextColor(Color.parseColor("#1A1C1E"))
            gravity = Gravity.CENTER
        }

        statusView = TextView(this).apply {
            textSize = 15f
            setTypeface(null, Typeface.BOLD)
            gravity = Gravity.CENTER
            setPadding(0, (16 * density).toInt(), 0, (16 * density).toInt())
        }

        val guideView = TextView(this).apply {
            text = "Hướng dẫn kích hoạt (chỉ cần làm 1 lần):\n\n" +
                    "1. Nhấn nút bên dưới để mở Cài đặt Hỗ trợ tiếp cận.\n" +
                    "2. Tìm mục 'Ứng dụng đã cài đặt' -> chọn 'Nút Home Ảo' và gạt BẬT.\n" +
                    "3. Chạm nút tròn nổi trên màn hình để về ngay Màn hình chính, hoặc nhấn giữ để kéo sang vị trí khác.\n\n" +
                    "(Lưu ý Android 13+: Nếu máy báo 'Cài đặt bị hạn chế', hãy vào Cài đặt -> Ứng dụng -> Nút Home Ảo -> dấu 3 chấm góc trên -> Cho phép cài đặt bị hạn chế)."
            textSize = 15f
            setTextColor(Color.parseColor("#44474E"))
            setLineSpacing(0f, 1.25f)
            setPadding(0, 0, 0, (28 * density).toInt())
        }

        val buttonBg = GradientDrawable().apply {
            shape = GradientDrawable.RECTANGLE
            cornerRadius = 14f * density
            setColor(Color.parseColor("#1B6EF3"))
        }

        val actionButton = Button(this).apply {
            text = "Mở Cài Đặt Hỗ Trợ Tiếp Cận"
            textSize = 16f
            isAllCaps = false
            setTextColor(Color.WHITE)
            background = buttonBg
            setPadding(
                (24 * density).toInt(),
                (14 * density).toInt(),
                (24 * density).toInt(),
                (14 * density).toInt()
            )
            setOnClickListener {
                startActivity(Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS))
            }
        }

        root.addView(titleView)
        root.addView(statusView)
        root.addView(guideView)
        root.addView(actionButton)
        setContentView(root)
    }

    override fun onResume() {
        super.onResume()
        updateStatus()
    }

    private fun updateStatus() {
        if (isAccessibilityServiceEnabled()) {
            statusView.text = "● Trạng thái: ĐANG BẬT"
            statusView.setTextColor(Color.parseColor("#1E8E3E"))
        } else {
            statusView.text = "● Trạng thái: CHƯA BẬT"
            statusView.setTextColor(Color.parseColor("#D93025"))
        }
    }

    private fun isAccessibilityServiceEnabled(): Boolean {
        val expectedComponent = "$packageName/${FloatingHomeService::class.java.canonicalName}"
        val enabledServices = Settings.Secure.getString(
            contentResolver,
            Settings.Secure.ENABLED_ACCESSIBILITY_SERVICES
        ) ?: return false
        return enabledServices.split(':').any { it.equals(expectedComponent, ignoreCase = true) }
    }
}
