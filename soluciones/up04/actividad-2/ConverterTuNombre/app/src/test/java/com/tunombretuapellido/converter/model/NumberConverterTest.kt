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
