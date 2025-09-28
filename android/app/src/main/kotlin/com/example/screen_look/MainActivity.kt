package com.example.screen_look

import io.flutter.embedding.android.FlutterActivity
import io.flutter.embedding.engine.FlutterEngine
import io.flutter.plugin.common.MethodChannel
import android.os.Bundle
import android.view.WindowManager
import android.app.ActivityManager
import android.graphics.Color

class MainActivity: FlutterActivity() {
    private val CHANNEL = "screenshot_protection"

    override fun configureFlutterEngine(flutterEngine: FlutterEngine) {
        super.configureFlutterEngine(flutterEngine)
        
        MethodChannel(flutterEngine.dartExecutor.binaryMessenger, CHANNEL).setMethodCallHandler { call, result ->
            when (call.method) {
                "enableScreenshotProtection" -> {
                    enableScreenshotProtection()
                    result.success(null)
                }
                "disableScreenshotProtection" -> {
                    disableScreenshotProtection()
                    result.success(null)
                }
                else -> result.notImplemented()
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // Inicialmente NO habilitar protección (permitir en login)
        // La protección se activará desde Flutter cuando sea necesario
    }

    private fun enableScreenshotProtection() {
        try {
            // Prevenir capturas de pantalla
            window.setFlags(
                WindowManager.LayoutParams.FLAG_SECURE,
                WindowManager.LayoutParams.FLAG_SECURE
            )
            
            // Ocultar contenido en el switcher de apps
            setTaskDescription(
                ActivityManager.TaskDescription(
                    "",
                    null,
                    Color.BLACK
                )
            )
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    private fun disableScreenshotProtection() {
        try {
            // Permitir capturas de pantalla
            window.clearFlags(WindowManager.LayoutParams.FLAG_SECURE)
            
            // Restaurar descripción normal de la tarea
            setTaskDescription(
                ActivityManager.TaskDescription(
                    "Screenshot Protection App",
                    null,
                    Color.WHITE
                )
            )
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    override fun onResume() {
        super.onResume()
        // No forzar protección aquí, dejar que Flutter la maneje
    }
}