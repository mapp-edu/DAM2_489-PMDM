---
layout: doc
title: "Solución Actividad 2 — Conversor"
sidebar: true
outline: [2, 3]
aside: true
---

<script setup>
import { withBase } from 'vitepress'
</script>

# ✅ Solución Actividad 2 — Conversor

Solución de referencia de la [Actividad 2](./#actividad-2) del boletín. Hay muchas soluciones correctas: úsala para **comparar** con la tuya después de intentarlo, no para copiarla.

::: tip-box Descarga
Proyecto completo: <a :href="withBase('/descargas/up04/soluciones-up04-actividad-2.zip')" download>soluciones-up04-actividad-2.zip</a>. Descomprímelo y, en Android Studio, elige **File → Open** y selecciona la carpeta `ConverterTuNombre`. Al sincronizar, Android Studio descarga Gradle; si tu versión es más reciente, acepta la actualización que propone el *AGP Upgrade Assistant*.
:::

Paquete: `com.tunombretuapellido.converter` · SDK mínimo: API 28.

## Claves de la solución

- `model/NumberConverter.kt`:
  - `ConversionMode` con la base de entrada y de salida; `fromSwitch(toBinary)` traduce el Boolean del `Switch`.
  - `validate` devuelve `EMPTY`, `INVALID_DIGITS` o `TOO_LARGE` (no cabe en un `Long`), o `null` si es válido. `convert` devuelve `ConversionResult.Success` o `Failure` (una `sealed interface`).
  - Los ceros a la izquierda se aceptan («0101» → 5). No se admiten signos ni decimales.
- Interfaz guiada, como sugiere el boletín:
  - `KeyboardType.Number` y `ImeAction.Done` (al pulsar la tecla de acción se convierte).
  - `isError` + `supportingText`: si no hay error, el texto de apoyo dice qué cifras admite el sentido elegido; si lo hay, explica el problema. Con el campo vacío no se marca error.
  - **Convertir** se desactiva mientras la entrada no es válida y **Borrar** mientras no hay nada que borrar.
- El error **no es un estado**: se calcula en cada recomposición a partir de la entrada y del sentido. Al cambiar el `Switch` o la entrada se borra el resultado, para que nunca se muestre el de otro número.
- El `Switch` tiene una etiqueta a cada lado (*A decimal* · *A binario*) y la activa va en negrita.

## Comprueba tu versión

| Prueba | Resultado esperado |
|:---|:---|
| Escribir `102` en modo «A decimal» | Error: un binario solo tiene ceros y unos; **Convertir** desactivado |
| Escribir `-5`, `3.5` o letras con teclado físico | Error de cifras no válidas |
| Número decimal de 20 cifras | Error: número demasiado grande (sin excepción) |
| Cambiar el `Switch` después de convertir | El resultado anterior desaparece |

## Código

### `MainActivity.kt`

```kotlin [MainActivity.kt]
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
```

### `model/NumberConverter.kt`

```kotlin [model/NumberConverter.kt]
package com.tunombretuapellido.converter.model

/** Sentido de la conversión. */
enum class ConversionMode(val inputRadix: Int, val outputRadix: Int) {
    DECIMAL_TO_BINARY(inputRadix = 10, outputRadix = 2),
    BINARY_TO_DECIMAL(inputRadix = 2, outputRadix = 10);

    companion object {
        /** El `Switch` de la pantalla guarda un Boolean: activado significa «a binario». */
        fun fromSwitch(toBinary: Boolean) = if (toBinary) DECIMAL_TO_BINARY else BINARY_TO_DECIMAL
    }
}

/** Motivos por los que una entrada no se puede convertir. */
enum class InputError { EMPTY, INVALID_DIGITS, TOO_LARGE }

/** Resultado de una conversión: el número convertido o el motivo del error. */
sealed interface ConversionResult {
    data class Success(val value: String) : ConversionResult
    data class Failure(val error: InputError) : ConversionResult
}

/**
 * Conversión entre decimal y binario de números enteros no negativos.
 *
 * No depende de Android: se prueba con JUnit en `app/src/test`. Se usa `Long`, así que el
 * mayor número admitido es `Long.MAX_VALUE` (63 unos en binario).
 */
object NumberConverter {

    /** Devuelve el error de [input] para [mode], o `null` si se puede convertir. */
    fun validate(input: String, mode: ConversionMode): InputError? {
        if (input.isEmpty()) return InputError.EMPTY
        val validDigits = when (mode) {
            ConversionMode.DECIMAL_TO_BINARY -> input.all { it in '0'..'9' }
            ConversionMode.BINARY_TO_DECIMAL -> input.all { it == '0' || it == '1' }
        }
        if (!validDigits) return InputError.INVALID_DIGITS
        // Si solo hay cifras válidas y aun así no cabe en un Long, es demasiado grande
        if (input.toLongOrNull(mode.inputRadix) == null) return InputError.TOO_LARGE
        return null
    }

    /** Convierte [input] según [mode]. Los ceros a la izquierda se ignoran («0101» → 5). */
    fun convert(input: String, mode: ConversionMode): ConversionResult {
        val error = validate(input, mode)
        if (error != null) return ConversionResult.Failure(error)
        val value = input.toLong(mode.inputRadix)
        return ConversionResult.Success(value.toString(mode.outputRadix))
    }
}
```

### `ui/screens/ConverterScreen.kt`

```kotlin [ui/screens/ConverterScreen.kt]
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
```

### `ui/components/AuthorCard.kt`

```kotlin [ui/components/AuthorCard.kt]
package com.tunombretuapellido.converter.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import com.tunombretuapellido.converter.R

/** Tarjeta con la foto tipo carné y el nombre del autor. */
@Composable
fun AuthorCard(name: String, modifier: Modifier = Modifier) {
    Card(modifier = modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.padding(dimensionResource(R.dimen.card_padding)),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.section_spacing))
        ) {
            Image(
                painter = painterResource(R.drawable.author_photo),
                contentDescription = stringResource(R.string.author_photo_description, name),
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(dimensionResource(R.dimen.photo_size))
                    .clip(CircleShape)
            )
            Text(text = name, style = MaterialTheme.typography.titleLarge)
        }
    }
}
```

### `ui/components/ConverterButtons.kt`

```kotlin [ui/components/ConverterButtons.kt]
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
```

### `ui/components/ModeSwitch.kt`

```kotlin [ui/components/ModeSwitch.kt]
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
```

### `ui/components/NumberInput.kt`

```kotlin [ui/components/NumberInput.kt]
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
```

### `ui/components/ResultCard.kt`

```kotlin [ui/components/ResultCard.kt]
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
```

## Tests unitarios

La lógica del paquete `model` no depende de Android, así que se prueba con JUnit sin emulador: clic derecho sobre la carpeta `test` → **Run 'Tests in ...'**.

```kotlin [NumberConverterTest.kt]
package com.tunombretuapellido.converter.model

import com.tunombretuapellido.converter.model.ConversionMode.BINARY_TO_DECIMAL
import com.tunombretuapellido.converter.model.ConversionMode.DECIMAL_TO_BINARY
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class NumberConverterTest {

    @Test
    fun decimalToBinary() {
        assertEquals(ConversionResult.Success("0"), NumberConverter.convert("0", DECIMAL_TO_BINARY))
        assertEquals(ConversionResult.Success("1010"), NumberConverter.convert("10", DECIMAL_TO_BINARY))
        assertEquals(ConversionResult.Success("11111111"), NumberConverter.convert("255", DECIMAL_TO_BINARY))
    }

    @Test
    fun binaryToDecimal() {
        assertEquals(ConversionResult.Success("5"), NumberConverter.convert("101", BINARY_TO_DECIMAL))
        assertEquals(ConversionResult.Success("5"), NumberConverter.convert("000101", BINARY_TO_DECIMAL))
        assertEquals(ConversionResult.Success("255"), NumberConverter.convert("11111111", BINARY_TO_DECIMAL))
    }

    @Test
    fun emptyInputIsAnError() {
        assertEquals(InputError.EMPTY, NumberConverter.validate("", DECIMAL_TO_BINARY))
        assertEquals(InputError.EMPTY, NumberConverter.validate("", BINARY_TO_DECIMAL))
    }

    @Test
    fun aTwoIsNotBinary() {
        assertEquals(InputError.INVALID_DIGITS, NumberConverter.validate("102", BINARY_TO_DECIMAL))
        assertNull(NumberConverter.validate("102", DECIMAL_TO_BINARY))
    }

    @Test
    fun lettersSignsAndDecimalsAreRejected() {
        listOf("12a", "-5", "3.5", "3,5", " 7").forEach { input ->
            assertEquals(input, InputError.INVALID_DIGITS, NumberConverter.validate(input, DECIMAL_TO_BINARY))
        }
    }

    @Test
    fun numbersThatDoNotFitInALongAreTooLarge() {
        assertNull(NumberConverter.validate(Long.MAX_VALUE.toString(), DECIMAL_TO_BINARY))
        assertEquals(InputError.TOO_LARGE, NumberConverter.validate("9223372036854775808", DECIMAL_TO_BINARY))
        assertEquals(InputError.TOO_LARGE, NumberConverter.validate("1".repeat(64), BINARY_TO_DECIMAL))
    }

    @Test
    fun switchValueSelectsTheMode() {
        assertEquals(DECIMAL_TO_BINARY, ConversionMode.fromSwitch(toBinary = true))
        assertEquals(BINARY_TO_DECIMAL, ConversionMode.fromSwitch(toBinary = false))
    }
}
```

## Recursos

::: code-group
```xml [values/strings.xml]
<resources>
    <string name="app_name" translatable="false">Conversor TuNombre</string>
    <!-- Cambia estos datos por los tuyos -->
    <string name="author_name" translatable="false">Tu Nombre Tu Apellido</string>
    <string name="author_photo_description">Foto de %1$s</string>

    <string name="to_decimal">A decimal</string>
    <string name="to_binary">A binario</string>

    <string name="decimal_number">Número decimal</string>
    <string name="binary_number">Número binario</string>
    <string name="hint_decimal">Solo cifras del 0 al 9, sin signo ni decimales</string>
    <string name="hint_binary">Solo ceros y unos</string>
    <string name="error_empty">Escribe un número</string>
    <string name="error_decimal_digits">Un número decimal solo puede tener cifras del 0 al 9</string>
    <string name="error_binary_digits">Un número binario solo puede tener ceros y unos</string>
    <string name="error_too_large">El número es demasiado grande</string>

    <string name="result_binary">Resultado en binario</string>
    <string name="result_decimal">Resultado en decimal</string>
    <string name="no_result" translatable="false">—</string>

    <string name="convert">Convertir</string>
    <string name="clear">Borrar</string>
</resources>
```
```xml [values/dimens.xml]
<resources>
    <dimen name="screen_padding">16dp</dimen>
    <dimen name="section_spacing">16dp</dimen>
    <dimen name="item_spacing">8dp</dimen>
    <dimen name="card_padding">16dp</dimen>
    <dimen name="photo_size">72dp</dimen>
</resources>
```
:::

## Gradle

Además de la plantilla *Empty Activity*, la solución necesita estas líneas:

::: code-group
```toml [gradle/libs.versions.toml]
androidx-material-icons-extended = { group = "androidx.compose.material", name = "material-icons-extended" }
```
```kotlin [app/build.gradle.kts]
    implementation(libs.androidx.material.icons.extended)
```
:::
