package com.example.studentcontactapp

import android.content.Context
import android.content.SharedPreferences

class SharedPreferencesHelper(context: Context) {
    private val sharedPreferences: SharedPreferences = context.getSharedPreferences("UserPrefs", Context.MODE_PRIVATE)
    private val editor: SharedPreferences.Editor = sharedPreferences.edit()
    
    companion object {
        private const val KEY_USERNAME = "username"
        private const val KEY_PASSWORD = "password"
        private const val KEY_REMEMBER_ME = "rememberMe"
        private const val KEY_IS_LOGGED_IN = "isLoggedIn"
    }
    
    // Save login credentials
    fun saveCredentials(username: String, password: String, rememberMe: Boolean) {
        editor.putString(KEY_USERNAME, username)
        editor.putString(KEY_PASSWORD, password)
        editor.putBoolean(KEY_REMEMBER_ME, rememberMe)
        editor.putBoolean(KEY_IS_LOGGED_IN, true)
        editor.apply()
    }
    
    // Clear credentials (when Remember Me is unchecked)
    fun clearCredentials() {
        editor.remove(KEY_USERNAME)
        editor.remove(KEY_PASSWORD)
        editor.putBoolean(KEY_REMEMBER_ME, false)
        editor.putBoolean(KEY_IS_LOGGED_IN, true)
        editor.apply()
    }
    
    // Logout - clear all session data
    fun logout() {
        editor.clear()
        editor.apply()
    }
    
    // Check if user is logged in
    fun isLoggedIn(): Boolean {
        return sharedPreferences.getBoolean(KEY_IS_LOGGED_IN, false)
    }
    
    // Get saved username
    fun getUsername(): String? {
        return sharedPreferences.getString(KEY_USERNAME, "")
    }
    
    // Get saved password
    fun getPassword(): String? {
        return sharedPreferences.getString(KEY_PASSWORD, "")
    }
    
    // Check if Remember Me was enabled
    fun isRememberMeEnabled(): Boolean {
        return sharedPreferences.getBoolean(KEY_REMEMBER_ME, false)
    }
}
