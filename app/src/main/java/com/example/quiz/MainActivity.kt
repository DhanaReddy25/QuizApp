package com.example.quiz

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.Button
import android.widget.EditText
import android.content.Intent
import androidx.appcompat.app.AppCompatActivity


class MainActivity : AppCompatActivity() {
    private lateinit var nameInput:EditText
    private lateinit var buttons:List<Button>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        nameInput=findViewById(R.id.nameinput)

        buttons=listOf(
            findViewById(R.id.btnMaths),
            findViewById(R.id.btnPhysics),
            findViewById(R.id.btnChemistry),
            findViewById(R.id.btnProgramming)
        )
        nameInput.addTextChangedListener(object :TextWatcher{
            override fun afterTextChanged(s: Editable?) {
                val isNotEmpty=s.toString().trim().isNotEmpty()
                buttons.forEach{it.isEnabled=isNotEmpty}
            }

            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
        })
        buttons.forEach { button ->
            button.setOnClickListener {
                val name=nameInput.text.toString().trim()
                val category=button.text.toString()
                val intent=Intent(this,QuestionsActivity::class.java)
                intent.putExtra("USER_NAME",name)
                intent.putExtra("CATEGORY",category)
                startActivity(intent)

            }
        }

    }
}