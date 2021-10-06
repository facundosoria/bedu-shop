package org.bedu.shopbedu


import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import androidx.fragment.app.Fragment

class CarritoFragment: Fragment() {

    private lateinit var mAdapter : RecyclerAdapter
    private lateinit var productName: Button
   // private lateinit var listener : CarritoListener

    companion object {
        fun newInstance(): CarritoFragment = CarritoFragment()
    }

    //Mostramos El fragment
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.carrito_fragment, container, false)
    }


    /*
    override fun onAttach(context: Context) {
        super.onAttach(context)
        listener = context as CarritoListener
    }


    private fun setUpRecyclerView(){
        recyclerProducts.setHasFixedSize(true)
        recyclerProducts.layoutManager = LinearLayoutManager(activity)
        //seteando el Adapter
        mAdapter = RecyclerAdapter( requireActivity(), getProducts(context), listener)
        //asignando el Adapter al RecyclerView
        recyclerProducts.adapter = mAdapter
    }

    */

}