package com.example.tugasuts

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.*

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Ambil komponen dari layout
        val inputTemp = findViewById<EditText>(R.id.inputTemperature)
        val btnToCelsius = findViewById<Button>(R.id.btnToCelsius)
        val btnToFahrenheit = findViewById<Button>(R.id.btnToFahrenheit)
        val resultText = findViewById<TextView>(R.id.resultText)

        // Tombol konversi Fahrenheit → Celsius
        btnToCelsius.setOnClickListener {
            val fahrenheit = inputTemp.text.toString().toDoubleOrNull()
            if (fahrenheit != null) {
                val celsius = (fahrenheit - 32) * 5 / 9
                resultText.text = "Hasil: %.2f °C".format(celsius)
            } else {
                resultText.text = "Masukkan suhu yang valid!"
            }
        }

        // Tombol konversi Celsius → Fahrenheit
        btnToFahrenheit.setOnClickListener {
            val celsius = inputTemp.text.toString().toDoubleOrNull()
            if (celsius != null) {
                val fahrenheit = (celsius * 9 / 5) + 32
                resultText.text = "Hasil: %.2f °F".format(fahrenheit)
            } else {
                resultText.text = "Masukkan suhu yang valid!"
            }
        }
    }
}
