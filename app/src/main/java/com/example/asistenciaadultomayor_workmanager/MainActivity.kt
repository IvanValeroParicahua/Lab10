package com.example.asistenciaadultomayor_workmanager

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.Modifier
import com.example.asistenciaadultomayor_workmanager.ui.theme.AsistenciaAdultoMayor_WorkManagerTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            AsistenciaAdultoMayor_WorkManagerTheme {
                MaterialTheme {
                    PantallaAsistencia(
                        modifier = Modifier.fillMaxSize()
                    )
                }
            }
        }
    }
}
