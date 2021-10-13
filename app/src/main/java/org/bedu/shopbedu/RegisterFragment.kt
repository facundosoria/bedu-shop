package org.bedu.shopbedu

import android.content.Context
import android.content.SharedPreferences
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.google.android.gms.common.SignInButton
import com.google.android.material.textfield.TextInputLayout
import kotlinx.android.synthetic.main.register_fragment.view.*

const val USER_EMAIL = "org.bedu.activities.USER_EMAIL"

class RegisterFragment : Fragment() {

    private lateinit var textNombre : TextInputLayout
    private lateinit var textCorreo : TextInputLayout
    private lateinit var textTelefono : TextInputLayout
    private lateinit var textConstraseña : TextInputLayout
    private lateinit var buttonRegistro : Button
    private lateinit var buttonGoogle: SignInButton
    lateinit var preferences: SharedPreferences

    val aviso_faltaInput = "Por favor ingrese datos válidos"
    val duration = Toast.LENGTH_LONG

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        //Inflamos el fragmento
        return inflater.inflate(R.layout.register_fragment, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        textNombre = view.findViewById(R.id.nombre)
        textCorreo = view.findViewById(R.id.correo)
        textTelefono = view.findViewById(R.id.telefono)
        textConstraseña = view.findViewById(R.id.contraseña)
        buttonGoogle = view.findViewById(R.id.btnGoogle)
        buttonRegistro = view.findViewById(R.id.btn_iniciarSesion)

        preferences =  requireActivity().getSharedPreferences(LoginFragment.PREFS_NAME, Context.MODE_PRIVATE)

        buttonRegistro.setOnClickListener {
            if(textNombre.editText?.text.toString().isNotEmpty() && textCorreo.editText?.text.toString().isNotEmpty() && textTelefono.editText?.text.toString().isNotEmpty() &&  textConstraseña.editText?.text.toString().isNotEmpty()) {
                findNavController().navigate(R.id.action_register_to_loginFragment)
            } else Toast.makeText(context, aviso_faltaInput, duration).show()
        }
        buttonGoogle.setOnClickListener {
            preferences.edit()
                .putBoolean(LoginFragment.IS_LOGGED,true)
                .apply()
            findNavController().navigate(R.id.MenuPrincipal, null)
        }
    }
}