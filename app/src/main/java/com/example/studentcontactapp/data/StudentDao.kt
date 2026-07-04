package com.example.studentcontactapp.data

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface StudentDao {
    @Insert
    suspend fun insert(student: Student): Long
    
    @Update
    suspend fun update(student: Student)
    
    @Delete
    suspend fun delete(student: Student)
    
    @Query("DELETE FROM students WHERE id = :studentId")
    suspend fun deleteById(studentId: Long)
    
    @Query("SELECT * FROM students ORDER BY name ASC")
    fun getAllStudents(): Flow<List<Student>>
    
    @Query("SELECT * FROM students WHERE id = :studentId")
    suspend fun getStudentById(studentId: Long): Student?
    
    @Query("SELECT * FROM students WHERE name LIKE '%' || :query || '%' OR nim LIKE '%' || :query || '%' ORDER BY name ASC")
    fun searchStudents(query: String): Flow<List<Student>>
}
