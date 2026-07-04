package com.example.studentcontactapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class LoginActivity : AppCompatActivity() {
    private lateinit var sharedPreferencesHelper: SharedPreferencesHelper
    private lateinit var etUsername: EditText
    private lateinit var etPassword: EditText
    private lateinit var cbRememberMe: CheckBox
    private lateinit var btnLogin: Button
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)
        
        sharedPreferencesHelper = SharedPreferencesHelper(this)
        
        etUsername = findViewById(R.id.etUsername)
        etPassword = findViewById(R.id.etPassword)
        cbRememberMe = findViewById(R.id.cbRememberMe)
        btnLogin = findViewById(R.id.btnLogin)
        
        // Load saved credentials if Remember Me was checked
        loadSavedCredentials()
        
        btnLogin.setOnClickListener {
            login()
        }
    }
    
    private fun loadSavedCredentials() {
        if (sharedPreferencesHelper.isRememberMeEnabled()) {
            etUsername.setText(sharedPreferencesHelper.getUsername())
            etPassword.setText(sharedPreferencesHelper.getPassword())
            cbRememberMe.isChecked = true
        }
    }
    
    private fun login() {
        val username = etUsername.text.toString().trim()
        val password = etPassword.text.toString().trim()
        
        if (username.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "Username dan password tidak boleh kosong", Toast.LENGTH_SHORT).show()
            return
        }
        
        // Simple validation (in real app, this should be against a server)
        if (username.length >= 3 && password.length >= 4) {
            if (cbRememberMe.isChecked) {
                sharedPreferencesHelper.saveCredentials(username, password, true)
            } else {
                sharedPreferencesHelper.clearCredentials()
            }
            
            Toast.makeText(this, "Login berhasil", Toast.LENGTH_SHORT).show()
            
            val intent = Intent(this, StudentListActivity::class.java)
            startActivity(intent)
            finish()
        } else {
            Toast.makeText(this, "Username minimal 3 karakter, password minimal 4 karakter", Toast.LENGTH_SHORT).show()
        }
    }
}
