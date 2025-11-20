package com.buildingbadd.quizapp

//import android.content.Intent
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.buildingbadd.quizapp.ui.QuestionActivity
import com.buildingbadd.quizapp.utils.Constants

class MainActivity : AppCompatActivity() {
    private lateinit var button: Button
    private lateinit var edit: EditText

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        button = findViewById(R.id.button2)
        edit = findViewById(R.id.editTextText2)

        button.setOnClickListener {
            if(!edit.text.isEmpty()){
                Intent(this@MainActivity, QuestionActivity::class.java).also {
                    it.putExtra(Constants.USER_NAME, edit.text.toString())
                    startActivity(it)

                }
            }
            else{
                Toast.makeText(this@MainActivity,"Please enter your name", Toast.LENGTH_LONG).show()
            }

        }
    }
}