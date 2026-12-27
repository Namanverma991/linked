package com.example.linked

import android.content.Intent
import android.net.Uri

enum class LinkTask(val id: String, val label: String) {
    Demo("demo", "Demo action");

    companion object {
        fun fromIntent(intent: Intent?): LinkTask {
            val uri: Uri? = intent?.data
            val id = uri?.getQueryParameter("task") ?: "demo"
            // Strict allowlist: unknown task identifiers fall back to a harmless demo.
            return entries.firstOrNull { it.id == id } ?: Demo
        }
    }
}
