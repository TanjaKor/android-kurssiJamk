package com.example.mycompanyapp.model

//Json on oliomuodossa, joten ratkaistiin näin
data class NewsResponse(
    val posts: List<NewsData>
)

data class NewsData(
    val id: String,
    val title: String,
    val body: String,
    val tags: List<String>,
    val views: Int,
)