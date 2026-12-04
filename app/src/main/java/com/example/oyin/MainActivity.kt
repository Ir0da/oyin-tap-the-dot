package com.example.oyin

import android.os.Bundle
import android.os.CountDownTimer
import android.view.View
import android.widget.Button
import android.widget.FrameLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import kotlin.random.Random

class MainActivity : AppCompatActivity() {

    private var score = 0
    private var bestScore = 0
    private var timer: CountDownTimer? = null
    private var gameStarted = false

    private lateinit var tvScore: TextView
    private lateinit var tvTime: TextView
    private lateinit var area: FrameLayout
    private lateinit var target: Button
    private lateinit var btnStart: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        tvScore = findViewById(R.id.tvScore)
        tvTime = findViewById(R.id.tvTime)
        area = findViewById(R.id.area)
        target = findViewById(R.id.target)
        btnStart = findViewById(R.id.btnStart)

        target.setOnClickListener {
            if (gameStarted) {
                score++
                tvScore.text = getString(R.string.score_value, score)
                moveTarget()
            }
        }

        btnStart.setOnClickListener {
            startGame()
        }
    }

    private fun startGame() {
        timer?.cancel()

        score = 0
        gameStarted = true

        tvScore.text = getString(R.string.score_value, score)
        tvTime.text = getString(R.string.time_value, 30)

        btnStart.isEnabled = false
        target.visibility = View.VISIBLE

        // Maydon o'lchamlari aniqlangandan keyin nishonni joylashtiramiz
        area.post {
            moveTarget()
        }

        timer = object : CountDownTimer(30000, 1000) {

            override fun onTick(millisUntilFinished: Long) {
                val seconds = (millisUntilFinished / 1000).toInt()
                tvTime.text = getString(R.string.time_value, seconds)
            }

            override fun onFinish() {
                endGame()
            }

        }.start()
    }

    private fun moveTarget() {

        val maxX = (area.width - target.width).coerceAtLeast(0)
        val maxY = (area.height - target.height).coerceAtLeast(0)

        val randomX = if (maxX > 0) {
            Random.nextInt(maxX + 1)
        } else {
            0
        }

        val randomY = if (maxY > 0) {
            Random.nextInt(maxY + 1)
        } else {
            0
        }

        target.x = randomX.toFloat()
        target.y = randomY.toFloat()
    }

    private fun endGame() {

        gameStarted = false

        tvTime.text = getString(R.string.time_value, 0)

        target.visibility = View.GONE

        if (score > bestScore) {
            bestScore = score
        }

        tvScore.text = getString(
            R.string.result,
            score,
            bestScore
        )

        btnStart.text = getString(R.string.restart)
        btnStart.isEnabled = true
    }

    override fun onDestroy() {
        timer?.cancel()
        super.onDestroy()
    }
}