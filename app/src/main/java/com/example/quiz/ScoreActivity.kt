package com.example.quiz


import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
class ScoreActivity : AppCompatActivity(){
    private lateinit var tvCongo: TextView
    private lateinit var tvScore: TextView
    private lateinit var btnRetry: Button
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_score)

        tvCongo=findViewById(R.id.tvCongo)
        tvScore=findViewById(R.id.tvScore)
        btnRetry=findViewById(R.id.btnRetry)

        val name=intent.getStringExtra("USER_NAME")?:"User"
        val score=intent.getIntExtra("SCORE",0)
        val total=intent.getIntExtra("TOTAL",0)

        tvCongo.text="🎉 Well done, $name!!"
        tvScore.text="Your Score: $score / $total"

        btnRetry.setOnClickListener {
            val intent= Intent(this, MainActivity::class.java)
            startActivity(intent)
            finish()
        }


    }

}