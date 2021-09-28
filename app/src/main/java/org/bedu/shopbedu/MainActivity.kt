package org.bedu.shopbedu

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.text.method.HideReturnsTransformationMethod
import android.text.method.PasswordTransformationMethod
import android.widget.*


class MainActivity : AppCompatActivity() {


    val user  = "JuanCarlos@gmail.com"
    val pass  = "HolaBedu"
    private lateinit var inputEmail: TextView      //Campo para correo electrónico de Usuario
    private lateinit var inputPassword: TextView   //Campo para Contraseña de Usuario
    private lateinit var btnLogin : Button         //Boton para ingreso de Usuario
    private lateinit var linkRegistro: TextView     //Link que conduce a Activity Registro
    private lateinit var passwVisibility: ImageView //Imagen que permite cambiar la visibilidad de la Contraseña
    private var passwMode : Boolean = false         //Bandera que indica si la Contraseña se encuentra Visible o no
    private lateinit var shoppingBag: ImageView     //Imagen que permite cambiar la visibilidad de la Contraseña


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)


        //Obtenemos los diferentes elementos desde el layout
        inputEmail = findViewById(R.id.inputEmail)
        inputEmail.text = intent.getStringExtra(USER_EMAIL) //Si el usuario relleno el registro, se conserva la informacion de su correo
        inputPassword = findViewById(R.id.inputPassword)
        btnLogin = findViewById(R.id.btnLogin)
        linkRegistro = findViewById(R.id.linkRegistro)
        passwVisibility = findViewById(R.id.passwordEye)
        shoppingBag = findViewById(R.id.img_shoppingBag)

        //Listener que permite acceder al Activity Registro para nuevos usuarios
        linkRegistro.setOnClickListener {
            val intent2 = Intent(this, Registro::class.java)
            startActivity(intent2)
        }

        //Listener que permite al usuario ingresar a la tienda
        btnLogin.setOnClickListener {
            if(inputEmail.text.isNotEmpty() &&  inputEmail.text.toString() == user){
                if (inputPassword.text.isNotEmpty() && inputPassword.text.toString() == pass) {
                        val intent = Intent(this, MenuPrincipal::class.java)
                        startActivity(intent)
                }else Toast.makeText(applicationContext, R.string.missingInput, Toast.LENGTH_LONG).show()
            }else Toast.makeText(applicationContext, R.string.missingInput, Toast.LENGTH_LONG).show()
        }

        shoppingBag.setOnClickListener {
            Toast.makeText(applicationContext, "Cambar Tema", Toast.LENGTH_LONG).show()
        }

        //Listener que permite variar la Visibilidad de la Contraseña ingresada
        passwVisibility.setOnClickListener {
            if(passwMode==false){
                passwVisibility.setImageResource(R.drawable.eye_closed)
                inputPassword.transformationMethod = HideReturnsTransformationMethod.getInstance()
                passwMode = true
            }
            else if (passwMode==true){
                passwVisibility.setImageResource(R.drawable.eye_open)
                inputPassword.transformationMethod = PasswordTransformationMethod.getInstance()
                passwMode = false
            }
        }
    }
}

