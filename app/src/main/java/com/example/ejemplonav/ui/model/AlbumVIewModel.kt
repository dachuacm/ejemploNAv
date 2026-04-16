package com.example.ejemplonav.ui.model

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class AlbumVIewModel : ViewModel() {
    private val _albumViewState : MutableStateFlow<AlbumViewState> =
                                    MutableStateFlow(AlbumViewState())
    val albumViewState : StateFlow<AlbumViewState>  get() = _albumViewState
}