package com.example.quiz

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat

data class Question(
    val text:String,
    val options:List<String> ,
    val correctAnswerIndex:Int
)
class QuestionsActivity: AppCompatActivity(),View.OnClickListener {
    private lateinit var tvQuestion: TextView
    private lateinit var btnOption1: Button
    private lateinit var btnOption2: Button
    private lateinit var btnOption3: Button
    private lateinit var btnOption4: Button
    private lateinit var btnNext: Button

    private var currentQuestionIndex = 0
    private var score = 0
    private var selectedOptionIndex = 1

    private lateinit var name: String
    private lateinit var category: String
    private lateinit var questionList: List<Question>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_questions)

        tvQuestion = findViewById(R.id.tvquestion)
        btnOption1 = findViewById(R.id.btnOption1)
        btnOption2 = findViewById(R.id.btnOption2)
        btnOption3 = findViewById(R.id.btnOption3)
        btnOption4 = findViewById(R.id.btnOption4)

        btnNext = findViewById(R.id.btnnext)

        name = intent.getStringExtra("USER_NAME") ?: ""
        category = intent.getStringExtra("CATEGORY") ?: ""

        questionList = getQuestionForCategory(category)

        btnOption1.setOnClickListener(this)
        btnOption2.setOnClickListener(this)
        btnOption3.setOnClickListener(this)
        btnOption4.setOnClickListener(this)
        btnNext.setOnClickListener {
            if (currentQuestionIndex < questionList.size - 1) {
                currentQuestionIndex++
                loadQuestion()
            } else {
                val intent = Intent(this, ScoreActivity::class.java)
                intent.putExtra("USER_NAME", name)
                intent.putExtra("SCORE", score)
                intent.putExtra("TOTAL", questionList.size)
                startActivity(intent)
                finish()


            }
        }
        loadQuestion()
    }

    private fun getQuestionForCategory(category: String): List<Question> {
        return when (category) {
            "Maths" -> listOf(
                Question("What is 2 + 2?", listOf("3", "4", "5", "6"), 1),
                Question("Square root of 16 ?", listOf("2", "3", "4", "5"), 2),


                )

            "Physics" -> listOf(
                Question(
                    "Speed= ?",
                    listOf("Distance/Time", "Time/Distance", "Mass*Velocity", "Force"),
                    0
                ),
                Question("SI unit of Force?", listOf("Joule", "Watt", "Newton", "Pascal"), 2),


                )

            "Chemistry" -> listOf(
                Question("Symbol of Gold ?", listOf("Au", "Ag", "Gd", "Ga"), 0),
                Question("H20 is ?", listOf("Hydrogen", "Oxygen", "Water", "Acid"), 2),


                )

            "Programming" -> listOf(
                Question(
                    "Which is a Programming Language ?",
                    listOf("Python", "Tiger", "Snake", "Lion"),
                    0
                ),
                Question(
                    "Which language is used for android ?",
                    listOf("Python", "Kotlin", "Java", "Rudy"),
                    1
                ),


                )

            else -> emptyList()
        }
    }

    private fun loadQuestion() {
        val question = questionList[currentQuestionIndex]
        tvQuestion.text = question.text
        btnOption1.text = question.options[0]
        btnOption2.text = question.options[1]
        btnOption3.text = question.options[2]
        btnOption4.text = question.options[3]

        resetOptionStyles()
        btnNext.text = if (currentQuestionIndex == questionList.size - 1) "Submit" else "Next"
        selectedOptionIndex = -1


    }

    private fun resetOptionStyles() {
        val buttons = listOf(btnOption1, btnOption2, btnOption3, btnOption4)
        for (btn in buttons) {
            btn.background = ContextCompat.getDrawable(this, R.drawable.default_option)
            btn.isEnabled = true
        }
    }

    override fun onClick(v: View?) {
        if (selectedOptionIndex != -1) return

        val clickedButton = v as Button
        val selectedIndex = when (clickedButton.id) {
            R.id.btnOption1 -> 0
            R.id.btnOption2 -> 1
            R.id.btnOption3 -> 2
            R.id.btnOption4 -> 3
            else -> -1

        }
        selectedOptionIndex = selectedIndex
        val question = questionList[currentQuestionIndex]
        val correctIndex = question.correctAnswerIndex

        val buttons = listOf(btnOption1, btnOption2, btnOption3, btnOption4)

        for (i in buttons.indices) {
            buttons[i].background = when {
                i == correctIndex -> ContextCompat.getDrawable(this, R.drawable.correct_answer)
                i == selectedIndex && selectedIndex != correctIndex -> ContextCompat.getDrawable(
                    this,
                    R.drawable.wrong_answer
                )

                else -> ContextCompat.getDrawable(this, R.drawable.default_option)
            }
            buttons[i].isEnabled = false

        }
        if (selectedIndex == correctIndex) score++

    }


}

