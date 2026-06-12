package com.example.hunterandryanweek3project

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class ProfileActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        supportActionBar?.title = "My Profile"
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        val user = UserSession.currentUser ?: run { finish(); return }

        val etName     = findViewById<EditText>(R.id.etProfileName)
        val tvEmail    = findViewById<TextView>(R.id.tvProfileEmail)
        val etBuilding = findViewById<EditText>(R.id.etProfileBuilding)
        val btnSave    = findViewById<Button>(R.id.btnSaveProfile)
        val btnLogout  = findViewById<Button>(R.id.btnLogoutProfile)
        val llMyPosts  = findViewById<LinearLayout>(R.id.llMyPosts)

        etName.setText(user.displayName)
        tvEmail.text = user.email
        etBuilding.setText(user.buildingCode)

        btnSave.setOnClickListener {
            val name     = etName.text.toString().trim()
            val building = etBuilding.text.toString().trim()
            if (name.isEmpty())     { etName.error = "Name cannot be empty"; return@setOnClickListener }
            if (building.isEmpty()) { etBuilding.error = "Building cannot be empty"; return@setOnClickListener }
            UserSession.updateProfile(name, building)
            Toast.makeText(this, getString(R.string.profile_updated), Toast.LENGTH_SHORT).show()
        }

        btnLogout.setOnClickListener {
            UserSession.logout()
            val intent = Intent(this, LoginActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
            finish()
        }

        // Show user's posts
        val myPosts = UserSession.getPostsByUser(user.email)
        if (myPosts.isEmpty()) {
            val tv = TextView(this)
            tv.text = "You haven't posted anything yet."
            tv.textSize = 14f
            tv.setTextColor(0xFF9E9E9E.toInt())
            llMyPosts.addView(tv)
        } else {
            for (post in myPosts) {
                val tv = TextView(this)
                tv.text = "• [${post.category}] ${post.title}"
                tv.textSize = 14f
                tv.setPadding(0, 6, 0, 6)
                tv.setOnClickListener {
                    val intent = Intent(this, PostDetailsActivity::class.java)
                    intent.putExtra("POST_ID", post.id)
                    startActivity(intent)
                }
                llMyPosts.addView(tv)
            }
        }
    }

    override fun onSupportNavigateUp(): Boolean { finish(); return true }
}