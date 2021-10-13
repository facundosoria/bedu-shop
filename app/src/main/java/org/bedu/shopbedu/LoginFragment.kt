package org.bedu.shopbedu


import android.content.Context
import android.content.SharedPreferences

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
import kotlinx.android.synthetic.main.perfil_fragment.*
import okhttp3.FormBody
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody
import org.json.JSONObject
import org.json.JSONArray





class LoginFragment : Fragment() {

    private val Url = "https://reqres.in/api/login/"
    private  val Url2 = "https://reqres.in/api/users/"

    companion object {
        val JSON = "JSON"
        val PREFS_NAME = "org.bedu.login"
        val IS_LOGGED = "is_logged"
    }
     lateinit var preferences: SharedPreferences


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
        val shoppingBag = view.findViewById<ImageView>(R.id.img_shoppingBag)

        preferences =  requireActivity().getSharedPreferences( PREFS_NAME, Context.MODE_PRIVATE) // lo google y salio con requireActivity() porque? no lo sabremos nunca
        // Necesitaba un contexto porque el fragment no tiene contexto el activity si

        //Click listener to open the register fragment by passing the action id
        //to the navController
        linkRegistro.setOnClickListener {
            findNavController().navigate(R.id.action_loginFragment_to_register)
        }

        btnLogin.setOnClickListener {
            if (inputEmail.editText?.text.toString().isNotEmpty() && inputPassword.editText?.text.toString().isNotEmpty()) {
                Thread {
                    if (LoginCheck(inputEmail.editText?.text.toString(), inputPassword.editText?.text.toString())) {
                        goToLogged()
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

        shoppingBag.setOnClickListener {
            Toast.makeText(context, "Cambar Tema", Toast.LENGTH_LONG).show()
        }
    }

    override fun onStart() {
        super.onStart()
        if (isLogged()) {
            goToLogged()
        }
    }

    fun goToLogged(){
        findNavController().navigate(R.id.MenuPrincipal, null)
    }

    fun isLogged(): Boolean{
        return preferences.getBoolean(IS_LOGGED, false)
    }


    private fun LoginCheck(Email: String, Password: String): Boolean {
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
                preferences.edit()
                    .putBoolean(IS_LOGGED, false)
                    .apply()

            } else if (json.getString("token") == "QpwL5tke4Pnpja7X4") {
                getUserId(Email)
            }
        } catch (e: Error){
            Log.e("Error",e.toString())
        }
        return isLogged()
    }

    fun getUserId(Email: String){
        val client = OkHttpClient()

        val request = Request.Builder()
            .url(Url2)
            .build()

        try {
            val response = client.newCall(request).execute()
            val body = response.body?.string()

            Log.d("Response: ", body.toString())
            val json = JSONObject(body)

            for (i in 0 until json.getJSONArray("data").length()){
                if (json.getJSONArray("data").getJSONObject(i).getString("email") == Email) {
                    preferences.edit()
                        .putString(JSON,json.getJSONArray("data").getJSONObject(i).toString())
                        .putBoolean(IS_LOGGED,true)
                        .apply()
                }
            }
        } catch (e: Error){
            Log.e("Error",e.toString())
        }

    }
}