package com.tunombretuapellido.profile.model

/**
 * Lógica de los mensajes pendientes. No depende de Android, así que se prueba con JUnit.
 */
object Messages {

    /** A partir de este valor el `Badge` muestra «99+» para no desbordarse. */
    const val MAX_BADGE = 99

    /** Texto que se muestra dentro del `Badge`. */
    fun badgeText(count: Int): String =
        if (count > MAX_BADGE) "$MAX_BADGE+" else count.toString()

    /** Suma un mensaje sin desbordar el `Int` (nunca pasa de `Int.MAX_VALUE`). */
    fun increment(count: Int): Int =
        if (count == Int.MAX_VALUE) count else count + 1
}
