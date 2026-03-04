package com.mvvm.calculatorroomdhilt.presentation

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.Button
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.mvvm.calculatorroomdhilt.databinding.ActivityMainBinding
import com.mvvm.calculatorroomdhilt.presentation.viewmodel.MainViewModel
import dagger.hilt.android.AndroidEntryPoint
import java.text.DecimalFormat
import javax.inject.Inject

@AndroidEntryPoint
class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var decimalFormat: DecimalFormat

    private var firstNumber: Double = Double.NaN
    private var secondNumber: Double = Double.NaN
    private var currentOperation: String = ""

    private val add = "+"
    private val subtract = "-"
    private val multiply = "*"
    private val divide = "/"
    private val modulus = "%"

    private val viewModel: MainViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        decimalFormat = DecimalFormat("#.######")

        setListeners()
        observeHistory()
    }

    private fun setListeners() {
        binding.apply {
            val numberButtons = listOf(
                btn0,btn1, btn2,btn3, btn4,
                btn5, btn6, btn7, btn8, btn9,
                btnDot
            )
            numberButtons.forEach { it.setOnClickListener { selectNumber(it) } }

            val operationButtons = listOf(
                btnAdd to add, btnSubtract to subtract,
                btnMultiply to multiply, btnDivide to divide,
                btnModulus to modulus
            )
            operationButtons.forEach { (button, op) -> button.setOnClickListener { changeOperator(op) } }

            btnEquals.setOnClickListener { equals() }
            btnC.setOnClickListener { deleteLast() }
            btnCa.setOnClickListener { clearAll() }
            btnShowHistory.setOnClickListener { showHistory() }

        }

    }

    private fun selectNumber(view: View) {
        val btn = view as Button
        binding.tvTemp.append(btn.text.toString())
    }

    private fun changeOperator(op: String) {
        // Si tanto tvTemp como tvResult están vacíos, no hacemos nada
        if (binding.tvTemp.text.isEmpty() && binding.tvResult.text.isEmpty()) return

        try {
            // Si tvTemp está vacío pero tvResult tiene un resultado, usamos ese resultado como primer número
            if (binding.tvTemp.text.isEmpty() && binding.tvResult.text.isNotEmpty()) {
                firstNumber = binding.tvResult.text.toString().toDouble()
            } else if (firstNumber.isNaN()) {
                // Si no hay un primer número definido aún, lo tomamos desde tvTemp
                firstNumber = binding.tvTemp.text.toString().toDouble()
            } else {
                // Si ya hay un primer número, tomamos el segundo y calculamos
                secondNumber = binding.tvTemp.text.toString().toDouble()
                calculate()
                // Después de calcular, el resultado se convierte en el nuevo primer número
                firstNumber = binding.tvResult.text.toString().toDouble()
            }
        } catch (e: Exception) {
            e.printStackTrace()
            return
        }

        // Guardamos la nueva operación y actualizamos las vistas
        currentOperation = op
        binding.tvResult.text = decimalFormat.format(firstNumber) + currentOperation
        binding.tvTemp.text = ""
    }

    private fun calculate() {
        try {
            secondNumber = binding.tvTemp.text.toString().toDouble()

            firstNumber = when (currentOperation) {
                add -> firstNumber + secondNumber
                subtract -> firstNumber - secondNumber
                multiply -> firstNumber * secondNumber
                divide -> if (secondNumber != 0.0) firstNumber / secondNumber else Double.NaN
                modulus -> firstNumber % secondNumber
                else -> firstNumber
            }

            // Mostrar el resultado en tvResult
            binding.tvResult.text = decimalFormat.format(firstNumber)

            // Limpiar temporalmente tvTemp para ingresar otro número si se desea
            binding.tvTemp.text = ""

            // Limpiar la operación actual para evitar repeticiones
            currentOperation = ""
        } catch (e: Exception) {
            e.printStackTrace()
            binding.tvResult.text = "Error"
        }
    }
    private fun equals() {
        if (binding.tvTemp.text.isEmpty() || currentOperation.isEmpty()) return

        val input = binding.tvTemp.text.toString()
        val rawOperation = "${decimalFormat.format(firstNumber)} $currentOperation $input"

        calculate()

        val result = decimalFormat.format(firstNumber)
        binding.tvResult.text = result

        val fullOperation = "$rawOperation = $result"
        viewModel.saveOperation(result, fullOperation)

        currentOperation = ""
    }



    private fun deleteLast() {
        val tempText = binding.tvTemp.text.toString()
        val resultText = binding.tvResult.text.toString()

        if (tempText.isNotEmpty()) {
            binding.tvTemp.text = tempText.dropLast(1)
        } else if (resultText.isNotEmpty()) {
            binding.tvResult.text = resultText.dropLast(1)
        }
    }

    private fun clearAll() {
        firstNumber = Double.NaN
        secondNumber = Double.NaN
        currentOperation = ""
        binding.tvTemp.text = ""
        binding.tvResult.text = ""
    }

    private fun observeHistory() {
        lifecycleScope.launchWhenStarted {
            viewModel.history.collect { list ->
                Log.d("History",list.joinToString("\n")
                { it.fullOperation + " = " + it.result })
            }
        }
    }

    private fun showHistory() {
        val intent = Intent(this, HistoryActivity::class.java)
        startActivity(intent)
    }

}