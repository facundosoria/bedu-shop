package org.bedu.shopbedu.models

import android.os.Parcel
import android.os.Parcelable

class Imagen () : Parcelable {
    var metod: Metod? = null
    var card: Card? = null

    constructor(parcel: Parcel) : this() {

    }

    override fun writeToParcel(parcel: Parcel, flags: Int) {

    }

    override fun describeContents(): Int {
        return 0
    }

    companion object CREATOR : Parcelable.Creator<Imagen> {
        override fun createFromParcel(parcel: Parcel): Imagen {
            return Imagen(parcel)
        }

        override fun newArray(size: Int): Array<Imagen?> {
            return arrayOfNulls(size)
        }
    }
}