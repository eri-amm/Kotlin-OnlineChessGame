package com.test.onlinechessgame.board

import android.os.Bundle
import android.widget.ImageButton
import androidx.activity.ComponentActivity
import com.test.onlinechessgame.R
import android.graphics.Color
import androidx.activity.SystemBarStyle
import androidx.activity.enableEdgeToEdge

class BoardActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(Color.TRANSPARENT),
            navigationBarStyle = SystemBarStyle.dark(Color.BLACK)
        )
        setContentView(R.layout.board_screen)
        findViewById<ImageButton>(R.id.backButton).setOnClickListener {
            finish()
        }
    }
}