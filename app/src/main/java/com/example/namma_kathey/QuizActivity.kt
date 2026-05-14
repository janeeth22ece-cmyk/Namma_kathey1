package com.example.namma_kathey

import android.content.Context
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class QuizActivity : AppCompatActivity() {

    private lateinit var quizList: List<QuizQuestion>
    private var currentQuestionIndex = 0
    private var score = 0
    private var heroId = -1

    private lateinit var tvQuestion: TextView
    private lateinit var rgOptions: RadioGroup
    private lateinit var rbOption1: RadioButton
    private lateinit var rbOption2: RadioButton
    private lateinit var rbOption3: RadioButton
    private lateinit var btnSubmit: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_quiz)

        heroId = intent.getIntExtra("HERO_ID", -1)
        val quizData = intent.getSerializableExtra("QUIZ_DATA") as? List<QuizQuestion>
        
        if (quizData == null || quizData.isEmpty()) {
            Toast.makeText(this, "No quiz data found", Toast.LENGTH_SHORT).show()
            finish()
            return
        }
        
        quizList = quizData

        tvQuestion = findViewById(R.id.tvQuestion)
        rgOptions = findViewById(R.id.rgOptions)
        rbOption1 = findViewById(R.id.rbOption1)
        rbOption2 = findViewById(R.id.rbOption2)
        rbOption3 = findViewById(R.id.rbOption3)
        btnSubmit = findViewById(R.id.btnSubmit)

        displayQuestion()

        btnSubmit.setOnClickListener {
            val selectedId = rgOptions.checkedRadioButtonId
            if (selectedId == -1) {
                Toast.makeText(this, "Please select an answer", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val selectedRadioButton = findViewById<RadioButton>(selectedId)
            val answer = selectedRadioButton.text.toString()

            if (answer == quizList[currentQuestionIndex].answer) {
                score++
            }

            currentQuestionIndex++
            if (currentQuestionIndex < quizList.size) {
                displayQuestion()
            } else {
                showResult()
            }
        }
    }

    private fun displayQuestion() {
        val q = quizList[currentQuestionIndex]
        tvQuestion.text = q.question
        rbOption1.text = q.options[0]
        rbOption2.text = q.options[1]
        rbOption3.text = q.options[2]
        rgOptions.clearCheck()
        
        if (currentQuestionIndex == quizList.size - 1) {
            btnSubmit.text = "Finish"
        }
    }

    private fun showResult() {
        val isPerfect = score == quizList.size
        if (isPerfect && heroId != -1) {
            val sharedPref = getSharedPreferences("HERO_BADGES", Context.MODE_PRIVATE)
            sharedPref.edit().putBoolean("badge_$heroId", true).apply()
            Toast.makeText(this, "Congratulations! You earned a Heritage Badge!", Toast.LENGTH_LONG).show()
        } else {
            Toast.makeText(this, "You scored $score/${quizList.size}", Toast.LENGTH_LONG).show()
        }
        finish()
    }
}
