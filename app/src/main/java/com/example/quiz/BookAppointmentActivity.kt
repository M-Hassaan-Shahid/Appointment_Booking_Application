package com.example.quiz

import android.app.DatePickerDialog
import android.app.TimePickerDialog
import android.content.Intent
import android.os.Bundle
import android.util.Patterns
import android.widget.*
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import java.util.*

class BookAppointmentActivity : AppCompatActivity() {

    private lateinit var etFullName: EditText
    private lateinit var etPhone: EditText
    private lateinit var etEmail: EditText
    private lateinit var spinnerType: Spinner
    private lateinit var btnSelectDate: Button
    private lateinit var btnSelectTime: Button
    private lateinit var tvSelectedDateTime: TextView
    private lateinit var rgGender: RadioGroup
    private lateinit var cbTerms: CheckBox
    private lateinit var btnConfirm: Button

    private var selectedDate = ""
    private var selectedTime = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_book_appointment)
        
        val mainView = findViewById<android.view.View>(R.id.book_appointment_main) ?: findViewById<android.view.View>(android.R.id.content)
        ViewCompat.setOnApplyWindowInsetsListener(mainView) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        etFullName = findViewById(R.id.etFullName)
        etPhone = findViewById(R.id.etPhone)
        etEmail = findViewById(R.id.etEmail)
        spinnerType = findViewById(R.id.spinnerType)
        btnSelectDate = findViewById(R.id.btnSelectDate)
        btnSelectTime = findViewById(R.id.btnSelectTime)
        tvSelectedDateTime = findViewById(R.id.tvSelectedDateTime)
        rgGender = findViewById(R.id.rgGender)
        cbTerms = findViewById(R.id.cbTerms)
        btnConfirm = findViewById(R.id.btnConfirm)

        val adapter = ArrayAdapter.createFromResource(
            this,
            R.array.appointment_types,
            android.R.layout.simple_spinner_item
        )
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerType.adapter = adapter

        btnSelectDate.setOnClickListener {
            val c = Calendar.getInstance()
            val year = c.get(Calendar.YEAR)
            val month = c.get(Calendar.MONTH)
            val day = c.get(Calendar.DAY_OF_MONTH)

            val dpd = DatePickerDialog(this, { _, y, m, d ->
                selectedDate = "$d/${m + 1}/$y"
                updateDateTimeDisplay()
            }, year, month, day)
            dpd.show()
        }

        btnSelectTime.setOnClickListener {
            val c = Calendar.getInstance()
            val hour = c.get(Calendar.HOUR_OF_DAY)
            val minute = c.get(Calendar.MINUTE)

            val tpd = TimePickerDialog(this, { _, h, min ->
                selectedTime = String.format("%02d:%02d", h, min)
                updateDateTimeDisplay()
            }, hour, minute, true)
            tpd.show()
        }

        btnConfirm.setOnClickListener {
            if (validateForm()) {
                val intent = Intent(this, ConfirmationActivity::class.java)
                intent.putExtra("NAME", etFullName.text.toString())
                intent.putExtra("PHONE", etPhone.text.toString())
                intent.putExtra("EMAIL", etEmail.text.toString())
                intent.putExtra("TYPE", spinnerType.selectedItem.toString())
                intent.putExtra("DATE", selectedDate)
                intent.putExtra("TIME", selectedTime)
                
                val selectedGenderId = rgGender.checkedRadioButtonId
                val gender = findViewById<RadioButton>(selectedGenderId)?.text.toString()
                intent.putExtra("GENDER", gender)
                
                startActivity(intent)
            }
        }
    }

    private fun updateDateTimeDisplay() {
        tvSelectedDateTime.text = "Selected: $selectedDate $selectedTime"
    }

    private fun validateForm(): Boolean {
        val name = etFullName.text.toString().trim()
        val phone = etPhone.text.toString().trim()
        val email = etEmail.text.toString().trim()

        if (name.isEmpty()) {
            etFullName.error = "Name must not be empty"
            etFullName.requestFocus()
            return false
        }
        
        if (phone.isEmpty()) {
            etPhone.error = "Phone number must not be empty"
            etPhone.requestFocus()
            return false
        }

        if (email.isEmpty()) {
            etEmail.error = "Email must not be empty"
            etEmail.requestFocus()
            return false
        } else if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            etEmail.error = "Please enter a valid email address"
            etEmail.requestFocus()
            return false
        }

        if (spinnerType.selectedItemPosition == 0) {
            Toast.makeText(this, "Appointment type must be selected", Toast.LENGTH_SHORT).show()
            return false
        }
        
        if (selectedDate.isEmpty()) {
            Toast.makeText(this, "Appointment date must be selected", Toast.LENGTH_SHORT).show()
            return false
        }
        
        if (selectedTime.isEmpty()) {
            Toast.makeText(this, "Appointment time must be selected", Toast.LENGTH_SHORT).show()
            return false
        }

        if (rgGender.checkedRadioButtonId == -1) {
            Toast.makeText(this, "Please select gender", Toast.LENGTH_SHORT).show()
            return false
        }

        if (!cbTerms.isChecked) {
            Toast.makeText(this, "Terms and Conditions checkbox must be checked", Toast.LENGTH_SHORT).show()
            return false
        }
        return true
    }
}