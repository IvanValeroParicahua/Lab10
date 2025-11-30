package com.example.asistenciaadultomayor_workmanager

import android.content.Context
import android.util.Log
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.WorkManager
import kotlinx.coroutines.delay

class RecordatorioWorker(
    context: Context,
    params: WorkerParameters
) : CoroutineWorker(context, params) {

    override suspend fun doWork(): Result {

        Log.d(
            "RecordatorioWorker",
            "🔔 Recordatorio: revisar si el adulto mayor necesita asistencia. " +
                    "Tiempo: ${System.currentTimeMillis()}"
        )

        delay((10_000..20_000).random().toLong())

        programarSiguiente(applicationContext)

        return Result.success()
    }

    companion object {
        fun programarSiguiente(context: Context) {
            val request = OneTimeWorkRequestBuilder<RecordatorioWorker>()
                .addTag("recordatorio_asistencia")
                .build()

            WorkManager.getInstance(context).enqueue(request)
        }
    }
}
