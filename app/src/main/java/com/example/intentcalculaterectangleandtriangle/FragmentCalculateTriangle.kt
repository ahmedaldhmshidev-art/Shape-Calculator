package com.example.intentcalculaterectangleandtriangle

import android.content.Context
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.example.intentcalculaterectangleandtriangle.databinding.FragmentCalculateTriangleBinding
import com.google.android.material.bottomsheet.BottomSheetDialogFragment

class FragmentCalculateTriangle : BottomSheetDialogFragment() {


    private lateinit var binding: FragmentCalculateTriangleBinding

    interface OnMultiplyResultListener {
        fun multiplyResult(result : Int)
    }
    private var listener : OnMultiplyResultListener ? = null

    override fun onAttach(context: Context) {
        super.onAttach(context)
        listener = context as OnMultiplyResultListener }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentCalculateTriangleBinding.inflate(inflater, container, false)


       binding.btnCalculateTriangleD.setOnClickListener {
            val num1 = binding.tvBaseFrgTriangleId.text.toString().toIntOrNull()?:0
            val num2 = binding.tvRiseFrgTriangleId.text.toString().toIntOrNull()?:0
            val result = num1 * num2

            listener?.multiplyResult(result)

            dismiss()
        }
          return binding.root
        }

    }



