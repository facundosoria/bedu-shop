package org.bedu.shopbedu


import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import io.realm.Realm
import io.realm.RealmResults
import kotlinx.android.synthetic.main.list_fragment.*

class CarritoFragment: Fragment() ,RecyclerAdapterCarrito.OnCarritoClickListener {

    private lateinit var realm: Realm

    //Mostramos El fragment
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        // Inflate the layout for this fragment
        realm = Realm.getDefaultInstance()
        return inflater.inflate(R.layout.carrito_fragment, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setUpRecyclerView()
    }

    private fun setUpRecyclerView(){
        val recycler = view?.findViewById(R.id.recyclerCarrito) as RecyclerView
        recycler.adapter = RecyclerAdapterCarrito(requireActivity(),getCarrito(),this)
    }

    private fun getCarrito():  MutableList<Carrito> {
        val realm =  Realm.getDefaultInstance()
        val results:RealmResults<Carrito> = realm.where(Carrito::class.java).findAll()
        return results
    }

    override fun onNextClick(carrito: Carrito) {

        realm.beginTransaction()
        val carritoList = realm.where(Carrito::class.java).findAll()
        carritoList.forEach{
            if(carrito.id == it.id){
                it.stock = it.stock?.plus(1)
            }
        }
        realm.commitTransaction()
        setUpRecyclerView()

    }

    override fun onBeforeClick(carrito: Carrito) {
        realm.beginTransaction()
        if (carrito.stock == 1){
            carrito.deleteFromRealm()
            realm.commitTransaction()
            setUpRecyclerView()
        }else{
            val carritoList = realm.where(Carrito::class.java).findAll()
            carritoList.forEach{
                if(carrito.id == it.id){
                    it.stock = it.stock?.minus(1)
                }
            }
            realm.commitTransaction()
            setUpRecyclerView()
        }
    }
}