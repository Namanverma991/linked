package com.example.linked

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.activity.ComponentActivity

class MainActivity : ComponentActivity() {
    private var task: LinkTask? = LinkTask.Demo

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        task = LinkTask.fromIntent(intent)
        render()
    }

    private fun render() {
        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(48, 64, 48, 48)
        }
        val title = TextView(this).apply {
            text = "Linked"
            textSize = 28f
        }
        val requestedTask = task
        val details = TextView(this).apply {
            text = if (requestedTask == null) {
                "This link requested an action that Linked does not recognize. For your safety, nothing was run."
            } else {
                "Link requested: ${requestedTask.label}\n\n${requestedTask.description}\n\nNothing runs automatically. Review the action below and tap Confirm to proceed."
            }
            textSize = 18f
            setPadding(0, 24, 0, 24)
        }
        val confirm = Button(this).apply {
            text = "Confirm action"
            isEnabled = requestedTask != null
            setOnClickListener {
                val result = SafeActionRunner.run(this@MainActivity, requestedTask ?: return@setOnClickListener)
                Toast.makeText(this@MainActivity, result, Toast.LENGTH_LONG).show()
            }
        }
        val cancel = Button(this).apply {
            text = "Cancel"
            setOnClickListener { finish() }
        }
        layout.addView(title)
        layout.addView(details)
        layout.addView(confirm)
        layout.addView(cancel)
        setContentView(layout)
    }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        setIntent(intent)
        task = LinkTask.fromIntent(intent)
        render()
    }
}
