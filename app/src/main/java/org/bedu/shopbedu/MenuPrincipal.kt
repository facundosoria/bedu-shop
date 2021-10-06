package org.bedu.shopbedu

import android.content.Intent
import android.net.Uri
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.widget.Toast
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.navOptions

import com.google.android.material.bottomnavigation.BottomNavigationView



class MenuPrincipal : AppCompatActivity(), DetailListener, CarritoListener {

    //private lateinit var carrito : MutableList<Product>

    // Permiten animaciones en las transiciones entre fragments de nuestro BottomNavigationView
    val options = navOptions {
        anim {
            enter = R.anim.slide_in_right
        }
    }
    val options2 = navOptions {
        anim {
            enter = R.anim.slide_out_left
        }
    }
    val options3 = navOptions {
        anim {
            enter = R.anim.slide_in_bot
        }
    }



    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.menu_principal_activity)

        // Instanciamos nuestro NavHostFragment y nuestro navController que nos permitirá realizar la navigation entre fragments.
        val navHostFragment = supportFragmentManager.findFragmentById(R.id.navigation_fragment) as NavHostFragment
        val navController = navHostFragment.navController

        val bottomMenu = findViewById<BottomNavigationView>(R.id.bottomMenu)

        // Navegamos entre nuestros fragments según el itemId seleccionado estableciendo las animaciones para la transición previamente definidas (options, options2, options3)
        when (intent.getStringExtra(detail)){
            "1"-> {
                bottomMenu.menu.findItem(R.id.home_dest).setChecked(true)
                navController.navigate(R.id.listFragment, null,options3)
            }
            "2"->{
                bottomMenu.menu.findItem(R.id.perfil_dest).setChecked(true)
                navController.navigate(R.id.perfilFragment, null,options3)
            }
            "3"->{
                bottomMenu.menu.findItem(R.id.carrito_dest).setChecked(true)
                navController.navigate(R.id.carritoFragment, null,options3)
            }
            else -> {
            }
        }
        bottomMenu.setOnItemSelectedListener() { item ->
            when (item.itemId) {
                R.id.home_dest -> {
                    navController.navigate(R.id.listFragment, null,options3)
                    true
                }
                R.id.perfil_dest -> {
                    navController.navigate(R.id.perfilFragment,null, options2)
                    true
                }
                R.id.carrito_dest -> {
                    navController.navigate(R.id.carritoFragment,null, options)
                    true
                }
                else -> {
                    true
                }
            }
        }
    }


    // Permite realizar diferentes acciones según que item del Menu sea elegido.
    // Uri Documentation → https://developer.android.com/reference/android/net/Uri
    override fun onOptionsItemSelected(item: MenuItem): Boolean{
        return when (item.itemId) {
            R.id.ayuda -> {
                val url = "https://bedu.org";
                startActivity(Intent(Intent.ACTION_VIEW).apply {
                    data = Uri.parse(url)
                })
                true
            }
            R.id.lupa -> {
                Toast.makeText(applicationContext, R.string.search_not_available, Toast.LENGTH_SHORT).show()
                true
            }
            else -> {
                true
            }
        }
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.toolbar_menu, menu)
        return super.onCreateOptionsMenu(menu)
    }

    override fun onProductClicked(product: Product) {
//        val intent = Intent(this, DetailActivity::class.java)
//        intent.putExtra(DetailActivity.PRODUCT, product)
//        startActivity(intent)

        val detailFragment = supportFragmentManager.findFragmentById(R.id.fragmentDetail) as? DetailFragment
        if (product != null) {
            detailFragment?.showProduct(product)
            Toast.makeText(applicationContext, "asdas", Toast.LENGTH_SHORT).show()
        }
    }

    override fun onToCarrito(product: Product) {
        TODO("Not yet implemented")
    }


}








