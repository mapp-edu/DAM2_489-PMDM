package com.tunombretuapellido.converter.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.SwapHoriz
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import com.tunombretuapellido.converter.R

/**
 * Botones de convertir (acción principal, `Button`) y borrar (secundaria, `OutlinedButton`).
 * Se desactivan cuando su acción no tiene sentido.
 */
@Composable
fun ConverterButtons(
    convertEnabled: Boolean,
    clearEnabled: Boolean,
    onConvert: () -> Unit,
    onClear: () -> Unit,
    modifier: Modifier = Modifier
) {
    val spacing = dimensionResource(R.dimen.item_spacing)
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.section_spacing))
    ) {
        OutlinedButton(onClick = onClear, enabled = clearEnabled, modifier = Modifier.weight(1f)) {
            Icon(imageVector = Icons.Filled.Clear, contentDescription = null)
            Spacer(modifier = Modifier.width(spacing))
            Text(text = stringResource(R.string.clear))
        }
        Button(onClick = onConvert, enabled = convertEnabled, modifier = Modifier.weight(1f)) {
            Icon(imageVector = Icons.Filled.SwapHoriz, contentDescription = null)
            Spacer(modifier = Modifier.width(spacing))
            Text(text = stringResource(R.string.convert))
        }
    }
}
