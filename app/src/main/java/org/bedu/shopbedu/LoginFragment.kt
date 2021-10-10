package org.bedu.shopbedu
import android.annotation.SuppressLint
import android.content.Context
import android.graphics.Color
import android.os.Bundle
import android.text.method.HideReturnsTransformationMethod
import android.text.method.PasswordTransformationMethod
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.*
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.google.android.material.snackbar.Snackbar
import okhttp3.FormBody
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody
import org.json.JSONObject
import java.net.URL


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

    @SuppressLint("ResourceAsColor")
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
            if(inputEmail.text.isNotEmpty() && inputPassword.text.isNotEmpty() ){ //&& inputEmail.text.toString() == user
                if(inputEmail.text.toString() == "123") {
                    //verifico que el mail sea correcto
                    findNavController().navigate(R.id.MenuPrincipal, null)

                }else{
                    Snackbar.make(view.findViewById(R.id.loginLayout),R.string.wrongUser,Snackbar.LENGTH_LONG)
                        .setAction(R.string.understood,View.OnClickListener {
                            // executed when DISMISS is clicked
                            System.out.println("Snackbar Set Action - OnClick.")
                        })
                        .setActionTextColor(Color.parseColor("#F03C15"))
                        .show()
                }

                }else Snackbar.make(view.findViewById(R.id.loginLayout),R.string.missingInput,Snackbar.LENGTH_LONG)
                              .setAction(R.string.understood,View.OnClickListener {
                                  // executed when DISMISS is clicked
                                  System.out.println("Snackbar Set Action - OnClick.")
                              })
                              .setActionTextColor(Color.parseColor("#F03C15"))
                              .show()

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