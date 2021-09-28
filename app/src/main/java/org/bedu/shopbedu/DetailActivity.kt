package org.bedu.shopbedu

import android.content.Intent
import android.net.Uri
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.widget.Toast
import com.google.android.material.bottomnavigation.BottomNavigationView



const val detail: String = R.string.welcome.toString()

class DetailActivity : AppCompatActivity(){
    companion object {
        val PRODUCT = "PRODUCT"
    }

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        val product = intent?.getParcelableExtra<Product>(PRODUCT)
        val detailFragment = supportFragmentManager.findFragmentById(R.id.fragmentDetail) as? DetailFragment
        if (product != null) {
            detailFragment?.showProduct(product)
        }


        // instanciamos nuesto BottomNavigationView que se encuentra en activity_detail.xml → bottomMenu
        val bottomMenu = findViewById<BottomNavigationView>(R.id.bottomMenu)
        // Seteamos un listener que recibe un item y nos permite movernos a través de los diferentes destinos.
        bottomMenu.setOnItemSelectedListener() { item ->
            when (item.itemId) {
                R.id.home_dest -> {
                    val intent = Intent(this, MenuPrincipal::class.java).apply {
                        putExtra(detail , "1")
                    }
                    startActivity(intent)
                    true
                }
                R.id.perfil_dest -> {
                    val intent= Intent(this, MenuPrincipal::class.java).apply {
                        putExtra(detail, "2")
                    }
                    startActivity(intent)
                    true
                }
                R.id.carrito_dest -> {
                    val intent = Intent(this, MenuPrincipal::class.java).apply {
                        putExtra(detail, "3")
                    }
                    startActivity(intent)
                    true
                }
                else -> {
                    true
                }
            }
        }
    }

    // Infla el toolbar_menu.xml
    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.toolbar_menu, menu)
        return super.onCreateOptionsMenu(menu)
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
}