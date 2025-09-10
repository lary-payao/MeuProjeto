package com.example.laryssa

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.TextView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
// Calcular a média
        val num1 = 7
        val num2 = 8
        val media = (num1 + num2) / 2.0
// Atualizar o TextView
        val resultadoTextView = findViewById<TextView>(R.id.resultadoTextView)
        resultadoTextView.text = "A média de $num1 e $num2 é $media"
        }
    }