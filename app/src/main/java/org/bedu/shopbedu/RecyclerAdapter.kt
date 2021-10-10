package org.bedu.shopbedu

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.RatingBar
import android.widget.TextView
import androidx.core.view.ViewCompat
import androidx.recyclerview.widget.RecyclerView
import com.squareup.picasso.Picasso


//Declaración con constructor
class RecyclerAdapter(
    private val context:Context,
    private val products: MutableList<Product>,
    private val clickListener: (Product) -> Unit) : RecyclerView.Adapter<RecyclerAdapter.ViewHolder>() {



    //Aquí atamos el ViewHolder
    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val product = products.get(position)
        ViewCompat.setTransitionName(holder.view, product.id.toString())
        holder.bind(product, context)
        holder.view.setOnClickListener { clickListener(product) }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val layoutInflater = LayoutInflater.from(parent.context)
        return ViewHolder(layoutInflater.inflate(R.layout.item_product, parent, false))
    }

    override fun getItemCount(): Int {
        return products.size
    }

    //El ViewHolder ata los datos del RecyclerView a la Vista para desplegar la información
    //También se encarga de gestionar los eventos de la View, como los clickListeners
    class ViewHolder(val view: View) : RecyclerView.ViewHolder(view) {
        //obteniendo las referencias a las Views
        val productName = view.findViewById(R.id.product_name) as? TextView
        val price = view.findViewById(R.id.product_price) as? TextView
        val image = view.findViewById(R.id.imgProduct) as? ImageView
        val starRating = view.findViewById(R.id.ratingBar_detalle) as? RatingBar
        val ratingVal = view.findViewById(R.id.rtVal) as? TextView
        /*
        val cond_uso_detalle = view.findViewById(R.id.condicion_Uso) as? TextView
        val nombre_prod_detalle = view.findViewById(R.id.nombre_producto) as? TextView
        val cuota = view.findViewById(R.id.valor_cuota) as? TextView
        val descripcion = view.findViewById(R.id.product_description) as? TextView

         */

        fun bind(product: Product, context: Context) {
            productName?.text = product.title
            price?.text = "$ " + product.price.toString()
            ratingVal?.text = (0..1000).random().toString()
            starRating?.rating = (0..25).random().toFloat() / 5
            Picasso.get().load(product.image).into(image)
            if (image != null) {
                ViewCompat.setTransitionName(image,"header_transition")
            }
        }
    }
}