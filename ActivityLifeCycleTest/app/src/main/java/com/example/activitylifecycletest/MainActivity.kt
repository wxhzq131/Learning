package com.example.activitylifecycletest

import android.content.Context
import android.util.Log
import android.content.Intent
import android.content.pm.ChangedPackages
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle

class MainActivity :AppCompatActivity() {
    private val tag="MainActivity"
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d(tag,"onCreate")
        setContentView(R.layout.activity_main)
        val button1 = findViewById<Button>(R.id.startNormalActivity)
        val button2=findViewById<Button>(R.id.startDialogActivity)
        button1.setOnClickListener{
            goto(this, NormalActivity::class.java)
        }
        button2.setOnClickListener {
            goto(this, DialogActivity::class.java)
        }
    }
    private fun goto(packageContext: Context, cls: Class<*>) {
        val intent = Intent(packageContext, cls)
        startActivity(intent)
    }

    override fun onStart() {
        super.onStart()
        Log.d(tag,"onStart")
    }

    override fun onResume() {
        super.onResume()
        Log.d(tag,"onResume")
    }

    override fun onPause() {
        super.onPause()
        Log.d(tag,"onPause")
    }

    override fun onStop() {
        super.onStop()
        Log.d(tag,"onStop")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d(tag,"onDestroy")
    }

    override fun onRestart() {
        super.onRestart()
        Log.d(tag,"onRestart")
    }
}
