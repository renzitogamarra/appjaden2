package com.jaden.appjaden.ui

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.jaden.appjaden.data.AppDatabase
import com.jaden.appjaden.data.Mascota
import com.jaden.appjaden.databinding.ActivityRegistroBinding
import kotlinx.coroutines.launch

class RegistroActivity : AppCompatActivity() {

    private lateinit var binding: ActivityRegistroBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityRegistroBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnGuardar.setOnClickListener { guardarMascota() }
        binding.btnIngresar.setOnClickListener {
            startActivity(Intent(this, HomeActivity::class.java))
        }
    }

    private fun guardarMascota() {
        val codigo = binding.etCodigo.text.toString().trim()
        val nombre = binding.etNombre.text.toString().trim()
        val tipo = binding.etTipo.text.toString().trim()
        val edadTxt = binding.etEdad.text.toString().trim()

        binding.tilCodigo.error = null
        binding.tilNombre.error = null
        binding.tilTipo.error = null
        binding.tilEdad.error = null

        var valido = true
        if (codigo.isEmpty()) {
            binding.tilCodigo.error = "Campo obligatorio"; valido = false
        }
        if (nombre.isEmpty()) {
            binding.tilNombre.error = "Campo obligatorio"; valido = false
        }
        if (tipo.isEmpty()) {
            binding.tilTipo.error = "Campo obligatorio"; valido = false
        }
        val edad = edadTxt.toIntOrNull()
        if (edadTxt.isEmpty()) {
            binding.tilEdad.error = "Campo obligatorio"; valido = false
        } else if (edad == null || edad <= 0) {
            binding.tilEdad.error = "La edad debe ser mayor a 0"; valido = false
        }
        if (!valido || edad == null) return

        lifecycleScope.launch {
            val dao = AppDatabase.getInstance(applicationContext).mascotaDao()

            if (dao.existeCodigo(codigo) > 0) {
                binding.tilCodigo.error = "El código ya existe"
                return@launch
            }

            dao.insertar(Mascota(codigo, nombre, tipo, edad))
            Toast.makeText(this@RegistroActivity, "Mascota guardada", Toast.LENGTH_SHORT).show()
            limpiarFormulario()
        }
    }

    private fun limpiarFormulario() {
        binding.etCodigo.text?.clear()
        binding.etNombre.text?.clear()
        binding.etTipo.text?.clear()
        binding.etEdad.text?.clear()
        binding.etCodigo.requestFocus()
    }
}
