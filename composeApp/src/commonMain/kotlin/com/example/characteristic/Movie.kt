package com.example.characteristic

data class Movie(
    val id : Int,
    val title: String,
    val image: String
)

val movies = (1..20).map{
    Movie(
        id= it+1,
        title = "Movie ${it}",
        image = "https://picsum.photos/200/300?random=$it"
    )
}