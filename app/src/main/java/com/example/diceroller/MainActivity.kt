package com.example.diceroller
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.focus.FocusDirection
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import java.text.NumberFormat
import java.util.Locale
class MainActivity : ComponentActivity() {
 override fun onCreate(savedInstanceState: Bundle?) { super.onCreate(savedInstanceState); setContent { MaterialTheme { Surface { Pantalla() } } } }
}
@Preview(showBackground = true)
@Composable fun VistaPrevia() { MaterialTheme { Pantalla() } }
@Composable fun Pantalla() {
 var resultado by remember { mutableStateOf(1) }
 val imagen = when(resultado) { 1 -> R.drawable.dice_1; 2 -> R.drawable.dice_2; 3 -> R.drawable.dice_3; 4 -> R.drawable.dice_4; 5 -> R.drawable.dice_5; else -> R.drawable.dice_6 }
 Column(Modifier.fillMaxSize().safeDrawingPadding().padding(24.dp), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
 Text(stringResource(R.string.app_name), style = MaterialTheme.typography.headlineLarge)
 Text(stringResource(R.string.student))
 Spacer(Modifier.height(24.dp))
 Image(painterResource(imagen), stringResource(R.string.result, resultado), Modifier.size(180.dp))
 Text(stringResource(R.string.result, resultado))
 Button(onClick = { resultado = (1..6).random() }) { Text(stringResource(R.string.roll)) }
 }
}
