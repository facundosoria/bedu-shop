package org.bedu.shopbedu



import android.content.Context
import android.os.Bundle

import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.gson.Gson
import kotlinx.android.synthetic.main.fragment_list.*
import java.io.IOException
import com.google.gson.reflect.TypeToken

class ListFragment : Fragment() {

    private lateinit var mAdapter : RecyclerAdapter
    private lateinit var listener : DetailListener

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflamos el layout para este fragmento
        return inflater.inflate(R.layout.fragment_list, container, false)
    }

    override fun onAttach(context: Context) {
        super.onAttach(context)
        listener = context as DetailListener
    }

    override fun onActivityCreated(savedInstanceState: Bundle?) {
        super.onActivityCreated(savedInstanceState)
        setUpRecyclerView()
    }



    // Configuramos lo necesario para desplegar el RecyclerView
    private fun setUpRecyclerView(){
        recyclerProducts.setHasFixedSize(true)
        recyclerProducts.layoutManager = LinearLayoutManager(activity)
        // Seteamos el adapter
        mAdapter = RecyclerAdapter( requireActivity(), getProducts(), listener)
        //Realizamos una asignación del Adapter al RecyclerView
        recyclerProducts.adapter = mAdapter
    }

    private fun getJsonDataFromAsset(context: Context, fileName: String = "products.json"): String? {
        val jsonString: String
        try {
            jsonString = context.assets.open(fileName).bufferedReader().use { it.readText() }
        } catch (ioException: IOException) {
            ioException.printStackTrace()
            return null
        }
        return jsonString
    }

    private fun getProducts(): MutableList<Product> {
        val jsonFileString = getJsonDataFromAsset(requireContext(), "products.json")
        val gson = Gson()
        val listProducts = object : TypeToken<List<Product>>() {}.type
        val products: MutableList<Product> = gson.fromJson(jsonFileString, listProducts)
        return products
    }
}