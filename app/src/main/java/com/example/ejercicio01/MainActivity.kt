package com.example.ejercicio01

import android.content.ContentValues
import android.os.Bundle
import android.provider.MediaStore
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etT = findViewById<EditText>(R.id.etTitulo)
        val etC = findViewById<EditText>(R.id.etContenido)

        findViewById<Button>(R.id.btnGuardar).setOnClickListener {
            val v = ContentValues().apply {
                put(MediaStore.MediaColumns.DISPLAY_NAME, "${etT.text}.txt")
                put(MediaStore.MediaColumns.RELATIVE_PATH, "Documents/")
            }

            val uri = contentResolver.insert(MediaStore.Files.getContentUri("external"), v)

            uri?.let {
                contentResolver.openOutputStream(it)?.use { out ->
                    out.write(etC.text.toString().toByteArray())
                }
                Toast.makeText(this, "Guardado en Documentos", Toast.LENGTH_SHORT).show()

                etT.text.clear()
                etC.text.clear()
            }
        }
    }
}