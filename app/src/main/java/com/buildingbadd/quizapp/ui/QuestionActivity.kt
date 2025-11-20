package com.buildingbadd.quizapp.ui

import android.content.Intent
import android.graphics.Color
import android.graphics.Typeface
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.Button
import android.widget.ImageView
import android.widget.ProgressBar
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.buildingbadd.quizapp.R
import com.buildingbadd.quizapp.model.Questions
import com.buildingbadd.quizapp.utils.Constants
import kotlin.time.Duration.Companion.milliseconds

class QuestionActivity : AppCompatActivity(), View.OnClickListener {
    private lateinit var progressBar: ProgressBar
    private lateinit var textViewProgress: TextView
    private lateinit var textViewQuestion: TextView
    private lateinit var flagImage: ImageView

    private lateinit var textViewOptionOne: TextView
    private lateinit var textViewOptionTwo: TextView
    private lateinit var textViewOptionThree: TextView
    private lateinit var textViewOptionFour: TextView

    private lateinit var checkButton: Button

    private var questionsCounter = 0
    private lateinit var questionsList: MutableList<Questions>
    private var selectedAnswer = 0
    private var answered = false
    private lateinit var currentQuestion: Questions
    private lateinit var name: String
    private var score = 0


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_question)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        progressBar = findViewById(R.id.progressBar)
        textViewProgress = findViewById(R.id.textViewProgress)
        textViewQuestion = findViewById(R.id.textQuestion)
        flagImage = findViewById(R.id.flagImage)
        checkButton = findViewById(R.id.button_check)

        textViewOptionOne = findViewById(R.id.option_one)
        textViewOptionTwo = findViewById(R.id.option_two)
        textViewOptionThree = findViewById(R.id.option_three)
        textViewOptionFour = findViewById(R.id.option_four)

        textViewOptionOne.setOnClickListener(this)
        textViewOptionTwo.setOnClickListener(this)
        textViewOptionThree.setOnClickListener(this)
        textViewOptionFour.setOnClickListener(this)
        checkButton.setOnClickListener(this)

        questionsList = Constants.getQuestions()


        Log.d("Question Size: ", "${questionsList.size}")
        showNextQuestion()

        if (intent.hasExtra(Constants.USER_NAME)){
            name = intent.getStringExtra(Constants.USER_NAME)!!
        }
    }

    private fun showNextQuestion() {

        if (questionsCounter < questionsList.size) {
            currentQuestion = questionsList[questionsCounter]
            checkButton.text = "CHECK"

            resetOptions()
            val question = questionsList[questionsCounter]
            flagImage.setImageResource(question.flag)
            progressBar.progress = questionsCounter
            textViewProgress.text = "${questionsCounter + 1}/${progressBar.max}"
            textViewQuestion.text = question.question
            textViewOptionOne.text = question.option1
            textViewOptionTwo.text = question.option2
            textViewOptionThree.text = question.option3
            textViewOptionFour.text = question.option4
        } else {
            checkButton.text = "FINISH"
            Intent(this, ResultActivity::class.java).also {
                it.putExtra(Constants.USER_NAME, name)
                it.putExtra(Constants.SCORE,score)
                it.putExtra(Constants.TOTAL_QUESTIONS, questionsList.size)
                startActivity(it)
            }
        }

        questionsCounter++
        answered = false
    }

    private fun resetOptions() {
        val options = mutableListOf<TextView>()
        options.add(textViewOptionOne)
        options.add(textViewOptionTwo)
        options.add(textViewOptionThree)
        options.add(textViewOptionFour)

        for (option in options) {
            option.setTextColor(Color.parseColor("#7A8089"))
            option.typeface = Typeface.DEFAULT
            option.background = ContextCompat.getDrawable(
                this,
                R.drawable.default_option_bg

            )
        }
    }

    override fun onClick(view: View?) {
        when (view?.id) {
            R.id.option_one -> {
                selectedOption(textViewOptionOne, 1)
            }

            R.id.option_two -> {
                selectedOption(textViewOptionTwo, 2)
            }

            R.id.option_three -> {
                selectedOption(textViewOptionThree, 3)
            }

            R.id.option_four -> {
                selectedOption(textViewOptionFour, 4)
            }

            R.id.button_check -> {
                if (!answered) {
                    checkAnswer()
//                    Toast.makeText(this, "Something went wrong", Toast.LENGTH_SHORT).show()
                } else {
                    showNextQuestion()
//                    Toast.makeText(this, "Something went wrong", Toast.LENGTH_SHORT).show()
                }
                selectedAnswer = 0
            }

        }

    }

    private fun selectedOption(textView: TextView, selectOptionNumber: Int) {
        resetOptions()
        selectedAnswer = selectOptionNumber
        textView.setTextColor(Color.parseColor("#363A43"))
        textView.setTypeface(textView.typeface, Typeface.BOLD)
        textView.background = ContextCompat.getDrawable(
            this,
            R.drawable.selected_option_bg
        )

    }

    private fun checkAnswer() {
        answered = true
        if (selectedAnswer == currentQuestion.correctAnswer) {
            score++
            highlight(selectedAnswer)
        } else {
            when (selectedAnswer) {
                1 -> {
                    textViewOptionOne.background = ContextCompat.getDrawable(
                        this,
                        R.drawable.wrong_option_bg
                    )
                }

                2 -> {
                    textViewOptionTwo.background = ContextCompat.getDrawable(
                        this,
                        R.drawable.wrong_option_bg
                    )
                }

                3 -> {
                    textViewOptionThree.background = ContextCompat.getDrawable(
                        this,
                        R.drawable.wrong_option_bg
                    )
                }

                4 -> {
                    textViewOptionFour.background = ContextCompat.getDrawable(
                        this,
                        R.drawable.wrong_option_bg
                    )
                }
            }
        }
        checkButton.text = "NEXT"
        showSolution()
    }

    private fun showSolution() {
        selectedAnswer = currentQuestion.correctAnswer
        highlight(selectedAnswer)

    }

    private fun highlight(answer: Int){
        when (selectedAnswer) {
            1 -> {
                textViewOptionOne.background = ContextCompat.getDrawable(
                    this,
                    R.drawable.correct_option_bg
                )
            }

            2 -> {
                textViewOptionTwo.background = ContextCompat.getDrawable(
                    this,
                    R.drawable.correct_option_bg
                )
            }

            3 -> {
                textViewOptionThree.background = ContextCompat.getDrawable(
                    this,
                    R.drawable.correct_option_bg
                )
            }

            4 -> {
                textViewOptionFour.background = ContextCompat.getDrawable(
                    this,
                    R.drawable.correct_option_bg
                )
            }
        }
    }
}