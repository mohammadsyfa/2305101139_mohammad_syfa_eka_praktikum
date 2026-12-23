package com.example.sqlitedemo

import android.os.Bundle
import android.text.InputType
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.sqlitedemo.adapter.StudentAdapter
import com.example.sqlitedemo.db.StudentDAO
import com.example.sqlitedemo.model.Student

class MainActivity : AppCompatActivity() {
    private lateinit var dao: StudentDAO
    private lateinit var adapter: StudentAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        dao = StudentDAO(this)
        val etNama = findViewById<EditText>(R.id.etNama)
        val etUsia = findViewById<EditText>(R.id.etUsia)
        val list = findViewById<RecyclerView>(R.id.recyclerView)
        adapter = StudentAdapter(dao.getAllStudents().toMutableList(), ::showEditDialog, ::confirmDelete)
        list.layoutManager = LinearLayoutManager(this)
        list.adapter = adapter

        findViewById<Button>(R.id.btnSimpan).setOnClickListener {
            val nama = etNama.text.toString().trim()
            if (nama.isEmpty()) {
                toast("Nama tidak boleh kosong")
                return@setOnClickListener
            }
            dao.insertStudent(nama, etUsia.text.toString().toIntOrNull() ?: 0)
            etNama.text.clear()
            etUsia.text.clear()
            refresh()
            toast("Data tersimpan")
        }
    }

    private fun refresh() = adapter.updateData(dao.getAllStudents())

    private fun toast(text: String) = Toast.makeText(this, text, Toast.LENGTH_SHORT).show()

    private fun showEditDialog(student: Student) {
        val nama = EditText(this).apply { setText(student.name) }
        val usia = EditText(this).apply {
            setText(student.age.toString())
            inputType = InputType.TYPE_CLASS_NUMBER
        }
        val box = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            addView(nama)
            addView(usia)
        }
        AlertDialog.Builder(this)
            .setTitle("Edit Data")
            .setView(box)
            .setPositiveButton("Update") { _, _ ->
                val baru = nama.text.toString().trim()
                if (baru.isNotEmpty()) {
                    dao.updateStudent(student.id, baru, usia.text.toString().toIntOrNull() ?: 0)
                    refresh()
                }
            }
            .setNegativeButton("Batal", null)
            .show()
    }

    private fun confirmDelete(student: Student) {
        AlertDialog.Builder(this)
            .setMessage("Hapus ${student.name}?")
            .setPositiveButton("Hapus") { _, _ ->
                dao.deleteStudent(student.id)
                refresh()
            }
            .setNegativeButton("Batal", null)
            .show()
    }
}
