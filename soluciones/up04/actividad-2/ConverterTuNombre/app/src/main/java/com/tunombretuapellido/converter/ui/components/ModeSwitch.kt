package com.tunombretuapellido.converter.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import com.tunombretuapellido.converter.R

/**
 * Interruptor del sentido de la conversión, con una etiqueta a cada lado.
 * La etiqueta activa se resalta en negrita para que el estado no dependa solo del color.
 *
 * @param toBinary `true` si se convierte de decimal a binario.
 */
@Composable
fun ModeSwitch(
    toBinary: Boolean,
    onToBinaryChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(
            dimensionResource(R.dimen.section_spacing),
            Alignment.CenterHorizontally
        ),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = stringResource(R.string.to_decimal),
            fontWeight = if (toBinary) FontWeight.Normal else FontWeight.Bold,
            style = MaterialTheme.typography.titleMedium
        )
        Switch(checked = toBinary, onCheckedChange = onToBinaryChange)
        Text(
            text = stringResource(R.string.to_binary),
            fontWeight = if (toBinary) FontWeight.Bold else FontWeight.Normal,
            style = MaterialTheme.typography.titleMedium
        )
    }
}
