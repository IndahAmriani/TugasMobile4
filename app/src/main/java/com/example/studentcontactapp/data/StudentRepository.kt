package com.example.studentcontactapp.data

import kotlinx.coroutines.flow.Flow

class StudentRepository(private val studentDao: StudentDao) {
    
    suspend fun insert(student: Student): Long {
        return studentDao.insert(student)
    }
    
    suspend fun update(student: Student) {
        studentDao.update(student)
    }
    
    suspend fun delete(student: Student) {
        studentDao.delete(student)
    }
    
    suspend fun deleteById(studentId: Long) {
        studentDao.deleteById(studentId)
    }
    
    fun getAllStudents(): Flow<List<Student>> {
        return studentDao.getAllStudents()
    }
    
    suspend fun getStudentById(studentId: Long): Student? {
        return studentDao.getStudentById(studentId)
    }
    
    fun searchStudents(query: String): Flow<List<Student>> {
        return studentDao.searchStudents(query)
    }
}
