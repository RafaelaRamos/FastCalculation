package br.edu.scl.sdm.fastcalculation

import android.os.Parcelable
import kotlinx.android.parcel.Parcelize

@Parcelize
data class Settings(
    var playName:String ="",
    val rounds:Int=0,
    val roundInterval:Long =0L
):Parcelable
