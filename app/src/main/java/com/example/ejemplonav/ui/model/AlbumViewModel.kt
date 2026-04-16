package com.example.ejemplonav.ui.model


import android.graphics.ImageDecoder
import android.net.Uri
import androidx.compose.ui.graphics.asImageBitmap
import androidx.lifecycle.ViewModel
import coil.decode.ImageSource
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow


class AlbumViewModel(): ViewModel() {

    private val _albumViewState:MutableStateFlow<AlbumViewState> =MutableStateFlow(AlbumViewState())
    val viewStateFlow: StateFlow<AlbumViewState>
        get() =_albumViewState


    fun asignarUri(uri: Uri?){
        _albumViewState.value = _albumViewState.value.copy(tempFileUri = uri)
    }

    fun setSelecImage(source: ImageDecoder.Source){
        val currentPictures = _albumViewState.value.selectPicture.toMutableList()

        currentPictures.add(ImageDecoder.decodeBitmap(source).asImageBitmap())

        _albumViewState.value = _albumViewState.value.copy(tempFileUri = null,
            selectPicture = currentPictures)
    }
}