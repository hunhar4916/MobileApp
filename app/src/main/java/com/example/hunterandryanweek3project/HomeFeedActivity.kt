package com.example.hunterandryanweek3project

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.chip.Chip
import com.google.android.material.chip.ChipGroup

class HomeFeedActivity : AppCompatActivity() {

    private lateinit var adapter: PostAdapter
    private var selectedCategory = "All"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home_feed)

        if (UserSession.currentUserEmail == null) {
            startActivity(Intent(this, LoginActivity::class.java)); finish(); return
        }

        supportActionBar?.title = "Community Board"

        val rvFeed        = findViewById<RecyclerView>(R.id.rvFeed)
        val tvEmpty       = findViewById<TextView>(R.id.tvEmpty)
        val btnCreatePost = findViewById<Button>(R.id.btnCreatePost)
        val chipGroup     = findViewById<ChipGroup>(R.id.chipGroup)

        adapter = PostAdapter(this, emptyList()) { post ->
            val intent = Intent(this, PostDetailsActivity::class.java)
            intent.putExtra("POST_ID", post.id)
            startActivity(intent)
        }
        rvFeed.layoutManager = LinearLayoutManager(this)
        rvFeed.adapter = adapter

        chipGroup.setOnCheckedStateChangeListener { group, checkedIds ->
            selectedCategory = if (checkedIds.isNotEmpty())
                group.findViewById<Chip>(checkedIds[0])?.text?.toString() ?: "All"
            else "All"
            refreshFeed(rvFeed, tvEmpty)
        }

        btnCreatePost.setOnClickListener {
            startActivity(Intent(this, CreatePostActivity::class.java))
        }

        refreshFeed(rvFeed, tvEmpty)
    }

    override fun onResume() {
        super.onResume()
        val rvFeed  = findViewById<RecyclerView>(R.id.rvFeed)
        val tvEmpty = findViewById<TextView>(R.id.tvEmpty)
        refreshFeed(rvFeed, tvEmpty)
    }

    private fun refreshFeed(rv: RecyclerView, tvEmpty: TextView) {
        val posts = if (selectedCategory == "All") UserSession.getAllPosts()
        else UserSession.getPostsByCategory(selectedCategory)
        adapter.updatePosts(posts)
        tvEmpty.visibility = if (posts.isEmpty()) View.VISIBLE else View.GONE
        rv.visibility      = if (posts.isEmpty()) View.GONE    else View.VISIBLE
    }

    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menuInflater.inflate(R.menu.menu_home, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.action_profile -> { startActivity(Intent(this, ProfileActivity::class.java)); true }
            R.id.action_logout  -> {
                UserSession.logout()
                val i = Intent(this, LoginActivity::class.java)
                i.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                startActivity(i); finish(); true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }
}