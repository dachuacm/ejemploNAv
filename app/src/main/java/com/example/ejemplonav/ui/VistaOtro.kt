package com.example.ejemplonav.ui

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun VistaOtro(navigateToHome: () -> Unit, navigateToCamara:() -> Unit) {
    Column(modifier = Modifier.fillMaxSize(), horizontalAlignment = Alignment.CenterHorizontally) {
        Spacer(modifier = Modifier.weight(1f))
        Text(text = "OTRA SCREEN", fontSize = 25.sp)

        Button(onClick = { navigateToHome() }) {
            Text(text = "Navegar a la home")
        }
        Button(onClick = { navigateToCamara() }) {
            Text(text = "Navegar a camara")
        }
        Spacer(modifier = Modifier.weight(1f))
    }
}
/*
@Composable
fun AbrirGaleria(){
    var imagenSelec by remember{ mutableStateOf<Uri?>(null)}
    val pothoPickerLauncher= rememberLauncherForActivityResult(
        contract= ActivityResultContracts.PickVisualMedia(),
        onResult={
                uri -> imagenSelec=uri
        }
    )
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        if(imagenSelec!=null){
        /*    AsyncImage(
                model=imagenSelec,
                contentDescription="Imagen seleccoionada",
                modifier=Modifier.size(300 dp)
            )*/

            Text(imagenSelec!!.lastPathSegment.toString())
        }
        else{
            Text("No hay imagen seleccionada")

        }
        Spacer(modifier = Modifier.height(20.dp))

        Button(onClick = {
            // Lanza el selector de fotos (solo imágenes)
            photoPickerLauncher.launch(
                PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
            )
        }) {
            Text("Abrir Galería")
        }
    }
    */

