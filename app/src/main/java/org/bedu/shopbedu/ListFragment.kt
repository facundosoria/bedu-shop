package org.bedu.shopbedu

import android.content.Context
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.app.ActivityOptionsCompat
import androidx.core.view.ViewCompat
import androidx.navigation.fragment.NavHostFragment.findNavController
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.RecyclerView
import com.google.gson.Gson
import java.io.IOException
import com.google.gson.reflect.TypeToken
import kotlinx.android.synthetic.main.detail_fragment.*
import kotlinx.android.synthetic.main.item_product.*
import kotlinx.android.synthetic.main.list_fragment.*
import okhttp3.*

class ListFragment : Fragment() , RecyclerAdapterProduct.OnProductClickListener {

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.list_fragment, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {

        super.onViewCreated(view, savedInstanceState)
        setUpRecyclerView()
    }

    private fun setUpRecyclerView(){
        val recycler = view?.findViewById(R.id.recyclerProducts) as RecyclerView
        recycler.adapter = RecyclerAdapterProduct(requireActivity(),getProducts(),this)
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

    private fun getProducts(): MutableList<MyProductItem> {
        val jsonFileString = getJsonDataFromAsset(requireContext(), "products.json")
        val gson = Gson()
        val listProducts = object : TypeToken<List<MyProductItem>>() {}.type
        val products: MutableList<MyProductItem> = gson.fromJson(jsonFileString, listProducts)
        return products
    }

    override fun onProductClick(product: MyProductItem) {

        val direction = ListFragmentDirections.actionListFragmentToDetailFragment(product)
        findNavController().navigate(direction)
    }
}