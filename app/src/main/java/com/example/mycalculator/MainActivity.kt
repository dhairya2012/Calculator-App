package com.example.mycalculator

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    private lateinit var resultTextView: TextView
    private lateinit var previousCalaculationTextView: TextView

    private var firstnumber = 0.0
    private var operation = ""
    private var isNewOperator = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        resultTextView = findViewById(R.id.resultTextView)
        previousCalaculationTextView = findViewById(R.id.previousCalaculationTextView)

        val button0: Button = findViewById<Button>(R.id.btn0)
        val button1: Button = findViewById(R.id.btn1)
        val button2: Button = findViewById(R.id.btn2)
        val button3: Button = findViewById(R.id.btn3)
        val button4: Button = findViewById(R.id.btn4)
        val button5: Button = findViewById(R.id.btn5)
        val button6: Button = findViewById(R.id.btn6)
        val button7: Button = findViewById(R.id.btn7)
        val button8: Button = findViewById(R.id.btn8)
        val button9: Button = findViewById(R.id.btn9)

        val buttonDecimal: Button = findViewById(R.id.btnDecimal)
        val add: Button = findViewById(R.id.btnAddition)
        val sub: Button = findViewById(R.id.btnSubstract)
        val mul: Button = findViewById(R.id.btnMultiply)
        val div: Button = findViewById(R.id.btnDivide)

        val equal: Button = findViewById(R.id.btnEqual)
        val clear: Button = findViewById(R.id.btnClear)
        val backspace: Button = findViewById(R.id.btnBackspace)
        val percentage: Button = findViewById(R.id.btnPercentage)


        button0.setOnClickListener {appendNumber("0")}
        button1.setOnClickListener {appendNumber("1")}
        button2.setOnClickListener {appendNumber("2")}
        button3.setOnClickListener {appendNumber("3")}
        button4.setOnClickListener {appendNumber("4")}
        button5.setOnClickListener {appendNumber("5")}
        button6.setOnClickListener {appendNumber("6")}
        button7.setOnClickListener {appendNumber("7")}
        button8.setOnClickListener {appendNumber("8")}
        button9.setOnClickListener {appendNumber("9")}
        buttonDecimal.setOnClickListener {appendNumber(".")}


        add.setOnClickListener {appendOperator("+")}
        sub.setOnClickListener {appendOperator("-")}
        mul.setOnClickListener {appendOperator("*")}
        div.setOnClickListener {appendOperator("/")}
        percentage.setOnClickListener {appendOperator("%")}

        equal.setOnClickListener {calculateResult()}
        clear.setOnClickListener {clearResult()}
        backspace.setOnClickListener {backspaceResult()}



        }

    // clear the area
    private fun clearResult() {
        resultTextView.text = "0"
        previousCalaculationTextView.text = ""
        firstnumber = 0.0
        operation = ""
        isNewOperator = true
    }

    // delete the last element
    private fun backspaceResult() {
        if(resultTextView.text.isNotEmpty() && resultTextView.text !="0.0" && resultTextView.text != "Error") {
            resultTextView.text = "0"
        }
        else{
            resultTextView.text = resultTextView.text.dropLast(1)

        }
    }

    //append the number to the resultTextView
    private fun appendNumber(number: String) {
        if (isNewOperator) {
            resultTextView.text = number
            isNewOperator = false
        }
        else{
            resultTextView.text ="${resultTextView.text}$number"
        }
    }

    //append the operator to the resultTextView
    private fun appendOperator(operator: String) {
        firstnumber = resultTextView.text.toString().toDouble()
        operation = operator
        isNewOperator = true
        resultTextView.text = "0"
        previousCalaculationTextView.text = "$firstnumber $operation"
    }

    // operation on numbers
    private fun calculateResult() {
try {
            val secondNumber = resultTextView.text.toString().toDouble()
            val result: Double = when (operation) {
                "+" -> firstnumber + secondNumber
                "-" -> firstnumber - secondNumber
                "*" -> firstnumber * secondNumber
                "/" -> firstnumber / secondNumber
                "%" -> firstnumber % secondNumber
                else -> secondNumber
            }
    if(firstnumber != 0.0 && secondNumber != 0.0) {
        previousCalaculationTextView.text = "$firstnumber $operation $secondNumber ="
        resultTextView.text = result.toString()
        isNewOperator = true
    }

    }

catch (e: Exception) {
            resultTextView.text = "Error"
    }}}
