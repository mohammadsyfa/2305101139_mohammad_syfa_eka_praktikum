package com.example.sqlitedemo.db

import android.content.ContentValues
import android.content.Context
import com.example.sqlitedemo.model.Student

class StudentDAO(context: Context) {
    private val helper = MyDatabaseHelper(context)
    private val table = MyDatabaseHelper.TABLE_NAME

    private fun values(name: String, age: Int) = ContentValues().apply {
        put(MyDatabaseHelper.COLUMN_NAME, name)
        put(MyDatabaseHelper.COLUMN_AGE, age)
    }

    fun insertStudent(name: String, age: Int): Long =
        helper.writableDatabase.insert(table, null, values(name, age))

    fun getAllStudents(): List<Student> {
        val students = mutableListOf<Student>()
        helper.readableDatabase.query(table, null, null, null, null, null, null).use {
            while (it.moveToNext()) {
                students.add(Student(
                    it.getInt(it.getColumnIndexOrThrow(MyDatabaseHelper.COLUMN_ID)),
                    it.getString(it.getColumnIndexOrThrow(MyDatabaseHelper.COLUMN_NAME)),
                    it.getInt(it.getColumnIndexOrThrow(MyDatabaseHelper.COLUMN_AGE))
                ))
            }
        }
        return students
    }

    fun updateStudent(id: Int, name: String, age: Int): Int =
        helper.writableDatabase.update(table, values(name, age), "id=?", arrayOf(id.toString()))

    fun deleteStudent(id: Int): Int =
        helper.writableDatabase.delete(table, "id=?", arrayOf(id.toString()))
}
