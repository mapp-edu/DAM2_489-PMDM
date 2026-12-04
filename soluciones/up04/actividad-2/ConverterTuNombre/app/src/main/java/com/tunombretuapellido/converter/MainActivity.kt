/**
 * Punto de entrada de la aplicación (UP04 · Actividad 2 — Conversor).
 *
 * La `MainActivity` no define componentes: aplica el tema y llama a la pantalla.
 *
 * @author Solucionario PMDM
 * @version 1.0
 */
package com.tunombretuapellido.converter

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.tunombretuapellido.converter.ui.screens.ConverterScreen
import com.tunombretuapellido.converter.ui.theme.ConverterTheme

/** Única actividad de la aplicación. */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ConverterTheme {
                ConverterScreen()
            }
        }
    }
}
