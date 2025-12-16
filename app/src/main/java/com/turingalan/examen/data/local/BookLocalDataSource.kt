package com.turingalan.examen.data.local

import com.turingalan.examen.data.BookDataSource
import com.turingalan.examen.data.model.Book
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext
import javax.inject.Inject

class BookLocalDataSource @Inject constructor(
    private val scope: CoroutineScope,
    private val bookDao: BookDao
): BookDataSource{

    override suspend fun addAll(bookList: List<Book>) {
        bookList.forEach { book ->
            val entity = book.toEntity()

            withContext(Dispatchers.IO){
                bookDao.insert(entity)
            }
        }
    }

    override fun observe(): Flow<Result<List<Book>>> {
        val databaseFlow = bookDao.observeAll()

        return databaseFlow.map { entities ->
            Result.success(entities.toModel())
        }
    }

    override suspend fun readAll(): Result<List<Book>> {
        val result = Result.success(bookDao.getAll().toModel())
        return result
    }

    override suspend fun readOne(id: String): Result<Book> {
        val entity = bookDao.readBookByTitle(id)

        return if(entity == null){
            Result.failure(BookNotFoundException())
        }
        else
            Result.success(entity.toModel())

    }

    override suspend fun insert(book: Book) {
        TODO("Not yet implemented")
    }

    override suspend fun delete(id: String) {
        TODO("Not yet implemented")
    }


}