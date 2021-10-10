package org.bedu.shopbedu


import android.graphics.Color
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.*
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.google.android.material.snackbar.Snackbar
import com.google.android.material.textfield.TextInputLayout
import okhttp3.FormBody
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody
import org.json.JSONObject


class LoginFragment : Fragment() {

    private val Url = "https://reqres.in/api/login/"
    private var Check = false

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
        val linkRegistro = view.findViewById(R.id.linkRegister) as TextView
        val btnLogin = view.findViewById(R.id.btnLogin) as Button
        val inputEmail = view.findViewById(R.id.inputEmail) as TextInputLayout
        val inputPassword = view.findViewById(R.id.inputPassword) as TextInputLayout
        //var passwMode  = false
        val shoppingBag = view.findViewById<ImageView>(R.id.img_shoppingBag)
        //val passwVisibility= view.findViewById<ImageView>(R.id.passwordEye)


        //Click listener to open the register fragment by passing the action id
        //to the navController
        linkRegistro.setOnClickListener {
            findNavController().navigate(R.id.action_loginFragment_to_register)
        }

        btnLogin.setOnClickListener {
            if (inputEmail.editText?.text.toString().isNotEmpty() && inputPassword.editText?.text.toString().isNotEmpty()) {
                Thread {
                    if (LoginCheck(inputEmail.editText?.text.toString(), inputPassword.editText?.text.toString())) {
                        findNavController().navigate(R.id.MenuPrincipal, null)
                    }else Snackbar.make(view.findViewById(R.id.loginLayout),R.string.wrongUser,Snackbar.LENGTH_LONG)
                        .setAction(R.string.understood,View.OnClickListener {
                            // executed when DISMISS is clicked
                            System.out.println("Snackbar Set Action - OnClick.")
                        })
                        .setActionTextColor(Color.parseColor("#F03C15"))
                        .show()
                }.start()
            } else Snackbar.make(view.findViewById(R.id.loginLayout),R.string.missingInput,Snackbar.LENGTH_LONG)
                .setAction(R.string.understood,View.OnClickListener {
                    // executed when DISMISS is clicked
                    System.out.println("Snackbar Set Action - OnClick.")
                })
                .setActionTextColor(Color.parseColor("#F03C15"))
                .show()
        }


        /*
        btnLogin.setOnClickListener {
            if(inputEmail.editText.toString().isNotEmpty() && inputPassword.editText.toString().isNotEmpty() ){ //&& inputEmail.text.toString() == user
                if(inputEmail.editText.toString() == "123") {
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


         */

        shoppingBag.setOnClickListener {
            Toast.makeText(context, "Cambar Tema", Toast.LENGTH_LONG).show()
        }

    }

    private fun LoginCheck(Email: String, Password: String) : Boolean {
        val client = OkHttpClient()

        val formBody: RequestBody = FormBody.Builder()
            .add("email", Email)
            .add("password", Password)
            .build()

        val request = Request.Builder()
            .url(Url)
            .post(formBody)
            .build()

        try {
            val response = client.newCall(request).execute()
            val body = response.body?.string()

            Log.d("Response: ", body.toString())
            val json = JSONObject(body)

            if (json.has("error")) {
                Check = false
            }else if (json.getString("token") == "QpwL5tke4Pnpja7X4"){
                Check = true
            }
        } catch (e: Error){
            Log.e("Error",e.toString())
        }
        return  Check
    }
}