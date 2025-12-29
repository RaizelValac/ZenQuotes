package com.example.zenquotes.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.google.gson.annotations.SerializedName


@Entity(tableName = "quotes")
data class Quotes(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    @SerializedName("q")
    val quote: String,
    @SerializedName("a")
    val author: String,
)
