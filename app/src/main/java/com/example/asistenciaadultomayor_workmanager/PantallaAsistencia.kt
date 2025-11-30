package com.example.asistenciaadultomayor_workmanager

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.observe
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.WorkManager
import java.util.UUID
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.ui.platform.LocalContext

@Composable
fun PantallaAsistencia(modifier: Modifier = Modifier) {
    val context = LocalContext.current
    var currentWorkId by remember { mutableStateOf<UUID?>(null) }

    Column(
        modifier = modifier.padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Recordatorios automáticos — Asistencia al Adulto Mayor",
            style = MaterialTheme.typography.headlineSmall
        )

        Button(onClick = {
            val request = OneTimeWorkRequestBuilder<RecordatorioWorker>()
                .addTag("recordatorio_asistencia")
                .build()

            currentWorkId = request.id
            WorkManager.getInstance(context).enqueue(request)

        }) {
            Text("Iniciar Recordatorios")
        }

        Button(onClick = {
            WorkManager.getInstance(context)
                .cancelAllWorkByTag("recordatorio_asistencia")
        }) {
            Text("Detener Recordatorios")
        }

        currentWorkId?.let { id ->
            val info = WorkManager.getInstance(context)
                .getWorkInfoByIdLiveData(id)
                .observeAsState()

            Text("Estado del Worker: ${info.value?.state}")
        }
    }
}
