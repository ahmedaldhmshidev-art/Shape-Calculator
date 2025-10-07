package com.example.intentcalculaterectangleandtriangle

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContract
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.intentcalculaterectangleandtriangle.databinding.ActivityMainBinding
import com.example.intentcalculaterectangleandtriangle.databinding.ActivityRectangleBinding


class MainActivity : AppCompatActivity() , FragmentCalculateTriangle.OnMultiplyResultListener {
private lateinit var binding : ActivityMainBinding

    private val resultLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
         ) {
        result ->
        if (result.resultCode == RESULT_OK){
            val multiply = result.data?.getIntExtra("mulRectangle" , 0)?:0
            binding.tvResltId.text = "Result: $multiply"
        }
    }


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding . root)

        binding.btnRectangleId.setOnClickListener {
           val intent = Intent(this ,RectangleActivity::class.java)
            resultLauncher.launch(intent)
        }

        binding.btnTriangleId.setOnClickListener {
           val bottomFragment = FragmentCalculateTriangle()

                bottomFragment.show(supportFragmentManager , bottomFragment.tag)
        }
    }

    override fun multiplyResult(result: Int) {
        binding.tvResltId.text = "Scor: $result"
    }
}