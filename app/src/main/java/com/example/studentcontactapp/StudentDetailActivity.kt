package com.example.studentcontactapp

import android.app.AlertDialog
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.studentcontactapp.data.AppDatabase
import com.example.studentcontactapp.data.Student
import com.example.studentcontactapp.data.StudentRepository
import kotlinx.coroutines.launch

class StudentDetailActivity : AppCompatActivity() {
    private lateinit var repository: StudentRepository
    private lateinit var internalStorageHelper: InternalStorageHelper
    private lateinit var student: Student
    private var studentId: Long = 0
    
    private lateinit var tvDetailName: TextView
    private lateinit var tvDetailNIM: TextView
    private lateinit var tvDetailMajor: TextView
    private lateinit var etNotes: EditText
    private lateinit var btnSaveNotes: Button
    private lateinit var btnDeleteStudent: Button
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_student_detail)
        
        // Enable back button
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        
        // Initialize Room Database
        val database = AppDatabase.getDatabase(this)
        repository = StudentRepository(database.studentDao())
        
        // Initialize Internal Storage Helper
        internalStorageHelper = InternalStorageHelper(this)
        
        // Get student ID from intent
        studentId = intent.getLongExtra("STUDENT_ID", 0)
        
        if (studentId == 0L) {
            Toast.makeText(this, "Error: Invalid student ID", Toast.LENGTH_SHORT).show()
            finish()
            return
        }
        
        // Initialize views
        tvDetailName = findViewById(R.id.tvDetailName)
        tvDetailNIM = findViewById(R.id.tvDetailNIM)
        tvDetailMajor = findViewById(R.id.tvDetailMajor)
        etNotes = findViewById(R.id.etNotes)
        btnSaveNotes = findViewById(R.id.btnSaveNotes)
        btnDeleteStudent = findViewById(R.id.btnDeleteStudent)
        
        // Load student details
        loadStudentDetails()
        
        // Load notes from Internal Storage
        loadNotes()
        
        btnSaveNotes.setOnClickListener {
            saveNotes()
        }
        
        btnDeleteStudent.setOnClickListener {
            showDeleteConfirmation()
        }
    }
    
    private fun loadStudentDetails() {
        lifecycleScope.launch {
            student = repository.getStudentById(studentId) ?: return@launch
            
            tvDetailName.text = student.name
            tvDetailNIM.text = "NIM: ${student.nim}"
            tvDetailMajor.text = "Major: ${student.major}"
        }
    }
    
    private fun loadNotes() {
        val notes = internalStorageHelper.loadNotes(studentId)
        etNotes.setText(notes)
    }
    
    private fun saveNotes() {
        val notes = etNotes.text.toString()
        internalStorageHelper.saveNotes(studentId, notes)
        Toast.makeText(this, "Notes saved successfully", Toast.LENGTH_SHORT).show()
    }
    
    private fun showDeleteConfirmation() {
        AlertDialog.Builder(this)
            .setTitle("Delete Student")
            .setMessage("Are you sure you want to delete this student?")
            .setPositiveButton("Yes") { _, _ ->
                deleteStudent()
            }
            .setNegativeButton("No", null)
            .show()
    }
    
    private fun deleteStudent() {
        lifecycleScope.launch {
            // Delete notes file from internal storage
            internalStorageHelper.deleteNotes(studentId)
            
            // Delete student from database
            repository.deleteById(studentId)
            Toast.makeText(this@StudentDetailActivity, "Student deleted successfully", Toast.LENGTH_SHORT).show()
            finish()
        }
    }
    
    override fun onOptionsItemSelected(item: android.view.MenuItem): Boolean {
        if (item.itemId == android.R.id.home) {
            finish()
            return true
        }
        return super.onOptionsItemSelected(item)
    }
}
