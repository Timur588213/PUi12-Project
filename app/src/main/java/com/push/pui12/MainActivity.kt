package com.push.pui12

import android.app.Activity
import android.os.Bundle
import android.view.Gravity
import android.widget.TextView

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val testScreen = TextView(this).apply {
            text = "PUi 12\n\nПроверка запуска успешна.\n\nЕсли ты видишь этот экран, Android Activity работает."
            textSize = 20f
            gravity = Gravity.CENTER
            setPadding(32, 32, 32, 32)
        }

        setContentView(testScreen)
    }
}
