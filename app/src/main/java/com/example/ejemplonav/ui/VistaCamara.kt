import android.Manifest
import android.graphics.ImageDecoder
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.itemsIndexed
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.core.content.FileProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ejemplonav.ui.model.AlbumViewModel
import com.example.ejemplonav.ui.model.AlbumViewState
import java.io.File

@Composable
fun VistaCamara(viewModel: AlbumViewModel= viewModel(), navigateToHome: () -> Unit) {
    val currentContext = LocalContext.current
    val viewState: AlbumViewState by viewModel.viewStateFlow.collectAsState()
    val photoUri = remember { mutableStateOf<Uri?>(null) }

    val cameraLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.TakePicture()
    ) { success ->
        if (success) {
            // photoUri.value = viewState.tempFileUri // Foto guardada exitosamente

            val tempImageUrl = viewState.tempFileUri
            if (tempImageUrl != null) {
                val source = ImageDecoder.createSource(currentContext.contentResolver, tempImageUrl)

                val currentPictures = viewState.selectPicture.toMutableList()
                currentPictures.add(ImageDecoder.decodeBitmap(source).asImageBitmap())

                viewModel.setSelecImage(source)

            }

        }
    }

    val permissionLauncher =
        rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) { permissionGranted ->
            if (permissionGranted) {
                val file = File.createTempFile(
                    "temp_image_file_", /* prefix */
                    ".jpg", /* suffix */
                    currentContext.cacheDir  /* cache directory */
                )//File(currentContext.filesDir, "images/picture.jpg")
                val uri = FileProvider.getUriForFile(
                    currentContext,
                    "${currentContext.packageName}.provider",
                    file
                )
                //val uri = FileProvider.getImageUri(currentContext)
                viewModel.asignarUri(uri)
                cameraLauncher.launch(uri)

            } else {
                // handle permission denied such as:
                println("User did not grant permission to use the camera")
            }
        }

    LaunchedEffect(key1 = viewState.tempFileUri) {
        viewState.tempFileUri?.let {
            cameraLauncher.launch(it)
        }
    }
    Column(
        modifier = Modifier.fillMaxSize().padding(20.dp)
            .verticalScroll(rememberScrollState()).then(Modifier),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Row {
            Button(onClick = {
                permissionLauncher.launch(Manifest.permission.CAMERA)
            }) {
                Text("Tomar Foto")
            }
        }

        Spacer(modifier = Modifier.height(16.dp))
        Text(text = "Selected Pictures")
        LazyVerticalGrid(
            modifier = Modifier.fillMaxWidth().heightIn(0.dp, 1200.dp),
            columns = GridCells.Adaptive(150.dp),
            userScrollEnabled = false
        ) {
            itemsIndexed(viewState.selectPicture) { index, picture ->
                Image(
                    modifier = Modifier.padding(8.dp),
                    bitmap = picture,
                    contentDescription = null,
                    contentScale = ContentScale.FillWidth
                )
            }

        }
    }
}