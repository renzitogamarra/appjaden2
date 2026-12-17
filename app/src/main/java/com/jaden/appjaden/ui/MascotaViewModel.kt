package com.jaden.appjaden.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import com.jaden.appjaden.data.AppDatabase
import com.jaden.appjaden.data.Mascota

class MascotaViewModel(application: Application) : AndroidViewModel(application) {

    val mascotas: LiveData<List<Mascota>> =
        AppDatabase.getInstance(application).mascotaDao().obtenerTodas()
}
