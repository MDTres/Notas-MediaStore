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
            val v = ContentValues().apply {         //Aqui le damos las propiedades del archivo y donde queremos que se guarde
                put(MediaStore.MediaColumns.DISPLAY_NAME, "${etT.text}.txt")
                put(MediaStore.MediaColumns.RELATIVE_PATH, "Documents/")
            }

            // Esto lo que hace es registrar el archivo en el índice del sistema y obtiene su dirección (URI) para poder escribir en él.
            val uri = contentResolver.insert(MediaStore.Files.getContentUri("external"), v)


            //Si se crea correctamente procedemos a escribir en el
            uri?.let {
                contentResolver.openOutputStream(it)?.use { out ->         // Aqui abrimos el fichero para escribir y el use es para que se cierre solo al acabar
                    out.write(etC.text.toString().toByteArray())   //Esto pasa el texto a Bytes para poder escribirlo en el fichero
                }
                Toast.makeText(this, "Guardado en Documentos", Toast.LENGTH_SHORT).show()

                // Limpia lo escrito
                etT.text.clear()
                etC.text.clear()
            }
        }
    }
}