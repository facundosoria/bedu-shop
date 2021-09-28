package org.bedu.shopbedu

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.gms.common.SignInButton

const val USER_EMAIL = "org.bedu.activities.USER_EMAIL"

class Registro : AppCompatActivity() {

    private lateinit var textNombre : TextView
    private lateinit var textCorreo : TextView
    private lateinit var textTelefono : TextView
    private lateinit var textConstraseña : TextView
    private lateinit var buttonRegistro : Button
    private lateinit var buttonGoogle: SignInButton

    val aviso_faltaInput = "Por favor ingrese datos válidos"
    val duration = Toast.LENGTH_LONG

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_registro)

        textNombre = findViewById(R.id.nombre)
        textCorreo = findViewById(R.id.correo)
        textTelefono = findViewById(R.id.telefono)
        textConstraseña = findViewById(R.id.contraseña)
        buttonGoogle = findViewById(R.id.btnGoogle)
        buttonRegistro = findViewById(R.id.btn_iniciarSesion)


        buttonRegistro.setOnClickListener {
            if(textNombre.text.isNotEmpty() && textCorreo.text.isNotEmpty() && textTelefono.text.isNotEmpty() &&  textConstraseña.text.isNotEmpty()) {
                val intent = Intent(this, MainActivity::class.java).apply {
                    putExtra(USER_EMAIL, textCorreo.getText().toString())
                }
                startActivity(intent)
            }else Toast.makeText(applicationContext, aviso_faltaInput, duration).show()
        }

        buttonGoogle.setOnClickListener {
            startActivity(Intent(this, MenuPrincipal::class.java))
        }
    }
}