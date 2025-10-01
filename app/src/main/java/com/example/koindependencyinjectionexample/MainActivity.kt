package com.example.koindependencyinjectionexample

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import org.koin.android.ext.android.inject

class MainActivity : AppCompatActivity() {

    private val userService: UserService by inject()

    private lateinit var textViewResult: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        textViewResult = findViewById(R.id.textViewResult)

        findViewById<Button>(R.id.buttonTest).setOnClickListener {
            testKoinInjection()
        }
    }

    private fun testKoinInjection() {
        userService.addUser("Пользователь ${System.currentTimeMillis() % 1000}")
        val count = userService.getUserCount()

        textViewResult.text = "Пользователей добавлено: $count\nKoin работает корректно!"
    }
}