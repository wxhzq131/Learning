package com.example.activitytext

import android.content.res.Configuration
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class FistActivity: AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.fist_layout)
        val button1: Button=findViewById(R.id.button1)
        button1.setOnClickListener {
            toast("欢迎来到广州")
        }
        val button2: Button=findViewById(R.id.button2)
        button2.setOnClickListener {
            toast("欢迎来到茂名")
        }
        val button3: Button=findViewById(R.id.button3)
        button3.setOnClickListener {
            toast("欢迎来到中国")
        }
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.main,menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        when(item.itemId){
            R.id.add_item-> Toast.makeText(this,"you clicked Add", Toast.LENGTH_SHORT).show()
            R.id.remove_item-> Toast.makeText(this,"you clicked Remove", Toast.LENGTH_SHORT).show()
        }
        return true
    }

    private fun toast(str:String){
        Toast.makeText(this,str, Toast.LENGTH_SHORT).show()
    }
}