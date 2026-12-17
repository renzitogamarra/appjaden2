package com.jaden.appjaden.data

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface MascotaDao {

    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insertar(mascota: Mascota)

    @Query("SELECT COUNT(*) FROM ${Constants.TABLE_NAME} WHERE codigo = :codigo")
    suspend fun existeCodigo(codigo: String): Int

    @Query("SELECT * FROM ${Constants.TABLE_NAME} ORDER BY nombre ASC")
    fun obtenerTodas(): LiveData<List<Mascota>>
}
