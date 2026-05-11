package com.example.quiz2

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.quiz2.R
import com.example.quiz2.ComplaintAdapter

import com.example.quiz2.Complaint
import com.google.firebase.firestore.FirebaseFirestore

class ComplaintListActivity : AppCompatActivity() {

    lateinit var recyclerView: RecyclerView
    lateinit var tvEmpty: TextView

    lateinit var adapter: ComplaintAdapter

    val complaintList = ArrayList<Complaint>()

    val db = FirebaseFirestore.getInstance()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_complaint_list)

        recyclerView = findViewById(R.id.recyclerView)
        tvEmpty = findViewById(R.id.tvEmpty)

        adapter = ComplaintAdapter(complaintList) {

            val intent = Intent(
                this,
                ComplaintDetailActivity::class.java
            )

            intent.putExtra("complaint", it)

            startActivity(intent)
        }

        recyclerView.layoutManager =
            LinearLayoutManager(this)

        recyclerView.adapter = adapter

        fetchComplaints()
    }

    private fun fetchComplaints() {

        db.collection("complaints")
            .orderBy("createdAt")
            .get()
            .addOnSuccessListener { result ->

                complaintList.clear()

                for (document in result.documents.reversed()) {

                    val complaint =
                        document.toObject(Complaint::class.java)

                    if (complaint != null) {

                        complaintList.add(complaint)
                    }
                }

                adapter.notifyDataSetChanged()

                if (complaintList.isEmpty()) {

                    tvEmpty.visibility = View.VISIBLE

                } else {

                    tvEmpty.visibility = View.GONE
                }
            }
    }
}