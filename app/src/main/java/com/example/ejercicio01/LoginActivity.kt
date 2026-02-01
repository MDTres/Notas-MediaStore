package com.example.ejercicio01

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.gms.auth.api.signin.GoogleSignIn
import com.google.android.gms.auth.api.signin.GoogleSignInOptions
import com.google.android.gms.common.api.ApiException
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.GoogleAuthProvider

class LoginActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        val btnLogin = findViewById<Button>(R.id.btnLoginGoogle)
        val auth = FirebaseAuth.getInstance()

        val gso = GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN)
            .requestIdToken("219509318258-adh6rm6m1te67nvkdgsts5g273324hij.apps.googleusercontent.com") // <--- PEGA TU ID AQUÍ
            .requestEmail()
            .build()

        val googleSignInClient = GoogleSignIn.getClient(this, gso)

        btnLogin.setOnClickListener {
            startActivityForResult(googleSignInClient.signInIntent, 9001)
        }
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)

        // El 9001 es el código que identifica que venimos de pulsar el botón de Google
        if (requestCode == 9001) {
            val task = GoogleSignIn.getSignedInAccountFromIntent(data)
            try {
                // Aquí es donde la app intenta recibir los datos de tu cuenta de Google
                val account = task.getResult(ApiException::class.java)!!

                val credential = GoogleAuthProvider.getCredential(account.idToken, null)
                FirebaseAuth.getInstance().signInWithCredential(credential).addOnCompleteListener {
                    if (it.isSuccessful) {
                        // Si todo va bien, vamos a las notas
                        startActivity(Intent(this, MainActivity::class.java))
                        finish()
                    }
                }
            } catch (e: ApiException) {
                // CAMBIO AQUÍ: Ahora el Toast te dirá el número de error exacto
                // Probablemente verás un "10" o un "12500"
                Toast.makeText(this, "Error código: ${e.statusCode}", Toast.LENGTH_LONG).show()
                Log.e("GOOGLE_ERROR", "Error detallado: ${e.message}")
            }
        }
    }

}