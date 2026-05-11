package com.example.quiz2

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ComplaintDetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_complaint_detail)

        val complaint =
            intent.getSerializableExtra("complaint") as? Complaint

        complaint?.let {

            findViewById<TextView>(R.id.tvStudentName).text = it.studentName
            findViewById<TextView>(R.id.tvRollNumber).text = it.rollNumber
            findViewById<TextView>(R.id.tvComplaintTitle).text = it.complaintTitle
            findViewById<TextView>(R.id.tvCategory).text = it.category
            findViewById<TextView>(R.id.tvPriority).text = it.priority
            findViewById<TextView>(R.id.tvDescription).text = it.description
            findViewById<TextView>(R.id.tvStatus).text = it.status
        }
    }
}