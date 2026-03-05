package com.example.myapplication

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.myapplication.databinding.ActivityDemoOsTextViewBinding

class DemoOsTextViewActivity:AppCompatActivity()  {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val binding = ActivityDemoOsTextViewBinding.inflate(layoutInflater)
        setContentView(binding.root)

//        binding.osTextView.setOnClickListener { v ->
////            v.isEnabled = !v.isEnabled
////            Log.d("DemoOSTextViewActivity", v.isActivated.toString())
        }


    }