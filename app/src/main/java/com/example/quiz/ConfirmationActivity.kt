package com.example.quiz

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class ConfirmationActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_confirmation)

        val mainView = findViewById<android.view.View>(R.id.confirmation_main)
        ViewCompat.setOnApplyWindowInsetsListener(mainView) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val tvName = findViewById<TextView>(R.id.tvNameResult)
        val tvPhone = findViewById<TextView>(R.id.tvPhoneResult)
        val tvEmail = findViewById<TextView>(R.id.tvEmailResult)
        val tvType = findViewById<TextView>(R.id.tvTypeResult)
        val tvDate = findViewById<TextView>(R.id.tvDateResult)
        val tvTime = findViewById<TextView>(R.id.tvTimeResult)
        val tvGender = findViewById<TextView>(R.id.tvGenderResult)
        val btnBackHome = findViewById<Button>(R.id.btnBackHome)

        val name = intent.getStringExtra("NAME") ?: ""
        val phone = intent.getStringExtra("PHONE") ?: ""
        val email = intent.getStringExtra("EMAIL") ?: ""
        val type = intent.getStringExtra("TYPE") ?: ""
        val date = intent.getStringExtra("DATE") ?: ""
        val time = intent.getStringExtra("TIME") ?: ""
        val gender = intent.getStringExtra("GENDER") ?: ""

        tvName.text = getString(R.string.confirm_name, name)
        tvPhone.text = getString(R.string.confirm_phone, phone)
        tvEmail.text = getString(R.string.confirm_email, email)
        tvType.text = getString(R.string.confirm_type, type)
        tvDate.text = getString(R.string.confirm_date, date)
        tvTime.text = getString(R.string.confirm_time, time)
        tvGender.text = getString(R.string.confirm_gender, gender)

        btnBackHome.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK
            startActivity(intent)
            finish()
        }
    }
}