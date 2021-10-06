package org.bedu.shopbedu
import android.os.Bundle
import android.text.method.HideReturnsTransformationMethod
import android.text.method.PasswordTransformationMethod
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.*
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController



class LoginFragment : Fragment() {

    val user  = "JuanCarlos@gmail.com"
    val pass  = "HolaBedu"




    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        setHasOptionsMenu(true)
        return inflater.inflate(R.layout.login_fragment, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        //variables tratar de cambiar declaracion!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!
        val linkRegistro = view.findViewById<TextView>(R.id.linkRegister)
        val btnLogin = view.findViewById<Button>(R.id.btnLogin)
        val inputEmail = view.findViewById<EditText>(R.id.inputEmail)
        val inputPassword = view.findViewById<EditText>(R.id.inputPassword)
        var passwMode  = false
        val shoppingBag= view.findViewById<ImageView>(R.id.img_shoppingBag)
        val passwVisibility= view.findViewById<ImageView>(R.id.passwordEye)


        //Click listener to open the register fragment by passing the action id
        //to the navController
        linkRegistro.setOnClickListener {
            findNavController().navigate(R.id.register, null)

        }
        btnLogin.setOnClickListener {
            if(inputEmail.text.isNotEmpty() ){ //&& inputEmail.text.toString() == user
                if (inputPassword.text.isNotEmpty()) { //&& inputPassword.text.toString() == pass
                    findNavController().navigate(R.id.MenuPrincipal, null)
                }else Toast.makeText(context, R.string.missingInput, Toast.LENGTH_LONG).show()
            }else Toast.makeText(context, R.string.missingInput, Toast.LENGTH_LONG).show()
        }


        //Click Listener first data input is validated and then if every
        //field is full it goes to HomeActivity
        shoppingBag.setOnClickListener {
            Toast.makeText(context, "Cambar Tema", Toast.LENGTH_LONG).show()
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