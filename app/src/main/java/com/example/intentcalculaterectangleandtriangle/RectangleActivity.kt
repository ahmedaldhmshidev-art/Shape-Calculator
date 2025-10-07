package com.example.intentcalculaterectangleandtriangle

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.intentcalculaterectangleandtriangle.databinding.ActivityMainBinding
import com.example.intentcalculaterectangleandtriangle.databinding.ActivityRectangleBinding

class RectangleActivity : AppCompatActivity() {

    private lateinit var binding: ActivityRectangleBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_rectangle)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets

        }


        binding = ActivityRectangleBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnCalculateRectangleId.setOnClickListener {


        val num1 = binding.tvHeightRectangleId.text.toString().toIntOrNull() ?: 0
        val num2 = binding.tvWidthRectangleId .text.toString().toIntOrNull() ?: 0

        val mul = num1 * num2

        val sendResult = Intent()
        sendResult.putExtra("mulRectangle" , mul)
        setResult(Activity.RESULT_OK , sendResult)
        finish()
    }
}}