package com.turingalan.examen.data.remote.model

data class BookListRemote(
    val docs: List<BookItemRemote>
)

data class BookItemRemote(
    val title: String,
    val author_name: List<String>,
    val first_publish_year: Int,
    val key: String,

)