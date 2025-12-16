package com.turingalan.examen.data.local

import androidx.room.Database
import androidx.room.InvalidationTracker
import androidx.room.RoomDatabase


@Database (entities = [BookEntity::class], version = 1, exportSchema = false)
abstract class BookDataBase: RoomDatabase() {

    abstract fun getBookDao(): BookDao


}