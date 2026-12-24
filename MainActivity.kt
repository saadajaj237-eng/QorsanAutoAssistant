package com.qorsan.assistant

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.provider.Settings
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.view.Gravity

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(32, 48, 32, 32)
            gravity = Gravity.CENTER_HORIZONTAL
        }
        layout.addView(TextView(this).apply {
            text = "مساعد قرصان المعرفة\\n\\nنسخة تجريبية: قاعدة الأسئلة مدمجة. يلزم تثبيت بيانات التعرف الضوئي العربية قبل التشغيل."
            textSize = 20f
        })
        layout.addView(Button(this).apply {
            text = "فتح إعدادات إمكانية الوصول"
            setOnClickListener { startActivity(Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS)) }
        })
        layout.addView(Button(this).apply {
            text = "السماح بالظهور فوق التطبيقات"
            setOnClickListener {
                startActivity(Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION))
            }
        })
        layout.addView(TextView(this).apply {
            text = "\\nمهم: لا تشغّل الإدخال التلقائي قبل اختبار قراءة السؤال ومطابقة الإجابة. هذه نسخة مصدر أولية وليست تطبيقاً مثبتاً."
            textSize = 14f
        })
        setContentView(layout)
    }
}
