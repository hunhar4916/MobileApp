package com.example.hunterandryanweek3project

import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class PostDetailsActivity : AppCompatActivity() {

    private var postId = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_post_details)

        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        postId = intent.getIntExtra("POST_ID", -1)
        renderPost()

        val etComment     = findViewById<EditText>(R.id.etComment)
        val btnSendComment = findViewById<Button>(R.id.btnSendComment)
        val btnLike       = findViewById<Button>(R.id.btnLike)

        btnLike.setOnClickListener {
            UserSession.likePost(postId)
            renderPost()
            Toast.makeText(this, getString(R.string.liked), Toast.LENGTH_SHORT).show()
        }

        btnSendComment.setOnClickListener {
            val text = etComment.text.toString().trim()
            if (text.isEmpty()) {
                Toast.makeText(this, getString(R.string.error_empty_comment), Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            UserSession.addComment(postId, text)
            etComment.setText("")
            renderPost()
        }
    }

    private fun renderPost() {
        val post = UserSession.getPostById(postId) ?: return

        supportActionBar?.title = post.category

        findViewById<TextView>(R.id.tvDetailCategory).text = post.category
        findViewById<TextView>(R.id.tvDetailTitle).text    = post.title
        findViewById<TextView>(R.id.tvDetailAuthor).text   = "Posted by ${post.authorName}"
        findViewById<TextView>(R.id.tvDetailBody).text     = post.details
        findViewById<TextView>(R.id.tvLikeCount).text      = "${post.likes} likes"

        val llComments  = findViewById<LinearLayout>(R.id.llComments)
        val tvNoComments = findViewById<TextView>(R.id.tvNoComments)
        llComments.removeAllViews()

        if (post.comments.isEmpty()) {
            tvNoComments.visibility = View.VISIBLE
        } else {
            tvNoComments.visibility = View.GONE
            for (comment in post.comments) {
                val tv = TextView(this)
                tv.text = "• ${comment.authorName}: ${comment.text}"
                tv.textSize = 14f
                tv.setPadding(0, 8, 0, 8)
                llComments.addView(tv)
            }
        }
    }

    override fun onSupportNavigateUp(): Boolean { finish(); return true }
}