package com.jaden.appjaden.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = Constants.TABLE_NAME)
data class Mascota(
    @PrimaryKey val codigo: String,
    val nombre: String,
    val tipo: String,
    val edad: Int
)
