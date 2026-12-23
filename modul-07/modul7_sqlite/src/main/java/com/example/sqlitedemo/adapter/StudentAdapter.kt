package com.example.sqlitedemo.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.sqlitedemo.R
import com.example.sqlitedemo.model.Student

class StudentAdapter(
    private val students: MutableList<Student>,
    private val onEdit: (Student) -> Unit,
    private val onDelete: (Student) -> Unit
) : RecyclerView.Adapter<StudentAdapter.Holder>() {

    class Holder(view: View) : RecyclerView.ViewHolder(view)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) = Holder(
        LayoutInflater.from(parent.context).inflate(R.layout.item_student, parent, false))

    override fun onBindViewHolder(holder: Holder, position: Int) {
        val s = students[position]
        val v = holder.itemView
        v.findViewById<TextView>(R.id.tvName).text = s.name
        v.findViewById<TextView>(R.id.tvAge).text = "Umur: ${s.age}"
        v.findViewById<Button>(R.id.btnEdit).setOnClickListener { onEdit(s) }
        v.findViewById<Button>(R.id.btnDelete).setOnClickListener { onDelete(s) }
    }

    override fun getItemCount() = students.size

    fun updateData(newData: List<Student>) {
        students.clear()
        students.addAll(newData)
        notifyDataSetChanged()
    }
}
