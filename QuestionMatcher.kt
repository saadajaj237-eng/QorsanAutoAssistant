package com.qorsan.assistant

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import java.io.File
import java.io.FileOutputStream
import kotlin.math.max

data class Match(val question: String, val answer: String, val score: Double)

object QuestionMatcher {
    fun normalize(input: String): String {
        return input.lowercase()
            .replace(Regex("[إأآٱ]"), "ا")
            .replace("ى", "ي")
            .replace(Regex("[ًٌٍَُِّْـ]"), "")
            .replace(Regex("[؟?.,،؛:!()\\[\\]{}\\\"']"), " ")
            .replace(Regex("\\s+"), " ").trim()
    }

    private fun editDistance(a: String, b: String): Int {
        if (a.isEmpty()) return b.length
        if (b.isEmpty()) return a.length
        var prev = IntArray(b.length + 1) { it }
        for (i in a.indices) {
            val cur = IntArray(b.length + 1)
            cur[0] = i + 1
            for (j in b.indices) {
                cur[j + 1] = minOf(
                    cur[j] + 1, prev[j + 1] + 1,
                    prev[j] + if (a[i] == b[j]) 0 else 1
                )
            }
            prev = cur
        }
        return prev[b.length]
    }

    fun find(context: Context, ocrText: String): Match? {
        val dbFile = File(context.filesDir, "qorsan_questions.db")
        if (!dbFile.exists()) {
            context.assets.open("qorsan_questions.db").use { input ->
                FileOutputStream(dbFile).use { output -> input.copyTo(output) }
            }
        }
        val db = SQLiteDatabase.openDatabase(dbFile.path, null, SQLiteDatabase.OPEN_READONLY)
        val query = normalize(ocrText)
        if (query.length < 8) { db.close(); return null }
        val c = db.rawQuery("SELECT question, answer, normalized_question FROM questions", null)
        var best: Match? = null
        while (c.moveToNext()) {
            val q = c.getString(0)
            val a = c.getString(1)
            val nq = c.getString(2)
            val dist = editDistance(query, nq)
            val score = 1.0 - dist.toDouble() / max(query.length, nq.length).coerceAtLeast(1)
            if (best == null || score > best!!.score) best = Match(q, a, score)
        }
        c.close(); db.close()
        return best
    }
}
