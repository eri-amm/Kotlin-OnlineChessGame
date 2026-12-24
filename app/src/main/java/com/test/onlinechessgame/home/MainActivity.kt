package com.test.onlinechessgame.home

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.ComponentActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.test.onlinechessgame.R
import com.test.onlinechessgame.board.BoardActivity

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.home_screen)

        findViewById<Button>(R.id.matchmakingButton).setOnClickListener {
            // will be added
        }

        findViewById<Button>(R.id.freeplayButton).setOnClickListener {
            startActivity(Intent(this, BoardActivity::class.java))
        }

        findViewById<Button>(R.id.settingsButton).setOnClickListener {
            // will be added
        }

        val matchList = findViewById<RecyclerView>(R.id.matchList)
        matchList.layoutManager = LinearLayoutManager(this)
        // matchList.adapter = MatchAdapter(matches)
        // history will be added

    }
}