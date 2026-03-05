package com.example.myapplication

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.myapplication.databinding.ActivityDemoOsButtonBinding
import com.example.myapplication.databinding.ActivityMainBinding

class DemoOsButtonActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val binding = ActivityDemoOsButtonBinding.inflate(layoutInflater)
        setContentView(binding.root)

    }
    companion object {
        private val TAG = "DemoOSButtonActivity"
    }
}