package com.example.ejemplonav.ui

import android.content.Intent
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage

@Composable
fun VistaOtro(navigateToHome: () -> Unit) {
    Column(modifier = Modifier.fillMaxSize(), horizontalAlignment = Alignment.CenterHorizontally) {
        Spacer(modifier = Modifier.weight(1f))
        Text(text = "OTRA SCREEN", fontSize = 25.sp)
        Spacer(modifier = Modifier.weight(1f))
        Button(onClick = { navigateToHome() }) {
            Text(text = "Navegar a la home")
        }
        abrirNavegador()
        abrirEnvio()
        //AbrirGaleria()
        AbrirGal()
    }
}

@Composable
fun abrirNavegador(){
    val context = LocalContext.current
    Button(onClick = {
        val inten = Intent(Intent.ACTION_VIEW, Uri.parse("https://github.com/RodrigoSBA10/scammers"))
        context.startActivity(inten)
    }) {
        Text(text = "Abri GitHub")
    }
}


@Composable
fun abrirEnvio(){
    val context = LocalContext.current
    Button(onClick = {
        val inten = Intent().apply {
            action = Intent.ACTION_SEND
            putExtra(Intent.EXTRA_TEXT, "Este es el texto que quiero enviar")
            type = "text/plain"
        }
        val sharedIntent = Intent.createChooser(inten, null)
        context.startActivity(sharedIntent)
    }) {
        Text(text = "Enviar texto")
    }
}

@Composable
fun AbrirGal(){
    var imagenSelec by remember{ mutableStateOf<Uri?>(null)}
    val photoPickerLauncher= rememberLauncherForActivityResult(
        contract=ActivityResultContracts.PickVisualMedia(),
        onResult={
                uri -> imagenSelec=uri
        }
    )
    Button(onClick = {
        photoPickerLauncher.launch(
            PickVisualMediaRequest(
                ActivityResultContracts.PickVisualMedia.ImageOnly
            ))
    }) {
        Text(text = "Abrir galeria")
    }
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        if (imagenSelec != null) {
            Text(text = "Imagen seleccionada: ${imagenSelec?.path}")
            Spacer(modifier = Modifier.height(16.dp))
            AsyncImage(
                model = imagenSelec,
                contentDescription = null,
                modifier = Modifier.size(200.dp)
            )
        } else {
            Text(text = "No hay imagen seleccionada")
        }
    }
}
