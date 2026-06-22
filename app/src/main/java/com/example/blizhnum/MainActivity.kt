package com.example.blizhnum

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    private lateinit var searchEngine: NumberSearchEngine
    private lateinit var inputField: EditText
    private lateinit var findButton: Button
    private lateinit var resultText: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        searchEngine = NumberSearchEngine()
        inputField = findViewById(R.id.inputField)
        findButton = findViewById(R.id.findButton)
        resultText = findViewById(R.id.resultText)

        findButton.setOnClickListener {
            handleSearch()
        }
    }

    private fun handleSearch() {
        val input = inputField.text.toString()

        if (input.isEmpty()) {
            Toast.makeText(this, "Введите число", Toast.LENGTH_SHORT).show()
            return
        }

        val target = try {
            input.toInt()
        } catch (e: NumberFormatException) {
            Toast.makeText(this, "Введите корректное целое число", Toast.LENGTH_SHORT).show()
            return
        }

        val result = searchEngine.findNearestNumber(target)
        resultText.text = "Ближайшее число: ${result.first}\nРасстояние: ${result.second}"
    }
}