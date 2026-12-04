package com.tunombretuapellido.converter.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.tunombretuapellido.converter.R
import com.tunombretuapellido.converter.model.ConversionMode
import com.tunombretuapellido.converter.model.ConversionResult
import com.tunombretuapellido.converter.model.NumberConverter
import com.tunombretuapellido.converter.ui.components.AuthorCard
import com.tunombretuapellido.converter.ui.components.ConverterButtons
import com.tunombretuapellido.converter.ui.components.ModeSwitch
import com.tunombretuapellido.converter.ui.components.NumberInput
import com.tunombretuapellido.converter.ui.components.ResultCard
import com.tunombretuapellido.converter.ui.theme.ConverterTheme

/**
 * Pantalla del conversor. Guarda los tres estados (entrada, sentido y resultado) y los
 * reparte a componentes *stateless* (State Hoisting).
 *
 * El error de la entrada **no** es un estado: se calcula en cada recomposición a partir de la
 * entrada y del sentido, así nunca puede quedar desactualizado.
 */
@Composable
fun ConverterScreen(modifier: Modifier = Modifier) {
    var input by rememberSaveable { mutableStateOf("") }
    var toBinary by rememberSaveable { mutableStateOf(true) }
    var result by rememberSaveable { mutableStateOf("") }

    val mode = ConversionMode.fromSwitch(toBinary)
    val error = NumberConverter.validate(input, mode)

    fun convert() {
        val conversion = NumberConverter.convert(input, mode)
        if (conversion is ConversionResult.Success) result = conversion.value
    }

    Scaffold(modifier = modifier.fillMaxSize()) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(dimensionResource(R.dimen.screen_padding)),
            verticalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.section_spacing)),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            AuthorCard(name = stringResource(R.string.author_name))

            ModeSwitch(
                toBinary = toBinary,
                onToBinaryChange = {
                    toBinary = it
                    result = "" // el resultado anterior ya no corresponde al nuevo sentido
                }
            )

            NumberInput(
                value = input,
                mode = mode,
                // Con el campo vacío no se marca error: el usuario aún no ha escrito nada
                error = error.takeIf { input.isNotEmpty() },
                onValueChange = {
                    input = it.filterNot(Char::isWhitespace)
                    result = ""
                },
                onDone = { if (error == null) convert() }
            )

            ResultCard(result = result, mode = mode)

            ConverterButtons(
                convertEnabled = error == null,
                clearEnabled = input.isNotEmpty() || result.isNotEmpty(),
                onConvert = { convert() },
                onClear = {
                    input = ""
                    result = ""
                }
            )
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun ConverterScreenPreview() {
    ConverterTheme(dynamicColor = false) {
        ConverterScreen()
    }
}
