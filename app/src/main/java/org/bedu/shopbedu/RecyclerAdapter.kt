package org.bedu.shopbedu

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.RatingBar
import android.widget.TextView
import androidx.core.view.ViewCompat
import androidx.navigation.fragment.FragmentNavigator
import androidx.navigation.fragment.FragmentNavigatorExtras
import androidx.recyclerview.widget.RecyclerView
import com.squareup.picasso.Picasso
import kotlinx.android.synthetic.main.item_product.*


//Declaración con constructor
class RecyclerAdapter(
    private val context:Context,
    private val products: MutableList<Product>,
    private val clickListener: (Product, FragmentNavigator.Extras) -> Unit) : RecyclerView.Adapter<RecyclerAdapter.ViewHolder>() {


    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val layoutInflater = LayoutInflater.from(parent.context)
        return ViewHolder(layoutInflater.inflate(R.layout.item_product, parent, false))
    }

    //Aquí atamos el ViewHolder
    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val product = products.get(position)
        ViewCompat.setTransitionName(holder.view, product.id.toString())
        holder.bind(product, context)
        holder.setTransitionName(product)
        val extras = FragmentNavigatorExtras(holder.view to holder.view.transitionName)
        holder.view.setOnClickListener { clickListener(product,extras) }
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
        fun setTransitionName(product: Product){
            //productName?.transitionName = productName.toString()
            view.transitionName = product.title
        }

        fun bind(product: Product, context: Context) {
            productName?.text = product.title
            price?.text = "$ " + product.price.toString()
            ratingVal?.text = 0.toString() //(0..1000).random().toString()
            starRating?.rating = 0.toFloat() //(0..25).random().toFloat() / 5
            Picasso.get().load(product.image).into(image)
        }
    }
}