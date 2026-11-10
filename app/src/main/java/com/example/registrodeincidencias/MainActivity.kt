package com.example.registrodeincidencias

import android.content.Context
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import android.os.Bundle
import android.util.Log

import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll

import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

import com.example.registrodeincidencias.ui.theme.RegistroDeIncidenciasTheme

// SARA PORTILLO 2924042022

class MainActivity : ComponentActivity() {

    // Etiqueta para identificar los mensajes en Logcat
    private val tag = "TPIS1_LIFECYCLE"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        Log.d(tag, "onCreate: Activity creada")

        enableEdgeToEdge()

        setContent {
            RegistroDeIncidenciasTheme {
                RegistroIncidencias()
            }
        }
    }

    override fun onStart() {
        super.onStart()
        Log.d(tag, "onStart: Activity visible")
    }

    override fun onResume() {
        super.onResume()
        Log.d(tag, "onResume: Activity en primer plano")
    }

    override fun onPause() {
        Log.d(tag, "onPause: Activity pierde el primer plano")
        super.onPause()
    }

    override fun onStop() {
        Log.d(tag, "onStop: Activity deja de ser visible")
        super.onStop()
    }

    override fun onRestart() {
        super.onRestart()
        Log.d(tag, "onRestart: Activity vuelve después de estar detenida")
    }

    override fun onDestroy() {
        Log.d(tag, "onDestroy: Activity está siendo destruida")
        super.onDestroy()
    }
}

@Composable
fun RegistroIncidencias() {

    var titulo by rememberSaveable {
        mutableStateOf("")
    }

    var descripcion by remember {
        mutableStateOf("")
    }

    var prioridad by remember {
        mutableStateOf("Media")
    }

    val focusManager = LocalFocusManager.current

    var mensaje by remember {
        mutableStateOf("Aún no hay incidencias creadas")
    }

    var incidenciaCreada by remember {
        mutableStateOf(false)
    }

    Box(modifier = Modifier.fillMaxSize()) {

        // ENCABEZADO
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(300.dp)
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            Color(0xFF2563EB),
                            Color(0xFF1D4ED8),
                            Color(0xFF1E293B)
                        )
                    )
                )
        ) {

            Canvas(modifier = Modifier.fillMaxSize()) {

                drawCircle(
                    color = Color.White.copy(alpha = 0.1f),
                    radius = size.width * 0.4f,
                    center = androidx.compose.ui.geometry.Offset(
                        size.width * 0.1f,
                        size.height * 0.2f
                    )
                )

                drawCircle(
                    color = Color.White.copy(alpha = 0.05f),
                    radius = size.width * 0.6f,
                    center = androidx.compose.ui.geometry.Offset(
                        size.width * 0.9f,
                        size.height * 0.4f
                    )
                )
            }

            IconButton(
                onClick = { },
                modifier = Modifier
                    .padding(top = 20.dp, start = 16.dp)
                    .align(Alignment.TopStart)
            ) {
                Text(
                    text = "←",
                    color = Color.White,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        // CONTENIDO PRINCIPAL
        Surface(
            modifier = Modifier
                .fillMaxSize()
                .padding(top = 220.dp),
            color = Color.White,
            shape = RoundedCornerShape(
                topStart = 32.dp,
                topEnd = 32.dp
            )
        ) {

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Spacer(modifier = Modifier.height(16.dp))

                // TÍTULO PRINCIPAL
                Text(
                    text = "Registro de Incidencias",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF1E293B),
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(8.dp))

                // SUBTÍTULO
                Text(
                    text = "Ingresa la información de la incidencia que deseas reportar",
                    fontSize = 14.sp,
                    color = Color(0xFF64748B),
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(horizontal = 16.dp)
                )

                Spacer(modifier = Modifier.height(24.dp))

                // SECCIÓN DEL ACELERÓMETRO
                SensorAcelerometro()

                Spacer(modifier = Modifier.height(24.dp))

                // TÍTULO DE LA INCIDENCIA
                OutlinedTextField(
                    value = titulo,
                    onValueChange = { titulo = it },
                    label = {
                        Text("Título de la incidencia")
                    },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Text,
                        capitalization = KeyboardCapitalization.Sentences,
                        imeAction = ImeAction.Next
                    ),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = Color(0xFF2563EB),
                        unfocusedBorderColor = Color(0xFFE2E8F0),
                        unfocusedContainerColor = Color(0xFFF8FAFC),
                        focusedContainerColor = Color.White
                    )
                )

                Spacer(modifier = Modifier.height(16.dp))

                // DESCRIPCIÓN
                OutlinedTextField(
                    value = descripcion,
                    onValueChange = { descripcion = it },
                    label = {
                        Text("Descripción breve")
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(130.dp),
                    shape = RoundedCornerShape(16.dp),
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Text,
                        capitalization = KeyboardCapitalization.Sentences,
                        imeAction = ImeAction.Done
                    ),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = Color(0xFF2563EB),
                        unfocusedBorderColor = Color(0xFFE2E8F0),
                        unfocusedContainerColor = Color(0xFFF8FAFC),
                        focusedContainerColor = Color.White
                    )
                )

                Spacer(modifier = Modifier.height(20.dp))

                // PRIORIDAD
                Text(
                    text = "Prioridad",
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 8.dp),
                    fontSize = 15.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Color(0xFF1E293B)
                )

                // OPCIONES DE PRIORIDAD
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {

                    PrioridadItem(
                        texto = "Baja",
                        seleccionada = prioridad == "Baja",
                        modifier = Modifier.weight(1f),
                        onClick = {
                            prioridad = "Baja"
                            mensaje = "Prioridad seleccionada: Baja"
                            incidenciaCreada = false
                        }
                    )

                    PrioridadItem(
                        texto = "Media",
                        seleccionada = prioridad == "Media",
                        modifier = Modifier.weight(1f),
                        onClick = {
                            prioridad = "Media"
                            mensaje = "Prioridad seleccionada: Media"
                            incidenciaCreada = false
                        }
                    )

                    PrioridadItem(
                        texto = "Alta",
                        seleccionada = prioridad == "Alta",
                        modifier = Modifier.weight(1f),
                        onClick = {
                            prioridad = "Alta"
                            mensaje = "Prioridad seleccionada: Alta"
                            incidenciaCreada = false
                        }
                    )
                }

                Spacer(modifier = Modifier.height(24.dp))

                // BOTÓN CREAR REPORTE
                Button(
                    onClick = {

                        if (titulo.isBlank() || descripcion.isBlank()) {

                            mensaje =
                                "Por favor, completa todos los campos requeridos"

                            incidenciaCreada = false

                        } else {

                            mensaje =
                                "Reporte creado: $titulo | Prioridad: $prioridad"

                            incidenciaCreada = true

                            titulo = ""
                            descripcion = ""
                        }

                        focusManager.clearFocus()
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(54.dp),
                    shape = RoundedCornerShape(24.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF2563EB)
                    )
                ) {

                    Text(
                        text = "Crear Reporte",
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 16.sp,
                        color = Color.White
                    )
                }

                Spacer(modifier = Modifier.height(25.dp))

                // MENSAJE FINAL
                if (mensaje.isNotEmpty()) {

                    val backgroundColor = when {

                        incidenciaCreada ->
                            Color(0xFFE8F5E9)

                        mensaje ==
                                "Por favor, completa todos los campos requeridos" ->
                            Color(0xFFFFEBEE)

                        else ->
                            Color(0xFFF1F5F9)
                    }

                    val textColor = when {

                        incidenciaCreada ->
                            Color(0xFF2E7D32)

                        mensaje ==
                                "Por favor, completa todos los campos requeridos" ->
                            Color(0xFFC62828)

                        else ->
                            Color(0xFF64748B)
                    }

                    val fontWeight = when {

                        incidenciaCreada ->
                            FontWeight.Bold

                        mensaje ==
                                "Por favor, completa todos los campos requeridos" ->
                            FontWeight.SemiBold

                        else ->
                            FontWeight.Normal
                    }

                    Surface(
                        color = backgroundColor,
                        shape = RoundedCornerShape(12.dp)
                    ) {

                        Text(
                            text = mensaje,
                            modifier = Modifier.padding(
                                horizontal = 16.dp,
                                vertical = 8.dp
                            ),
                            fontSize = 14.sp,
                            color = textColor,
                            fontWeight = fontWeight,
                            textAlign = TextAlign.Center
                        )
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))
            }
        }
    }
}

@Composable
fun SensorAcelerometro() {

    val context = LocalContext.current

    val sensorManager = remember(context) {
        context.getSystemService(Context.SENSOR_SERVICE)
                as? SensorManager
    }

    val acelerometro = remember(sensorManager) {
        sensorManager?.getDefaultSensor(
            Sensor.TYPE_ACCELEROMETER
        )
    }

    var x by remember { mutableStateOf(0f) }
    var y by remember { mutableStateOf(0f) }
    var z by remember { mutableStateOf(0f) }

    var estado by remember {
        mutableStateOf("Comprobando sensor...")
    }

    DisposableEffect(sensorManager, acelerometro) {

        if (sensorManager == null || acelerometro == null) {

            estado = "Acelerómetro no disponible"

            onDispose { }

        } else {

            val listener = object : SensorEventListener {

                override fun onSensorChanged(
                    event: SensorEvent
                ) {
                    x = event.values[0]
                    y = event.values[1]
                    z = event.values[2]
                }

                override fun onAccuracyChanged(
                    sensor: Sensor?,
                    accuracy: Int
                ) {
                }
            }

            val registrado = sensorManager.registerListener(
                listener,
                acelerometro,
                SensorManager.SENSOR_DELAY_NORMAL
            )

            estado = if (registrado) {
                "Acelerómetro disponible"
            } else {
                "No se pudo iniciar la lectura"
            }

            onDispose {
                sensorManager.unregisterListener(listener)
            }
        }
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFFEFF6FF)
        ),
        shape = RoundedCornerShape(16.dp)
    ) {

        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {

            Text(
                text = "Monitor de movimiento",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF1E293B)
            )

            Text(
                text = estado,
                color = if (
                    estado == "Acelerómetro disponible"
                ) {
                    Color(0xFF15803D)
                } else {
                    Color(0xFFB91C1C)
                },
                fontWeight = FontWeight.SemiBold
            )

            HorizontalDivider(
                color = Color(0xFFBFDBFE)
            )

            Text(
                text = "Eje X: %.2f m/s²".format(x),
                color = Color(0xFF334155)
            )

            Text(
                text = "Eje Y: %.2f m/s²".format(y),
                color = Color(0xFF334155)
            )

            Text(
                text = "Eje Z: %.2f m/s²".format(z),
                color = Color(0xFF334155)
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = "Mueve suavemente el dispositivo para observar los cambios.",
                fontSize = 12.sp,
                color = Color(0xFF475569)
            )
        }
    }
}

@Composable
fun PrioridadItem(
    texto: String,
    seleccionada: Boolean,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {

    Surface(
        modifier = modifier
            .height(48.dp)
            .clickable {
                onClick()
            },
        shape = RoundedCornerShape(12.dp),
        color = if (seleccionada) {
            Color(0xFF2563EB)
        } else {
            Color(0xFFF1F5F9)
        }
    ) {

        Box(
            contentAlignment = Alignment.Center
        ) {

            Text(
                text = texto,
                fontSize = 14.sp,
                fontWeight = FontWeight.SemiBold,
                color = if (seleccionada) {
                    Color.White
                } else {
                    Color(0xFF475569)
                }
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun RegistroIncidenciasPreview() {

    RegistroDeIncidenciasTheme {
        RegistroIncidencias()
    }
}
