package com.example.zenquotes.data

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.zenquotes.model.QuoteDao
import com.example.zenquotes.model.Quotes


@Database(entities = [Quotes::class], version = 1, exportSchema = false)
abstract class QuotesDatabase: RoomDatabase() {
    abstract fun quoteDao(): QuoteDao
}


