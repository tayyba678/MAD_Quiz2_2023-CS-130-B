package com.example.quiz2

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class ComplaintAdapter(
    private val list: ArrayList<Complaint>,
    private val onClick: (Complaint) -> Unit
) : RecyclerView.Adapter<ComplaintAdapter.VH>() {

    class VH(v: View) : RecyclerView.ViewHolder(v) {

        val title: TextView = v.findViewById(R.id.txtTitle)
        val name: TextView = v.findViewById(R.id.txtName)
        val roll: TextView = v.findViewById(R.id.txtRoll)
        val cat: TextView = v.findViewById(R.id.txtCat)
        val pri: TextView = v.findViewById(R.id.txtPri)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {

        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_complaint, parent, false)

        return VH(view)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {

        val c = list[position]

        holder.title.text = c.complaintTitle
        holder.name.text = c.studentName
        holder.roll.text = c.rollNumber
        holder.cat.text = c.category
        holder.pri.text = c.priority

        holder.itemView.setOnClickListener {
            onClick(c)
        }
    }

    override fun getItemCount(): Int {
        return list.size
    }
}