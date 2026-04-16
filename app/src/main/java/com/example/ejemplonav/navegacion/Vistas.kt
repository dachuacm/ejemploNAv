package com.example.ejemplonav.navegacion

import android.os.Bundle
import android.os.Parcelable
import com.example.ejemplonav.ui.model.AlbumViewModel
import kotlinx.serialization.Serializable

@Serializable
object Login

@Serializable
object Home

@Serializable
object Camara

@Serializable
data class Detail(val name: String)

@Serializable
object  Otro

