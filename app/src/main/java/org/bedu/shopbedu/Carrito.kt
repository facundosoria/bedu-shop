package org.bedu.shopbedu

import io.realm.RealmObject
import io.realm.annotations.PrimaryKey

open class Carrito : RealmObject() {
    @PrimaryKey
    var id: Int? = null

    var image: String? = null

    var title: String? = null

    var price: Float? = null

    var stock: Int? = null
}