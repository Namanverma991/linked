package com.example.linked

import android.content.Intent
import android.net.Uri

enum class LinkTask(val id: String, val label: String, val description: String) {
    Demo("demo", "Demo action", "A harmless preview action. It does not run a system command.");

    companion object {
        fun fromIntent(intent: Intent?): LinkTask? {
            val uri: Uri? = intent?.data
            val id = uri?.getQueryParameter("task") ?: return Demo
            return entries.firstOrNull { it.id == id }
        }
    }
}
