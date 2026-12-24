package com.qorsan.assistant

import android.accessibilityservice.AccessibilityService
import android.view.accessibility.AccessibilityEvent
import android.accessibilityservice.GestureDescription
import android.graphics.Path
import android.util.Log

/**
 * Prototype service:
 * - Takes screenshots on Android 11+.
 * - Arabic OCR integration intentionally gated until ara.traineddata is installed.
 * - Does not tap unless a high-confidence exact/numeric match is implemented and enabled.
 */
class GameAccessibilityService : AccessibilityService() {
    override fun onAccessibilityEvent(event: AccessibilityEvent?) {}
    override fun onInterrupt() {}

    override fun onServiceConnected() {
        super.onServiceConnected()
        Log.i("Qorsan", "Accessibility service connected. Screenshot/OCR automation is prototype-only.")
    }

    fun tapNormalized(x: Float, y: Float, durationMs: Long = 70) {
        val dm = resources.displayMetrics
        val path = Path().apply { moveTo(dm.widthPixels * x, dm.heightPixels * y) }
        val stroke = GestureDescription.StrokeDescription(path, 0, durationMs)
        dispatchGesture(GestureDescription.Builder().addStroke(stroke).build(), null, null)
    }
}
