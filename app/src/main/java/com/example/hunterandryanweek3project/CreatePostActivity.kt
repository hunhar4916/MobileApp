package com.example.hunterandryanweek3project

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class CreatePostActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_create_post)

        supportActionBar?.title = "Create Post"
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        val spinnerCategory = findViewById<Spinner>(R.id.spinnerCategory)
        val etPostTitle     = findViewById<EditText>(R.id.etPostTitle)
        val etPostDetails   = findViewById<EditText>(R.id.etPostDetails)
        val btnSubmitPost   = findViewById<Button>(R.id.btnSubmitPost)

        val categories = listOf("Select a category…", "Events", "Free Items", "Lost & Found", "Help Requests")
        val spinnerAdapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, categories)
        spinnerAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerCategory.adapter = spinnerAdapter

        btnSubmitPost.setOnClickListener {
            val title    = etPostTitle.text.toString().trim()
            val details  = etPostDetails.text.toString().trim()
            val category = spinnerCategory.selectedItem.toString()

            if (title.isEmpty()) {
                etPostTitle.error = getString(R.string.error_empty_title); return@setOnClickListener
            }
            if (category == "Select a category…") {
                Toast.makeText(this, getString(R.string.error_no_category), Toast.LENGTH_SHORT).show(); return@setOnClickListener
            }

            UserSession.addPost(title, details, category)
            Toast.makeText(this, getString(R.string.post_success), Toast.LENGTH_SHORT).show()
            finish()
        }
    }

    override fun onSupportNavigateUp(): Boolean { finish(); return true }
}