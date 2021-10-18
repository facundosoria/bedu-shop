package org.bedu.shopbedu

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.RecyclerView
import io.realm.Realm
import kotlinx.android.synthetic.main.pay_fragment.*
import java.math.RoundingMode
import java.text.DecimalFormat

class PayFragment : Fragment(), RecyclerAdapterElementos.OnElementosClickListener  {


    private lateinit var realm: Realm
    private lateinit var products: TextView
    private lateinit var send: TextView
    private lateinit var total: TextView
    private lateinit var btnLogin: Button


    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        setHasOptionsMenu(true)


        return inflater.inflate(R.layout.pay_fragment, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        realm = Realm.getDefaultInstance()
        products = view.findViewById(R.id.pay_products)
        send = view.findViewById(R.id.pay_send)
        total = view.findViewById(R.id.pay_total)
        btnLogin = view.findViewById(R.id.btn_pay_pay)
        setValues()
        setUpRecyclerView()

        btn_pay_pay.setOnClickListener {
            findNavController().navigate(R.id.action_payFragment_to_succesfulpayFragment)
        }
    }


    private fun getTotalPirce() : Double? {
        val carritoList = realm.where(Carrito::class.java).findAll()
        var total : Double? = 0.0
        if (total != null) {
            for (i in 0..carritoList.size-1){
                total +=  carritoList[i]?.price!!
            }
        }
        return total
    }

    private fun setUpRecyclerView(){
        val recycler = view?.findViewById(R.id.recyclerpay) as RecyclerView
        //HARD CODING PAPU
        recycler.adapter = RecyclerAdapterElementos(requireActivity(),listOf(
            Elemento(R.drawable.location, "Mis direcciones"),
            Elemento(R.drawable.card, "Metodo de pago"),
        ),this)
    }

    private fun setValues(){
        val df = DecimalFormat("####.##")
        df.roundingMode = RoundingMode.CEILING
        val total_pirce = getTotalPirce()
        val send_pirce = 30.0
        products.text =  "$ " + (df.format(total_pirce).toString())
        send.text =   "$ " + send_pirce.toString()
        if (total_pirce != null) {
            total.text = "$ " +  (df.format( total_pirce + send_pirce )).toString()
        }
    }


    override fun onItemClick(elementos: Elemento) {
        when (elementos.text){
            "Mis direcciones"->{
                val fragment = DialogFragment()
                fragment.show(childFragmentManager , fragment.getTag() )
            }
            "Metodo de pago"->{
                Toast.makeText(context, elementos.text, Toast.LENGTH_LONG).show()
            }
        }

    }

}