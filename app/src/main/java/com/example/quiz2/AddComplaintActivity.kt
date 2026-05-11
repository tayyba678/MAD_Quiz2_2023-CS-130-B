package com.example.quiz2

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.firestore.FirebaseFirestore

class AddComplaintActivity : AppCompatActivity() {

    private lateinit var db: FirebaseFirestore

    private lateinit var etName: EditText
    private lateinit var etRoll: EditText
    private lateinit var etTitle: EditText
    private lateinit var etDesc: EditText

    private lateinit var spCategory: Spinner
    private lateinit var spPriority: Spinner

    private lateinit var btnSubmit: Button
    private lateinit var btnView: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_complaint)

        // Firebase
        db = FirebaseFirestore.getInstance()

        // Bind Views
        etName = findViewById(R.id.etName)
        etRoll = findViewById(R.id.etRoll)
        etTitle = findViewById(R.id.etTitle)
        etDesc = findViewById(R.id.etDesc)

        spCategory = findViewById(R.id.spCategory)
        spPriority = findViewById(R.id.spPriority)

        btnSubmit = findViewById(R.id.btnSubmit)
        btnView = findViewById(R.id.btnViewComplaints)

        // Spinner Data
        val categories = arrayOf(
            "IT", "Library", "Transport", "Hostel",
            "Accounts", "Examination", "Cafeteria", "Administration"
        )

        val priorities = arrayOf(
            "Low", "Medium", "High", "Urgent"
        )

        // Category Spinner
        spCategory.adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            categories
        )

        // Priority Spinner
        spPriority.adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            priorities
        )

        // Submit button
        btnSubmit.setOnClickListener {
            saveComplaint()
        }

        // View complaints button
        btnView.setOnClickListener {
            startActivity(
                Intent(this, ComplaintDetailActivity::class.java)
            )
        }
    }

    private fun saveComplaint() {

        val name = etName.text.toString().trim()
        val roll = etRoll.text.toString().trim()
        val title = etTitle.text.toString().trim()
        val desc = etDesc.text.toString().trim()

        val category = spCategory.selectedItem.toString()
        val priority = spPriority.selectedItem.toString()

        // Validation
        if (name.isEmpty() || roll.isEmpty() || title.isEmpty() || desc.isEmpty()) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
            return
        }

        val id = db.collection("complaints").document().id

        val complaint = Complaint(
            id = id,
            studentName = name,
            rollNumber = roll,
            complaintTitle = title,
            category = category,
            priority = priority,
            description = desc,
            status = "Pending"
        )

        db.collection("complaints")
            .document(id)
            .set(complaint)
            .addOnSuccessListener {
                Toast.makeText(this, "Complaint Submitted", Toast.LENGTH_SHORT).show()
                clearFields()
                finish()
            }
            .addOnFailureListener {
                Toast.makeText(this, "Failed: ${it.message}", Toast.LENGTH_LONG).show()
            }
    }

    private fun clearFields() {
        etName.text.clear()
        etRoll.text.clear()
        etTitle.text.clear()
        etDesc.text.clear()

        spCategory.setSelection(0)
        spPriority.setSelection(0)
    }
}