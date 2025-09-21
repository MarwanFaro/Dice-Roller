package com.example.diceroller

import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val image1:ImageView = findViewById(R.id.dice_1v)
        val image2:ImageView = findViewById(R.id.dice_2v)
        val btn: Button = findViewById(R.id.roll_btn)

        btn.setOnClickListener{
            val randromNo = (1..6).random()
            val randromNo2 = (1..6).random()
            when(randromNo){
                1->image1.setImageResource(R.drawable.dice_1)
                2->image1.setImageResource(R.drawable.dice_2)
                3->image1.setImageResource(R.drawable.dice_3)
                4->image1.setImageResource(R.drawable.dice_4)
                5->image1.setImageResource(R.drawable.dice_5)
                6->image1.setImageResource(R.drawable.dice_6)
            }
            when(randromNo2){
                1->image2.setImageResource(R.drawable.dice_1)
                2->image2.setImageResource(R.drawable.dice_2)
                3->image2.setImageResource(R.drawable.dice_3)
                4->image2.setImageResource(R.drawable.dice_4)
                5->image2.setImageResource(R.drawable.dice_5)
                6->image2.setImageResource(R.drawable.dice_6)
            }
        }







    }
}