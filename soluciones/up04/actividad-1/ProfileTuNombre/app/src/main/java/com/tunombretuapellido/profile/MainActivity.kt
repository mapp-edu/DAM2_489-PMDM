/**
 * Punto de entrada de la aplicación (UP04 · Actividad 1 — Perfil personal).
 *
 * Como se explica en el apartado 1.2, la `MainActivity` no define componentes: solo aplica el
 * tema y llama a la pantalla, que está en `ui/screens`.
 *
 * @author Solucionario PMDM
 * @version 1.0
 */
package com.tunombretuapellido.profile

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.tunombretuapellido.profile.ui.screens.ProfileScreen
import com.tunombretuapellido.profile.ui.theme.ProfileTheme

/** Única actividad de la aplicación. */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ProfileTheme {
                ProfileScreen()
            }
        }
    }
}
