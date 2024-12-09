package com.example.mycompanyapp.model

//Json on oliomuodossa, joten ratkaistiin näin
data class NewsResponse(
    val posts: List<NewsData>
)

data class NewsData(
    val id: Int,
    val title: String,
    val body: String,
    val tags: List<String>,
    val reactions: Reactions,
    val views: Int,
    val userId: Int
) {
    // Utility to ensure validity if necessary
    fun isValid(): Boolean {
        return title.isNotEmpty() && body.isNotEmpty() && tags.isNotEmpty()
    }
}

// Reactions nested class
data class Reactions(
    val likes: Int,
    val dislikes: Int
)
