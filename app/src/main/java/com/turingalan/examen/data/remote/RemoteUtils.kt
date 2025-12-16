package com.turingalan.examen.data.remote

import com.turingalan.examen.data.BookDataSource
import com.turingalan.examen.data.model.Book
import com.turingalan.examen.data.remote.model.BookItemRemote
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

/**
 * Utilidades para ob
 */

class BookRemoteDataSource @Inject constructor(
    private val api: BookApi
): BookDataSource{
    override suspend fun addAll(bookList: List<Book>) {
    }

    override fun observe(): Flow<Result<List<Book>>> {
        return flow{
            emit(Result.success(listOf()))
            val result = readAll()
            emit(result)
        }
    }

    override suspend fun readAll(): Result<List<Book>> {
        return try {
            val response = api.getbook()
            val bookList = response.docs.map { books ->
                Book(
                    id = books.key,
                    title = books.title,
                    authors = books.author_name,
                    publicationYear = books.first_publish_year
                )
            }
            Result.success(bookList)
        } catch (e: Exception) {
            return Result.failure(e)
        }
    }

    override suspend fun readOne(id: String): Result<Book> {
        TODO("Not yet implemented")
    }


    override suspend fun insert(book: Book) {
        TODO("Not yet implemented")
    }

    override suspend fun delete(id: String) {
        TODO("Not yet implemented")
    }

}

fun createQuery(search:String) = "title:$search"

fun getWorkId(key:String) = key.removePrefix("/works/")

fun BookItemRemote.toExternal(): Book{
    return Book(
        id = this.key,
        title = this.title,
        authors = this.author_name,
        publicationYear = this.first_publish_year,

    )
}