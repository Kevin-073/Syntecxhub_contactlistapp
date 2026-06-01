package com.example.contactlistapp

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        val name = intent.getStringExtra("name")
        val phone = intent.getStringExtra("phone")
        val image = intent.getIntExtra("image", 0)

        findViewById<TextView>(R.id.detailName).text = name
        findViewById<TextView>(R.id.detailPhone).text = phone
        findViewById<ImageView>(R.id.detailImage).setImageResource(image)
    }
}
