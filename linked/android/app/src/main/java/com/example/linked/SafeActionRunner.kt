package com.example.linked

import android.content.Context

/**
 * Safe, explicit action allowlist.
 * Add transparent Android API-based actions here, with any required runtime permission.
 * Do not execute arbitrary shell strings received from a URL.
 */
object SafeActionRunner {
    fun run(context: Context, task: LinkTask): String {
        return when (task) {
            LinkTask.Demo -> "Demo confirmed. No system command was executed."
        }
    }
}
