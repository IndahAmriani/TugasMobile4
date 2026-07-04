package com.example.studentcontactapp

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    private lateinit var sharedPreferencesHelper: SharedPreferencesHelper
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        sharedPreferencesHelper = SharedPreferencesHelper(this)
        
        // Check if user is logged in
        if (sharedPreferencesHelper.isLoggedIn()) {
            // User is logged in, go to Student List
            val intent = Intent(this, StudentListActivity::class.java)
            startActivity(intent)
            finish()
        } else {
            // User is not logged in, go to Login
            val intent = Intent(this, LoginActivity::class.java)
            startActivity(intent)
            finish()
        }
    }
}
