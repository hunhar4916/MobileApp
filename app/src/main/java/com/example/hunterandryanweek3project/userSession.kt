package com.example.hunterandryanweek3project

object UserSession {

    data class User(
        val email: String,
        val password: String,
        var displayName: String,
        var buildingCode: String
    )

    data class Post(
        val id: Int,
        val authorEmail: String,
        val authorName: String,
        var title: String,
        var details: String,
        var category: String,
        val timestamp: Long = System.currentTimeMillis(),
        var likes: Int = 0,
        val comments: MutableList<Comment> = mutableListOf()
    )

    data class Comment(
        val authorName: String,
        val text: String,
        val timestamp: Long = System.currentTimeMillis()
    )

    private val users = mutableListOf(
        User("demo@neighborboard.com", "password123", "Demo Resident", "BLDG-A")
    )

    private val posts = mutableListOf(
        Post(1, "demo@neighborboard.com", "Demo Resident",
            "Community BBQ – Saturday!", "Everyone welcome on the rooftop at 4pm. Bring a dish!", "Events"),
        Post(2, "demo@neighborboard.com", "Demo Resident",
            "Free couch – first come first served", "Moving out next week. Beige 3-seat sofa, good condition.", "Free Items"),
        Post(3, "demo@neighborboard.com", "Demo Resident",
            "Lost: black lab named Biscuit", "Last seen near the east stairwell Thursday evening. Red collar.", "Lost & Found")
    )

    private var nextPostId = 4

    var currentUserEmail: String? = null

    val currentUser: User?
        get() = users.find { it.email == currentUserEmail }

    fun login(email: String, password: String): Boolean {
        val user = users.find { it.email.equals(email, ignoreCase = true) && it.password == password }
        return if (user != null) { currentUserEmail = user.email; true } else false
    }

    fun register(email: String, password: String, displayName: String, buildingCode: String): Boolean {
        if (users.any { it.email.equals(email, ignoreCase = true) }) return false
        users.add(User(email, password, displayName, buildingCode))
        currentUserEmail = email
        return true
    }

    fun logout() { currentUserEmail = null }

    fun getAllPosts(): List<Post> = posts.sortedByDescending { it.timestamp }

    fun getPostsByCategory(category: String): List<Post> =
        posts.filter { it.category == category }.sortedByDescending { it.timestamp }

    fun getPostsByUser(email: String): List<Post> =
        posts.filter { it.authorEmail == email }.sortedByDescending { it.timestamp }

    fun getPostById(id: Int): Post? = posts.find { it.id == id }

    fun addPost(title: String, details: String, category: String): Post {
        val user = currentUser ?: throw IllegalStateException("No user logged in")
        val post = Post(nextPostId++, user.email, user.displayName, title, details, category)
        posts.add(post)
        return post
    }

    fun likePost(postId: Int) {
        getPostById(postId)?.let { it.likes++ }
    }

    fun addComment(postId: Int, text: String) {
        val user = currentUser ?: return
        getPostById(postId)?.comments?.add(Comment(user.displayName, text))
    }

    fun updateProfile(displayName: String, buildingCode: String) {
        currentUser?.let { it.displayName = displayName; it.buildingCode = buildingCode }
    }
}