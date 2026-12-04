package com.tunombretuapellido.converter.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import com.tunombretuapellido.converter.R
import com.tunombretuapellido.converter.model.ConversionMode

/**
 * Muestra el resultado de la conversión, o un guion si todavía no se ha convertido.
 *
 * @param result número convertido; vacío si no hay resultado.
 */
@Composable
fun ResultCard(result: String, mode: ConversionMode, modifier: Modifier = Modifier) {
    val title = if (mode == ConversionMode.DECIMAL_TO_BINARY) R.string.result_binary else R.string.result_decimal
    ElevatedCard(modifier = modifier.fillMaxWidth()) {
        Column(
            modifier = Modifier.padding(dimensionResource(R.dimen.card_padding)),
            verticalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.item_spacing))
        ) {
            Text(text = stringResource(title), style = MaterialTheme.typography.labelLarge)
            Text(
                text = result.ifEmpty { stringResource(R.string.no_result) },
                style = MaterialTheme.typography.headlineMedium
            )
        }
    }
}
