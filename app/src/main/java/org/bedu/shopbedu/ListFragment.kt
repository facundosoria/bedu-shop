package org.bedu.shopbedu

import android.content.Context
import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.fragment.FragmentNavigator
import androidx.navigation.fragment.FragmentNavigatorExtras
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.gson.Gson
import java.io.IOException
import com.google.gson.reflect.TypeToken
import kotlinx.android.synthetic.main.detail_fragment.*
import kotlinx.android.synthetic.main.item_product.*
import kotlinx.android.synthetic.main.item_product.imgProduct
import kotlinx.android.synthetic.main.list_fragment.*
import okhttp3.*

class ListFragment : Fragment() {

    private lateinit var mAdapter : RecyclerAdapter
    private lateinit var listener : (Product,FragmentNavigator.Extras) -> Unit

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflamos el layout para este fragmento
        return inflater.inflate(R.layout.list_fragment, container, false)
    }
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        //recyclerProducts = view.findViewById(R.id.recyclerProducts)
        //Setting the listener that will be executed any time a product is clicked
        //then navigates to Detail Fragment passing the product information by safeArgs
        listener = {
            product,extras ->
            val direction = ListFragmentDirections.actionListFragmentToDetailFragment(product)
            findNavController().navigate(direction,extras)
        }
        setUpRecyclerView()
    }

    // Configuramos lo necesario para desplegar el RecyclerView

    private fun setUpRecyclerView(){
        recyclerProducts.setHasFixedSize(true)
        recyclerProducts.layoutManager = LinearLayoutManager(activity)
        // Seteamos el adapter
        mAdapter = RecyclerAdapter( requireActivity(),  getProducts(), listener)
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

//    fun llamadaAsincrona():MutableList<Product>{
//        val okHttpClient = OkHttpClient()
//        var body : String? = ""
//
//        val url = "https://fakestoreapi.com/products"
//
//        val request = Request.Builder()
//            .url(url)
//            .build()
//
//        okHttpClient.newCall(request).enqueue(object : Callback  {
//
//            //el callback a ejecutar cuando hubo un error
//            override fun onFailure(call: Call, e: IOException) {
//                Log.d("Error",e.toString())
//            }
//
//            //el callback a ejectutar cuando obtuvimos una respuesta
//            override fun onResponse(call: Call, response: Response) {
//                body = response.body?.string()
//                Log.d("Response: ", body.toString())
//            }
//        })
//        val gson = Gson()
//        val listProducts = object : TypeToken<List<Product>>() {}.type
//        val products: MutableList<Product> = gson.fromJson(body.toString(), listProducts)
//        return products
//    }



    private fun getProducts(): MutableList<Product> {
        val jsonFileString = getJsonDataFromAsset(requireContext(), "products.json")
        val gson = Gson()
        val listProducts = object : TypeToken<List<Product>>() {}.type
        val products: MutableList<Product> = gson.fromJson(jsonFileString, listProducts)
        return products
    }




}