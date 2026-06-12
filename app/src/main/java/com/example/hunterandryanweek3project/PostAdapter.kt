package com.example.hunterandryanweek3project

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class PostAdapter(
    private val context: Context,
    private var posts: List<UserSession.Post>,
    private val onPostClick: (UserSession.Post) -> Unit
) : RecyclerView.Adapter<PostAdapter.PostViewHolder>() {

    inner class PostViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvCategory: TextView  = itemView.findViewById(R.id.tvCategory)
        val tvTitle: TextView     = itemView.findViewById(R.id.tvTitle)
        val tvAuthor: TextView    = itemView.findViewById(R.id.tvAuthor)
        val tvTimestamp: TextView = itemView.findViewById(R.id.tvTimestamp)
        val tvLikes: TextView     = itemView.findViewById(R.id.tvLikes)
        val tvComments: TextView  = itemView.findViewById(R.id.tvComments)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PostViewHolder {
        val view = LayoutInflater.from(context).inflate(R.layout.item_post, parent, false)
        return PostViewHolder(view)
    }

    override fun onBindViewHolder(holder: PostViewHolder, position: Int) {
        val post = posts[position]
        holder.tvCategory.text  = post.category
        holder.tvTitle.text     = post.title
        holder.tvAuthor.text    = post.authorName
        holder.tvTimestamp.text = SimpleDateFormat("MMM d, h:mm a", Locale.getDefault()).format(Date(post.timestamp))
        holder.tvLikes.text     = "♥ ${post.likes}"
        holder.tvComments.text  = "💬 ${post.comments.size}"
        holder.itemView.setOnClickListener { onPostClick(post) }
    }

    override fun getItemCount(): Int = posts.size

    fun updatePosts(newPosts: List<UserSession.Post>) {
        posts = newPosts
        notifyDataSetChanged()
    }
}