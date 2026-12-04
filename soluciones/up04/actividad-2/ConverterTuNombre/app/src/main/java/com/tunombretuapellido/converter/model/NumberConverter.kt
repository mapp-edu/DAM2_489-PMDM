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
