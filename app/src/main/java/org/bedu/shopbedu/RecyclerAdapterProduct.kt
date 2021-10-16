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
import java.math.RoundingMode
import java.text.DecimalFormat

class RecyclerAdapterProduct(
    private val context: Context,
    private val product: MutableList<MyProductItem>,
    private val itemClickListener : OnProductClickListener,
): RecyclerView.Adapter<RecyclerAdapterProduct.ViewHolder>() {


    interface OnProductClickListener{
        fun onProductClick(product: MyProductItem)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val layoutInflater = LayoutInflater.from(parent.context)
        return ViewHolder(layoutInflater.inflate(R.layout.item_product, parent, false))
    }

    override fun getItemCount(): Int {
        return product.size
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val product = product[position]
        holder.bind(product, context)
        holder.view.setOnClickListener { itemClickListener.onProductClick(product) }
    }

    class ViewHolder(val view: View) : RecyclerView.ViewHolder(view) {
        val productName = view.findViewById(R.id.product_name) as? TextView
        val price = view.findViewById(R.id.product_price) as? TextView
        val image = view.findViewById(R.id.imgProduct) as? ImageView
        val starRating = view.findViewById(R.id.ratingBar_detalle) as? RatingBar
        val ratingVal = view.findViewById(R.id.rtVal) as? TextView



        fun bind(product: MyProductItem, context: Context) {
            productName?.text = product.title
            price?.text = "$ " + product.price.toString()
            ratingVal?.text = product.rating!!.count.toString()  //(0..1000).random().toString()      0.toString()
            starRating?.rating =  product.rating.rate.toFloat()//(0..25).random().toFloat() / 5        0.toFloat()
            Picasso.get().load(product.image).into(image)
        }
    }
}