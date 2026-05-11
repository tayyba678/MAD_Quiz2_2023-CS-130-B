package com.example.quiz2

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.example.quiz2.R
import com.example.quiz2.Complaint
import com.google.firebase.firestore.FirebaseFirestore

class MainActivity : AppCompatActivity() {

    lateinit var etName: EditText
    lateinit var etRoll: EditText
    lateinit var etTitle: EditText
    lateinit var etDescription: EditText

    lateinit var spinnerCategory: Spinner
    lateinit var spinnerPriority: Spinner

    lateinit var btnSubmit: Button
    lateinit var btnViewComplaints: Button

    val db = FirebaseFirestore.getInstance()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        etName = findViewById(R.id.etName)
        etRoll = findViewById(R.id.etRoll)
        etTitle = findViewById(R.id.etTitle)
        etDescription = findViewById(R.id.etDescription)

        spinnerCategory = findViewById(R.id.spinnerCategory)
        spinnerPriority = findViewById(R.id.spinnerPriority)

        btnSubmit = findViewById(R.id.btnSubmit)
        btnViewComplaints = findViewById(R.id.btnViewComplaints)

        val categories = arrayOf(
            "IT",
            "Library",
            "Transport",
            "Hostel",
            "Accounts",
            "Examination",
            "Cafeteria",
            "Administration"
        )

        val priorities = arrayOf(
            "Low",
            "Medium",
            "High",
            "Urgent"
        )

        spinnerCategory.adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            categories
        )

        spinnerPriority.adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            priorities
        )

        btnSubmit.setOnClickListener {

            validateAndSaveComplaint()
        }

        btnViewComplaints.setOnClickListener {

            startActivity(
                Intent(this, ComplaintListActivity::class.java)
            )
        }
    }

    private fun validateAndSaveComplaint() {

        val name = etName.text.toString().trim()
        val roll = etRoll.text.toString().trim()
        val title = etTitle.text.toString().trim()
        val description = etDescription.text.toString().trim()

        val category = spinnerCategory.selectedItem.toString()
        val priority = spinnerPriority.selectedItem.toString()

        if (name.isEmpty() ||
            roll.isEmpty() ||
            title.isEmpty() ||
            description.isEmpty()
        ) {

            Toast.makeText(
                this,
                "Please fill all fields",
                Toast.LENGTH_SHORT
            ).show()

            return
        }

        val docRef = db.collection("complaints").document()

        val complaint = Complaint(
            id = docRef.id,
            studentName = name,
            rollNumber = roll,
            complaintTitle = title,
            category = category,
            priority = priority,
            description = description
        )

        docRef.set(complaint)
            .addOnSuccessListener {

                Toast.makeText(
                    this,
                    "Complaint Submitted Successfully",
                    Toast.LENGTH_SHORT
                ).show()

                clearFields()
            }
            .addOnFailureListener {

                Toast.makeText(
                    this,
                    "Failed to submit complaint",
                    Toast.LENGTH_SHORT
                ).show()
            }
    }

    private fun clearFields() {

        etName.text.clear()
        etRoll.text.clear()
        etTitle.text.clear()
        etDescription.text.clear()
    }
}