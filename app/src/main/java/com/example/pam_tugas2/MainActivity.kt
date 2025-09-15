package com.example.pam_tugas2

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Toast
import com.example.pam_tugas2.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    private var currentNumber = ""
    private var firstNumber = 0.0
    private var operator = ""
    private var isNewOperation = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)


        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)


        updateDisplay("0")


        setupNumberButtons()
        setupOperatorButtons()
        setupSpecialButtons()
    }

    private fun setupNumberButtons() {
        binding.btn0.setOnClickListener { onNumberClick("0") }
        binding.btn1.setOnClickListener { onNumberClick("1") }
        binding.btn2.setOnClickListener { onNumberClick("2") }
        binding.btn3.setOnClickListener { onNumberClick("3") }
        binding.btn4.setOnClickListener { onNumberClick("4") }
        binding.btn5.setOnClickListener { onNumberClick("5") }
        binding.btn6.setOnClickListener { onNumberClick("6") }
        binding.btn7.setOnClickListener { onNumberClick("7") }
        binding.btn8.setOnClickListener { onNumberClick("8") }
        binding.btn9.setOnClickListener { onNumberClick("9") }
    }

    private fun setupOperatorButtons() {
        binding.btnAdd.setOnClickListener { onOperatorClick("+") }
        binding.btnSubtract.setOnClickListener { onOperatorClick("-") }
        binding.btnMultiply.setOnClickListener { onOperatorClick("×") }
        binding.btnDivide.setOnClickListener { onOperatorClick("÷") }
    }

    private fun setupSpecialButtons() {
        binding.btnEquals.setOnClickListener { onEqualsClick() }
        binding.btnClear.setOnClickListener { onClearClick() }
        binding.btnDot.setOnClickListener { onDotClick() }
    }

    private fun onNumberClick(number: String) {
        if (isNewOperation) {
            currentNumber = number
            isNewOperation = false
        } else {
            currentNumber += number
        }
        updateDisplay(currentNumber)
    }

    private fun onOperatorClick(op: String) {
        if (currentNumber.isNotEmpty()) {
            if (operator.isNotEmpty() && !isNewOperation) {

                calculateResult()
            } else {
                firstNumber = currentNumber.toDouble()
            }

            operator = op
            isNewOperation = true


            val displayNumber = if (firstNumber == firstNumber.toInt().toDouble()) {
                firstNumber.toInt().toString()
            } else {
                firstNumber.toString()
            }

            updateDisplay("$displayNumber $operator")
        }
    }

    private fun onEqualsClick() {
        if (currentNumber.isNotEmpty() && operator.isNotEmpty()) {
            calculateResult()
        }
    }

    private fun onClearClick() {
        currentNumber = ""
        firstNumber = 0.0
        operator = ""
        isNewOperation = true
        updateDisplay("0")
    }

    private fun onDotClick() {
        if (isNewOperation) {

            currentNumber = "0."
            isNewOperation = false
        } else {

            if (currentNumber.isEmpty()) {
                currentNumber = "0."
            } else if (!currentNumber.contains(".")) {
                currentNumber += "."
            }

        }
        updateDisplay(currentNumber)
    }

    private fun calculateResult() {
        if (currentNumber.isEmpty() || operator.isEmpty()) return

        val secondNumber = currentNumber.toDouble()
        val result = when (operator) {
            "+" -> firstNumber + secondNumber
            "-" -> firstNumber - secondNumber
            "×" -> firstNumber * secondNumber
            "÷" -> {
                if (secondNumber == 0.0) {
                    Toast.makeText(this, "Tidak bisa dibagi dengan nol!", Toast.LENGTH_SHORT).show()
                    return
                } else {
                    firstNumber / secondNumber
                }
            }
            else -> 0.0
        }


        val displayResult = if (result == result.toInt().toDouble()) {
            result.toInt().toString()
        } else {
            result.toString()
        }

        updateDisplay(displayResult)

        firstNumber = result
        currentNumber = displayResult
        operator = ""
        isNewOperation = true
    }

    private fun updateDisplay(text: String) {
        binding.tvDisplay.text = text
    }
}