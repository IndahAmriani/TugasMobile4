package com.example.studentcontactapp

import android.app.AlertDialog
import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.LayoutInflater
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.studentcontactapp.adapter.StudentAdapter
import com.example.studentcontactapp.data.AppDatabase
import com.example.studentcontactapp.data.Student
import com.example.studentcontactapp.data.StudentRepository
import com.example.studentcontactapp.databinding.DialogAddStudentBinding
import kotlinx.coroutines.launch

class StudentListActivity : AppCompatActivity() {
    private lateinit var sharedPreferencesHelper: SharedPreferencesHelper
    private lateinit var repository: StudentRepository
    private lateinit var adapter: StudentAdapter
    private lateinit var rvStudents: RecyclerView
    private lateinit var etSearch: EditText
    private lateinit var btnAddStudent: Button
    private lateinit var btnLogout: Button
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_student_list)
        
        sharedPreferencesHelper = SharedPreferencesHelper(this)
        
        // Initialize Room Database
        val database = AppDatabase.getDatabase(this)
        repository = StudentRepository(database.studentDao())
        
        rvStudents = findViewById(R.id.rvStudents)
        etSearch = findViewById(R.id.etSearch)
        btnAddStudent = findViewById(R.id.btnAddStudent)
        btnLogout = findViewById(R.id.btnLogout)
        
        // Setup RecyclerView
        adapter = StudentAdapter(emptyList()) { student ->
            openStudentDetail(student.id)
        }
        rvStudents.layoutManager = LinearLayoutManager(this)
        rvStudents.adapter = adapter
        
        // Load students from database
        loadStudents()
        
        btnAddStudent.setOnClickListener {
            showAddStudentDialog()
        }
        
        btnLogout.setOnClickListener {
            logout()
        }
        
        etSearch.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) {
                val query = s.toString().trim()
                if (query.isNotEmpty()) {
                    searchStudents(query)
                } else {
                    loadStudents()
                }
            }
        })
    }
    
    private fun loadStudents() {
        lifecycleScope.launch {
            repository.getAllStudents().collect { students ->
                adapter.updateStudents(students)
            }
        }
    }
    
    private fun searchStudents(query: String) {
        lifecycleScope.launch {
            repository.searchStudents(query).collect { students ->
                adapter.updateStudents(students)
            }
        }
    }
    
    private fun showAddStudentDialog() {
        val dialogBinding = DialogAddStudentBinding.inflate(LayoutInflater.from(this))
        val dialog = AlertDialog.Builder(this)
            .setView(dialogBinding.root)
            .create()
        
        dialogBinding.btnCancel.setOnClickListener {
            dialog.dismiss()
        }
        
        dialogBinding.btnSave.setOnClickListener {
            val name = dialogBinding.etStudentName.text.toString().trim()
            val nim = dialogBinding.etStudentNIM.text.toString().trim()
            val major = dialogBinding.etStudentMajor.text.toString().trim()
            
            if (name.isEmpty() || nim.isEmpty() || major.isEmpty()) {
                Toast.makeText(this@StudentListActivity, "Semua字段 harus diisi", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            
            lifecycleScope.launch {
                val student = Student(name = name, nim = nim, major = major)
                repository.insert(student)
                Toast.makeText(this@StudentListActivity, "Mahasiswa berhasil ditambahkan", Toast.LENGTH_SHORT).show()
                dialog.dismiss()
            }
        }
        
        dialog.show()
    }
    
    private fun openStudentDetail(studentId: Long) {
        val intent = Intent(this, StudentDetailActivity::class.java)
        intent.putExtra("STUDENT_ID", studentId)
        startActivity(intent)
    }
    
    private fun logout() {
        sharedPreferencesHelper.logout()
        
        val intent = Intent(this, LoginActivity::class.java)
        startActivity(intent)
        finish()
    }
}
