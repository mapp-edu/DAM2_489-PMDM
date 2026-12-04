package com.tunombretuapellido.converter.ui.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import com.tunombretuapellido.converter.R
import com.tunombretuapellido.converter.model.ConversionMode
import com.tunombretuapellido.converter.model.InputError

/**
 * Campo para el número que se va a convertir.
 *
 * - `KeyboardType.Number` muestra el teclado numérico.
 * - `isError` y `supportingText` explican qué está mal; si no hay error, el texto de apoyo
 *   indica qué cifras admite el sentido elegido.
 *
 * @param error error que se debe mostrar, o `null`.
 * @param onDone se llama al pulsar la tecla de acción del teclado.
 */
@Composable
fun NumberInput(
    value: String,
    mode: ConversionMode,
    error: InputError?,
    onValueChange: (String) -> Unit,
    onDone: () -> Unit,
    modifier: Modifier = Modifier
) {
    val label = if (mode == ConversionMode.DECIMAL_TO_BINARY) R.string.decimal_number else R.string.binary_number
    val supporting = when (error) {
        null -> if (mode == ConversionMode.DECIMAL_TO_BINARY) R.string.hint_decimal else R.string.hint_binary
        InputError.EMPTY -> R.string.error_empty
        InputError.INVALID_DIGITS ->
            if (mode == ConversionMode.DECIMAL_TO_BINARY) R.string.error_decimal_digits else R.string.error_binary_digits
        InputError.TOO_LARGE -> R.string.error_too_large
    }
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(text = stringResource(label)) },
        supportingText = { Text(text = stringResource(supporting)) },
        isError = error != null,
        singleLine = true,
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number, imeAction = ImeAction.Done),
        keyboardActions = KeyboardActions(onDone = { onDone() }),
        modifier = modifier.fillMaxWidth()
    )
}
