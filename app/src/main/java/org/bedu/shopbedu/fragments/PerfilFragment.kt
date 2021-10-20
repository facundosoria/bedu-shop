package org.bedu.shopbedu.fragments

import android.content.Context
import android.content.SharedPreferences
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.RecyclerView
import com.squareup.picasso.Picasso
import kotlinx.android.synthetic.main.perfil_fragment.*
import org.bedu.shopbedu.R
import org.bedu.shopbedu.adapters.RecyclerAdapterElementos
import org.bedu.shopbedu.models.Elemento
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
        when (elementos.text){
            "Mis direcciones"->{
                val fragment = DialogFragment()
                fragment.show(childFragmentManager , fragment.tag)

            }
            "Metodo de pago"->{
                findNavController().navigate(R.id.action_perfilFragment_to_metodoFragment)
            }
            "Pedidos"->{

            }
            "Notificaciones"->{

            }
            "Cambiar Contraseña"->{

            }

        }


    }

    fun setJsonData(){
        preferences =  requireActivity().getSharedPreferences(LoginFragment.PREFS_NAME, Context.MODE_PRIVATE)
        val body = preferences.getString(LoginFragment.JSON,"")
        val json = JSONObject(body)

        val imagenpapu = json.getString("avatar").replace("\\","/") //ES un forro y lo tuvimos que poner asi porque nos cada ves que encontraba un / agregaba \

        Picasso.get().load(imagenpapu).into(perfil_img)
        usuario.text = json.getString("first_name") + " " + json.getString("last_name")
        email.text = json.getString("email")
    }
}