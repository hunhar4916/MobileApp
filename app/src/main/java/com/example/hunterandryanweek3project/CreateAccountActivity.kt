package com.example.hunterandryanweek3project

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class CreateAccountActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_create_account)

        val etDisplayName     = findViewById<EditText>(R.id.etDisplayName)
        val etEmail           = findViewById<EditText>(R.id.etEmail)
        val etBuildingCode    = findViewById<EditText>(R.id.etBuildingCode)
        val etPassword        = findViewById<EditText>(R.id.etPassword)
        val etConfirmPassword = findViewById<EditText>(R.id.etConfirmPassword)
        val btnRegister       = findViewById<Button>(R.id.btnRegister)
        val tvHaveAccount     = findViewById<TextView>(R.id.tvHaveAccount)

        btnRegister.setOnClickListener {
            val name     = etDisplayName.text.toString().trim()
            val email    = etEmail.text.toString().trim()
            val building = etBuildingCode.text.toString().trim()
            val password = etPassword.text.toString()
            val confirm  = etConfirmPassword.text.toString()

            if (name.isEmpty())         { etDisplayName.error = getString(R.string.error_empty_name); return@setOnClickListener }
            if (email.isEmpty())        { etEmail.error = getString(R.string.error_empty_email); return@setOnClickListener }
            if (building.isEmpty())     { etBuildingCode.error = getString(R.string.error_empty_building); return@setOnClickListener }
            if (password.length < 6)    { etPassword.error = getString(R.string.error_short_password); return@setOnClickListener }
            if (password != confirm)    { etConfirmPassword.error = getString(R.string.error_password_mismatch); return@setOnClickListener }

            if (UserSession.register(email, password, name, building)) {
                val intent = Intent(this, HomeFeedActivity::class.java)
                intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                startActivity(intent)
                finish()
            } else {
                Toast.makeText(this, getString(R.string.error_email_taken), Toast.LENGTH_SHORT).show()
            }
        }

        tvHaveAccount.setOnClickListener { finish() }
    }
}