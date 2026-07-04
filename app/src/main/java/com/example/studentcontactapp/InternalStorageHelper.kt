package com.example.studentcontactapp

import android.content.Context
import java.io.*

class InternalStorageHelper(private val context: Context) {
    
    companion object {
        private const val NOTES_DIR = "student_notes"
    }
    
    /**
     * Save notes to internal storage
     * @param studentId The ID of the student
     * @param notes The notes content to save
     */
    fun saveNotes(studentId: Long, notes: String) {
        try {
            // Create notes directory if it doesn't exist
            val notesDir = File(context.filesDir, NOTES_DIR)
            if (!notesDir.exists()) {
                notesDir.mkdirs()
            }
            
            // Create file for this student's notes
            val notesFile = File(notesDir, "student_$studentId.txt")
            
            // Write notes to file
            val writer = FileWriter(notesFile)
            writer.write(notes)
            writer.close()
            
        } catch (e: IOException) {
            e.printStackTrace()
        }
    }
    
    /**
     * Load notes from internal storage
     * @param studentId The ID of the student
     * @return The notes content, or empty string if file doesn't exist
     */
    fun loadNotes(studentId: Long): String {
        try {
            val notesFile = File(context.filesDir, "$NOTES_DIR/student_$studentId.txt")
            
            if (notesFile.exists()) {
                val reader = FileReader(notesFile)
                val bufferedReader = BufferedReader(reader)
                val stringBuilder = StringBuilder()
                var line: String?
                
                while (bufferedReader.readLine().also { line = it } != null) {
                    stringBuilder.append(line)
                    stringBuilder.append("\n")
                }
                
                bufferedReader.close()
                reader.close()
                
                return stringBuilder.toString().trim()
            }
            
        } catch (e: IOException) {
            e.printStackTrace()
        }
        
        return ""
    }
    
    /**
     * Delete notes file for a student
     * @param studentId The ID of the student
     */
    fun deleteNotes(studentId: Long) {
        try {
            val notesFile = File(context.filesDir, "$NOTES_DIR/student_$studentId.txt")
            if (notesFile.exists()) {
                notesFile.delete()
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
    
    /**
     * Check if notes file exists for a student
     * @param studentId The ID of the student
     * @return true if notes file exists, false otherwise
     */
    fun hasNotes(studentId: Long): Boolean {
        val notesFile = File(context.filesDir, "$NOTES_DIR/student_$studentId.txt")
        return notesFile.exists()
    }
}
