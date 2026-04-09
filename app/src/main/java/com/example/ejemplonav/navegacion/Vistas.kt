package com.example.ejemplonav.navegacion

import android.os.Bundle
import android.os.Parcelable
import kotlinx.serialization.Serializable

@Serializable
object Login

@Serializable
object Home

@Serializable
data class Detail(val name: String)

@Serializable
object  Otro

