package com.example.ejemplonav.ui.model

import android.net.Uri
import androidx.compose.ui.graphics.ImageBitmap

data class AlbumViewState(

    val tempFileUri: Uri?=null,
    val selectPicture:List<ImageBitmap> =emptyList<ImageBitmap>()
)