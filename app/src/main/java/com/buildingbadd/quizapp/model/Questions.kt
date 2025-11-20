package com.buildingbadd.quizapp.model

data class Questions(
    val id: Int,
    val question: String,
    val flag: Int,
    val option1: String,
    val option2: String,
    val option3: String,
    val option4: String,
    val correctAnswer: Int
)
