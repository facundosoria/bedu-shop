package org.bedu.shopbedu

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.ClipData
import android.content.Context
import android.os.Build
import android.os.Bundle
import android.support.annotation.RequiresApi
import android.util.TypedValue
import android.view.LayoutInflater
import android.view.MenuItem
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.core.content.ContextCompat.getSystemService
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.bottomnavigation.BottomNavigationView
import io.realm.Realm
import kotlinx.android.synthetic.main.pay_fragment.*
import java.math.RoundingMode
import java.text.DecimalFormat

class SuccesfulpayFragment : Fragment() {

    private lateinit var realm: Realm

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        val bottomNav = requireActivity().findViewById(R.id.bottomMenu) as  BottomNavigationView
        val view = inflater.inflate(R.layout.successfulpay_fragment, container, false)
        val btnmenu = view.findViewById(R.id.btn_menu_principal) as Button
        realm = Realm.getDefaultInstance()

        btnmenu.setOnClickListener {
            realm.beginTransaction()
            val realm =  Realm.getDefaultInstance()
            realm.deleteAll()
            realm.commitTransaction()
            bottomNav.selectedItemId = R.id.home_dest
            findNavController().navigate(R.id.listFragment)
        }
        return view
    }
}
