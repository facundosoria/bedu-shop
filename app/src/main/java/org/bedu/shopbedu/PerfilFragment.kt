package org.bedu.shopbedu

import android.content.Context
import android.content.SharedPreferences
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.textfield.TextInputLayout
import com.squareup.picasso.Picasso
import kotlinx.android.synthetic.main.list_fragment.*
import kotlinx.android.synthetic.main.perfil_fragment.*
import org.json.JSONObject

class PerfilFragment: Fragment(), RecyclerAdapterElementos.OnElementosClickListener {


    lateinit var preferences: SharedPreferences


    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? =
        inflater.inflate(R.layout.perfil_fragment, container, false)
        override fun onActivityCreated(savedInstanceState: Bundle?) {
        super.onActivityCreated(savedInstanceState)
    }
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setUpRecyclerView()



        val perfil_img = view.findViewById(R.id.perfil_img) as ImageView
        val usuario = view.findViewById(R.id.usuario) as TextView
        val email = view.findViewById(R.id.email) as TextView
        setJsonData()
    }

    private fun setUpRecyclerView(){
        val recycler = view?.findViewById(R.id.recyclerElementos) as RecyclerView
        //HARD CODING PAPU
        recycler.adapter = RecyclerAdapterElementos(requireActivity(),listOf(
            Elemento(R.drawable.location, "Mis direcciones"),
            Elemento(R.drawable.card, "Metodo de pago"),
            Elemento(R.drawable.timer, "Pedidos"),
            Elemento(R.drawable.notifications, "Notificaciones"),
            Elemento(R.drawable.padlock_black, "Cambiar Contraseña"),
        ),this)
    }

    override fun onItemClick(elementos: Elemento) {
        Toast.makeText(context, elementos.text, Toast.LENGTH_LONG).show()
    }

    fun setJsonData(){
        preferences =  requireActivity().getSharedPreferences(LoginFragment.PREFS_NAME, Context.MODE_PRIVATE)
        val body = preferences.getString(LoginFragment.JSON,"")

        val json = JSONObject(body)

        Picasso.get().load(json.getString("avatar")).into(perfil_img)
        usuario.text = json.getString("first_name") + " " + json.getString("last_name")
        email.text = json.getString("email")




    }




}