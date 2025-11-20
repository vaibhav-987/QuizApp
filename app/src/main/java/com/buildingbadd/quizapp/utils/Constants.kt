package com.buildingbadd.quizapp.utils

import com.buildingbadd.quizapp.R
import com.buildingbadd.quizapp.model.Questions

object Constants {

    const val USER_NAME = "user_name"
    const val TOTAL_QUESTIONS = "total_questions"
    const val SCORE = "correct_answers"


    fun getQuestions(): MutableList<Questions> {
        val question = mutableListOf<Questions>()

        val ques1 = Questions(
            1,
            "Which Country's flag is shown below",
            R.drawable.afg,
            "Iraq",
            "Afghanistan",
            "India",
            "Japan",
            2
        )
        question.add(ques1)
        val ques2 = Questions(
            2,
            "Which Country's flag is shown below",
            R.drawable.france,
            "Colombia",
            "Niger",
            "France",
            "Iran",
            3
        )
        question.add(ques2)
        val ques3 = Questions(
            3,
            "Which Country's flag is shown below",
            R.drawable.iraq,
            "Iran",
            "Iraq",
            "Saudi Arebia",
            "Pakistan",
            2
        )
        question.add(ques3)
        val ques4 = Questions(
            4,
            "Which Country's flag is shown below",
            R.drawable.colombia,
            "Colombia",
            "Afghanistan",
            "Portugal",
            "Romania",
            1
        )
        question.add(ques4)
        val ques5 = Questions(
            5,
            "Which Country's flag is shown below",
            R.drawable.ireland,
            "Iran",
            "Ireland",
            "India",
            "France",
            2
        )
        question.add(ques5)
        val ques6 = Questions(
            6,
            "Which Country's flag is shown below",
            R.drawable.nkorea,
            "North Korea",
            "Germany",
            "Portugal",
            "Japan",
            1
        )
        question.add(ques6)
        val ques7 = Questions(
            7,
            "Which Country's flag is shown below",
            R.drawable.switzerland,
            "Chile",
            "China",
            "India",
            "Switzerland",
            4
        )
        question.add(ques7)
        val ques8 = Questions(
            8,
            "Which Country's flag is shown below",
            R.drawable.skorea,
            "Iraq",
            "South Korea",
            "Bangladesh",
            "Finland",
            2
        )
        question.add(ques8)
        val ques9 = Questions(
            9,
            "Which Country's flag is shown below",
            R.drawable.usv_island,
            "Myanmar",
            "Parague",
            "United  States of Virgin Island",
            "United Arab Emirates",
            2
        )
        question.add(ques9)
        val ques10 = Questions(
            1,
            "Which Country's flag is shown below",
            R.drawable.finland,
            "Ireland",
            "Switzerland",
            "Finland",
            "Chile",
            3
        )
        question.add(ques10)
        val ques11 = Questions(
            1,
            "Which Country's flag is shown below",
            R.drawable.germany,
            "Kazakhstan",
            "Iran",
            "England",
            "Germany",
            2
        )
        question.add(ques11)
        return question
    }
}