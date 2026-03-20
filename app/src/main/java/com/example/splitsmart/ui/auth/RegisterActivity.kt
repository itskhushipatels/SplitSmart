package com.example.splitsmart.ui.auth

import android.os.Bundle
import android.widget.*
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.example.splitsmart.R
import com.example.splitsmart.viewmodel.AuthViewModel


class RegisterActivity : AppCompatActivity() {

    private val viewModel: AuthViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        val email = findViewById<EditText>(R.id.email)
        val password = findViewById<EditText>(R.id.password)
        val registerBtn = findViewById<Button>(R.id.registerBtn)

        registerBtn.setOnClickListener {
            viewModel.register(
                email.text.toString(),
                password.text.toString()
            )
        }

        viewModel.loginResult.observe(this) {
            if (it) {
                Toast.makeText(this, "Registered!", Toast.LENGTH_SHORT).show()
                finish()
            }
        }
    }
}