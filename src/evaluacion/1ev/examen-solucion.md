---
layout: doc
title: "Examen · 1.ª evaluación · Solución"
description: "Solución del examen de la 1.ª evaluación de PMDM, con retroalimentación y rúbrica"
sidebar: true
outline: [2, 3]
aside: true
---

# Examen · 1.ª evaluación · Solución

::: tip-box Cómo usar esta solución
Repasa el [examen](./examen) con esta página. Cada pregunta de la parte A explica por qué cada opción es correcta o incorrecta. La parte B incluye una solución posible, las aclaraciones que se tuvieron en cuenta al corregir y la rúbrica.
:::

## Ponderación por resultado de aprendizaje

| RA · CE | Descripción | Parte A (preguntas) | Parte B (apartados) | Puntos |
|---|---|---|---|---|
| RA1 · a | Limitaciones de la ejecución en dispositivos móviles | 3 | — | 0,3 |
| RA1 · b | Tecnologías de desarrollo para dispositivos móviles | 4 | — | 0,4 |
| RA1 · d | Configuraciones que clasifican los dispositivos | 2 | — | 0,2 |
| RA1 · e | Perfiles que relacionan dispositivo y aplicación | 1 | B3 | 1,6 |
| RA2 · a | Estructura de clases necesaria para la aplicación | 18 | B1 | 3,3 |
| RA2 · b | Clases que modelan ventanas, controles y eventos | 2 | B2 | 2,2 |
| RA2 · g | Pruebas de interacción usuario-aplicación en emuladores | — | B4 | 1 |
| RA2 · i | Documentación de los procesos de desarrollo | — | B5 | 1 |
| | | | **Total** | **10** |

Los apartados prácticos también evidencian criterios secundarios: B2 → RA1 g (modificar una app existente); B3 → RA2 b; B4 → RA1 h; B5 → RA1 g.

## Parte A · Plantilla de respuestas

| Nº | Pregunta | Bloque | RA · CE | Respuesta |
|---|---|---|---|---|
| 1 | Ventaja de las multiplataforma | Tipos de aplicaciones | RA1 · b | **b** |
| 2 | Ventaja de una app nativa | Tipos de aplicaciones | RA1 · a | **d** |
| 3 | React Native | Tipos de aplicaciones | RA1 · b | **c** |
| 4 | Desarrollo nativo para Apple | Tipos de aplicaciones | RA1 · b | **a** |
| 5 | Capa HAL | Arquitectura: de Dalvik a ART | RA1 · b | **d** |
| 6 | Aislamiento de las apps | Arquitectura: de Dalvik a ART | RA1 · a | **d** |
| 7 | Compilación AOT | Arquitectura: de Dalvik a ART | RA1 · a | **b** |
| 8 | Fragmentación: iOS frente a Android | Fragmentación | RA1 · d | **a** |
| 9 | Elegir el SDK mínimo | Fragmentación | RA1 · d | **d** |
| 10 | Bibliotecas de compatibilidad | Fragmentación | RA1 · e | **c** |
| 11 | Tipo de una llamada segura | Null safety | RA2 · a | **b** |
| 12 | Elvis con String | Null safety | RA2 · a | **b** |
| 13 | ¿Dónde salta la excepción? | Null safety | RA2 · a | **a** |
| 14 | Llamadas seguras encadenadas | Null safety | RA2 · a | **c** |
| 15 | Elvis con return | Null safety | RA2 · a | **c** |
| 16 | Smart cast con is | Null safety | RA2 · a | **c** |
| 17 | Funciones que usan it | Funciones de alcance | RA2 · a | **d** |
| 18 | apply en una cadena | Funciones de alcance | RA2 · a | **b** |
| 19 | run | Funciones de alcance | RA2 · a | **a** |
| 20 | also con println | Funciones de alcance | RA2 · a | **b** |
| 21 | takeIf | Funciones de alcance | RA2 · a | **a** |
| 22 | Elegir la función de alcance | Funciones de alcance | RA2 · a | **d** |
| 23 | Pasar una lambda | Lambdas | RA2 · a | **a** |
| 24 | Función que devuelve una lambda | Lambdas | RA2 · a | **a** |
| 25 | return en forEach | Lambdas | RA2 · a | **b** |
| 26 | Tipo función nulable | Lambdas | RA2 · b | **c** |
| 27 | Lambdas en Compose | Lambdas | RA2 · b | **d** |
| 28 | Lambda con receptor en apply | Lambdas | RA2 · a | **d** |
| 29 | when exhaustivo | Particularidades de Kotlin | RA2 · a | **c** |
| 30 | Igualdad en data class | Particularidades de Kotlin | RA2 · a | **b** |

**Cálculo:** nota A = aciertos × 0,1 − errores × 0,025 (mínimo 0).

## Parte A · Respuestas con retroalimentación

### UP01 · Tipos de aplicaciones

#### 1. Ventaja de las multiplataforma <Badge type="tip" text="RA1 · b" />

¿Cuál de estas es una **ventaja** de las aplicaciones **multiplataforma**?

**Respuesta correcta: b)** Reutilización de código: la aplicación se desarrolla una sola vez y se compila para varias plataformas.

::: tip Retroalimentación
Multiplataforma: reutilización de código, compatibilidad, curva de aprendizaje corta, rentabilidad y misma interfaz.
:::

- ❌ **a)** Esa es una ventaja de las nativas.
- ✅ **b)** Correcto. Es su ventaja principal.
- ❌ **c)** Al contrario: las capas extra empeoran el rendimiento.
- ❌ **d)** Publicar puede ser costoso (por ejemplo, un Mac para la App Store).

#### 2. Ventaja de una app nativa <Badge type="tip" text="RA1 · a" />

Explora usará ubicación, cámara, sensores y Bluetooth. ¿Qué **ventaja** le ofrece desarrollarse como aplicación nativa?

**Respuesta correcta: d)** Acceso directo y completo al hardware y a las APIs, con mejor rendimiento y las novedades del sistema disponibles desde el primer momento.

::: tip Retroalimentación
Nativa: rendimiento y acceso completo al hardware, a costa de un código por plataforma.
:::

- ❌ **a)** Esa es la ventaja de las tecnologías multiplataforma.
- ❌ **b)** Los permisos son obligatorios igualmente.
- ❌ **c)** Eso es propio de las PWA.
- ✅ **d)** Correcto. Es la razón principal para elegir nativa en apps que usan mucho el hardware.

#### 3. React Native <Badge type="tip" text="RA1 · b" />

Según la tabla de tecnologías de desarrollo, ¿en qué lenguaje se programa con **React Native**, de Meta?

**Respuesta correcta: c)** JavaScript o TypeScript.

::: tip Retroalimentación
React Native e Ionic → JavaScript/TypeScript · Flutter → Dart · .NET MAUI y Unity → C#.
:::

- ❌ **a)** Dart es el lenguaje de Flutter.
- ❌ **b)** C# es el lenguaje de .NET MAUI y de Unity.
- ✅ **c)** Correcto. Igual que Ionic.
- ❌ **d)** Swift es un lenguaje nativo de Apple.

#### 4. Desarrollo nativo para Apple <Badge type="tip" text="RA1 · b" />

¿Con qué IDE y lenguajes se desarrollan las aplicaciones **nativas** para dispositivos **Apple**?

**Respuesta correcta: a)** Xcode, con Objective-C o Swift.

::: tip Retroalimentación
Nativa = herramientas del fabricante: Android Studio (Java, Kotlin) para Android; Xcode (Objective-C, Swift) para Apple.
:::

- ✅ **a)** Correcto. Es la herramienta del fabricante, Apple.
- ❌ **b)** Son las herramientas nativas de Android.
- ❌ **c)** Unity es una herramienta multiplataforma.
- ❌ **d)** Flutter es una herramienta multiplataforma.

### UP01 · Arquitectura: de Dalvik a ART

#### 5. Capa HAL <Badge type="tip" text="RA1 · b" />

¿Qué función cumple la **capa de abstracción de hardware (HAL)**?

**Respuesta correcta: d)** Ofrece interfaces estándar para que el framework use el hardware (cámara, Bluetooth, sensores) sin depender de cómo lo implementa cada fabricante.

::: tip Retroalimentación
HAL: puente estándar entre el framework y el hardware de cada fabricante.
:::

- ❌ **a)** Eso lo hace ART.
- ❌ **b)** Eso es el núcleo Linux.
- ❌ **c)** Eso es el framework de APIs Java.
- ✅ **d)** Correcto. Cada fabricante implementa la HAL para su hardware, y el resto del sistema no cambia.

#### 6. Aislamiento de las apps <Badge type="tip" text="RA1 · a" />

Entre las características de Android está un **nivel de seguridad aceptable**. ¿En qué se basa?

**Respuesta correcta: d)** En que cada aplicación se ejecuta «dentro de una caja» (sandbox), aislada del resto de aplicaciones.

::: tip Retroalimentación
Sandbox: cada app en su propia caja, aislada del resto.
:::

- ❌ **a)** Al contrario: cada app está aislada.
- ❌ **b)** Las apps Android se ejecutan sobre ART, no en el navegador.
- ❌ **c)** En Android también se pueden instalar .apk descargados de internet.
- ✅ **d)** Correcto. Así lo describen los apuntes.

#### 7. Compilación AOT <Badge type="tip" text="RA1 · a" />

ART compila el DEX bytecode **de forma anticipada (AOT)**, durante la instalación. ¿Qué consecuencia tiene frente a Dalvik?

**Respuesta correcta: b)** La instalación tarda más y consume más recursos, pero la ejecución posterior es mucho más rápida.

::: tip Retroalimentación
Dalvik: JIT, al ejecutar. ART: AOT, al instalar (instalación más lenta, ejecución más rápida).
:::

- ❌ **a)** Es justo al revés.
- ✅ **b)** Correcto. Es el intercambio que explican los apuntes.
- ❌ **c)** ART sigue partiendo del DEX bytecode del .apk.
- ❌ **d)** Eso describe la compilación JIT de Dalvik.

### UP01 · Fragmentación

#### 8. Fragmentación: iOS frente a Android <Badge type="tip" text="RA1 · d" />

Según la comparativa entre iOS y Android, ¿por qué **Android tiene mucha más fragmentación** que iOS?

**Respuesta correcta: a)** Porque en Android las versiones disponibles para un dispositivo dependen de muchos factores, como sus características o el fabricante; en iOS la última versión se mantiene durante mucho tiempo.

::: tip Retroalimentación
iOS: ecosistema cerrado, poca fragmentación. Android: muchos fabricantes y hardware distinto, mucha fragmentación.
:::

- ✅ **a)** Correcto. Es lo que recoge la comparativa.
- ❌ **b)** Falso: iOS se actualiza durante muchos años (iOS 15 llegó al iPhone 6s).
- ❌ **c)** Al contrario: cualquier fabricante puede comercializar un dispositivo con Android.
- ❌ **d)** El lenguaje no influye en las versiones del sistema.

#### 9. Elegir el SDK mínimo <Badge type="tip" text="RA1 · d" />

¿Qué ocurre si se **sube** el nivel de API mínimo (*minSdk*) de una aplicación?

**Respuesta correcta: d)** Hay más funcionalidades disponibles, pero menos dispositivos compatibles.

::: tip Retroalimentación
minSdk alto → más funcionalidades, menos dispositivos. Se elige con la distribución acumulativa.
:::

- ❌ **a)** Es justo al revés.
- ❌ **b)** El minSdk decide en qué dispositivos se puede instalar la app.
- ❌ **c)** El minSdk no tiene que ver con el tamaño de la app.
- ✅ **d)** Correcto. Lo indica el recuadro «Elegir el SDK mínimo».

#### 10. Bibliotecas de compatibilidad <Badge type="tip" text="RA1 · e" />

Para desarrollar a pesar de la fragmentación existen las bibliotecas de compatibilidad **AndroidX**. ¿Qué permiten?

**Respuesta correcta: c)** Usar funcionalidades modernas en versiones antiguas de Android.

::: tip Retroalimentación
AndroidX: funcionalidades modernas también en versiones antiguas.
:::

- ❌ **a)** Las bibliotecas no controlan a los fabricantes.
- ❌ **b)** No tienen relación con iOS.
- ✅ **c)** Correcto. Así lo explican los apuntes.
- ❌ **d)** La versión del sistema la decide el fabricante.

### UP02 · Null safety

#### 11. Tipo de una llamada segura <Badge type="tip" text="RA2 · a" />

¿De qué tipo es `n`?

```kotlin
val s: String? = "Kotlin"
val n = s?.length
```

**Respuesta correcta: b)** `Int?`

::: tip Retroalimentación
`x?.propiedad` → tipo de la propiedad + `?`.
:::

- ❌ **a)** El compilador no sabe que `s` no es null: el resultado de `?.` es nulable.
- ✅ **b)** Correcto. Una llamada segura siempre puede devolver null, aunque aquí valga 6.
- ❌ **c)** `length` es un número.
- ❌ **d)** La llamada segura es correcta sobre un tipo nulable.

#### 12. Elvis con String <Badge type="tip" text="RA2 · a" />

¿Qué imprime este código?

```kotlin
val ciudad: String? = null
val texto = ciudad ?: "Desconocida"
println(texto.length)
```

**Respuesta correcta: b)** `11`

::: tip Retroalimentación
Tras `?:` con un valor no nulo, el resultado ya no es nulable.
:::

- ❌ **a)** Elvis sustituye el null por "Desconocida".
- ✅ **b)** Correcto. `texto` vale "Desconocida" (11 letras) y es de tipo `String`, así que `length` compila.
- ❌ **c)** `texto` nunca es null.
- ❌ **d)** La cadena tiene 11 caracteres.

#### 13. ¿Dónde salta la excepción? <Badge type="tip" text="RA2 · a" />

¿Qué línea lanza `NullPointerException`?

```kotlin
val a: String? = null
println(a?.length)    // 1
println(a ?: "x")     // 2
println(a!!.length)   // 3
```

**Respuesta correcta: a)** La línea 3.

::: tip Retroalimentación
Solo `!!` puede devolver el NullPointerException; `?.` y `?:` lo evitan.
:::

- ✅ **a)** Correcto. `!!` lanza la excepción cuando el valor es null.
- ❌ **b)** La llamada segura imprime null sin excepción.
- ❌ **c)** Elvis imprime "x".
- ❌ **d)** `a!!` con `a` null lanza `NullPointerException`.

#### 14. Llamadas seguras encadenadas <Badge type="tip" text="RA2 · a" />

Si `alumno` no es null pero su propiedad `direccion` es null, ¿qué vale `alumno?.direccion?.ciudad`?

**Respuesta correcta: c)** `null`, sin lanzar ninguna excepción.

::: tip Retroalimentación
Las llamadas seguras encadenadas sustituyen a una cascada de `if (x != null)`.
:::

- ❌ **a)** Las llamadas seguras evitan la excepción.
- ❌ **b)** Kotlin no inventa valores: devuelve null.
- ✅ **c)** Correcto. En cuanto un eslabón es null, toda la expresión vale null.
- ❌ **d)** Sí se pueden encadenar.

#### 15. Elvis con return <Badge type="tip" text="RA2 · a" />

¿De qué tipo es `destino` después de esta línea?

```kotlin
fun enviar(email: String?) {
    val destino = email ?: return
    // …
}
```

**Respuesta correcta: c)** `String` (no nulable).

::: tip Retroalimentación
`valor ?: return` es una forma idiomática de salir pronto si falta un dato.
:::

- ❌ **a)** El caso null sale de la función, así que `destino` nunca es null.
- ❌ **b)** `return` es de tipo Nothing, pero el resultado de la expresión es String.
- ✅ **c)** Correcto. Si `email` fuera null, la función ya habría terminado con `return`.
- ❌ **d)** `destino` guarda el email.

#### 16. Smart cast con is <Badge type="tip" text="RA2 · a" />

¿Qué imprime este código?

```kotlin
fun describir(x: Any) = when (x) {
    is Int -> x + 1
    is String -> x.length
    else -> 0
}
println(describir("Hola") + describir(4))
```

**Respuesta correcta: c)** `9`

::: tip Retroalimentación
`is` también provoca smart cast dentro de la rama.
:::

- ❌ **a)** También se suma la longitud de "Hola".
- ❌ **b)** Al 4 se le suma 1 en la primera rama.
- ✅ **c)** Correcto. "Hola" → 4 letras; 4 → 4 + 1 = 5; total 9.
- ❌ **d)** Tras `is Int` o `is String`, el smart cast permite usar `x` como ese tipo.

### UP02 · Funciones de alcance

#### 17. Funciones que usan it <Badge type="tip" text="RA2 · a" />

¿Qué funciones de alcance reciben el objeto como **`it`**?

**Respuesta correcta: d)** `let` y `also`

::: tip Retroalimentación
it: `let`, `also` · this: `run`, `with`, `apply`.
:::

- ❌ **a)** Usan `this`: reciben una lambda con receptor.
- ❌ **b)** Ambas usan `this`.
- ❌ **c)** `run` usa `this`.
- ✅ **d)** Correcto. Reciben una lambda normal con el objeto como parámetro.

#### 18. apply en una cadena <Badge type="tip" text="RA2 · a" />

¿Qué valor tiene `n`?

```kotlin
val n = mutableListOf(1, 2).apply { add(3) }.size
```

**Respuesta correcta: b)** `3`

::: tip Retroalimentación
`apply` devuelve el objeto: se puede seguir encadenando.
:::

- ❌ **a)** `add(3)` se ejecuta antes de leer `size`.
- ✅ **b)** Correcto. `apply` devuelve la lista, ya con el 3 añadido.
- ❌ **c)** `add` devuelve true, pero `apply` devuelve la lista.
- ❌ **d)** Es una cadena válida.

#### 19. run <Badge type="tip" text="RA2 · a" />

¿Qué valor tiene `r`?

```kotlin
val r = listOf(1, 2, 3).run { sum() * 2 }
```

**Respuesta correcta: a)** `12`

::: tip Retroalimentación
`run` = calcular algo a partir del objeto (que es `this`).
:::

- ✅ **a)** Correcto. Dentro de `run`, la lista es `this`: (1 + 2 + 3) × 2.
- ❌ **b)** Falta multiplicar por 2.
- ❌ **c)** No se transforma cada elemento: se calcula la suma.
- ❌ **d)** `run` devuelve el resultado de la lambda.

#### 20. also con println <Badge type="tip" text="RA2 · a" />

¿Qué ocurre al ejecutar esta línea?

```kotlin
val x = 5.also { println(it * 2) }
```

**Respuesta correcta: b)** Imprime 10 y `x` vale 5.

::: tip Retroalimentación
`also` se lee como «y además»: hace algo y devuelve el objeto sin cambios.
:::

- ❌ **a)** `also` no devuelve el resultado de la lambda.
- ✅ **b)** Correcto. `also` ejecuta la acción extra y devuelve el objeto original.
- ❌ **c)** Se imprime `it * 2`.
- ❌ **d)** El bloque se ejecuta siempre.

#### 21. takeIf <Badge type="tip" text="RA2 · a" />

¿Qué valor tiene `alias`?

```kotlin
val alias = "  ".trim().takeIf { it.isNotEmpty() } ?: "Anónimo"
```

**Respuesta correcta: a)** `"Anónimo"`

::: tip Retroalimentación
`takeIf { condición }` → el objeto si se cumple; si no, null.
:::

- ✅ **a)** Correcto. Tras `trim()` la cadena queda vacía, `takeIf` devuelve null y Elvis pone el valor por defecto.
- ❌ **b)** `takeIf` devuelve null si no se cumple la condición.
- ❌ **c)** `trim()` elimina los espacios.
- ❌ **d)** El operador Elvis sustituye el null.

#### 22. Elegir la función de alcance <Badge type="tip" text="RA2 · a" />

En una cadena de operaciones sobre una lista, quieres **mostrar en Logcat cuántos elementos hay en un punto intermedio**, sin cambiar lo que fluye por la cadena. ¿Qué función usas?

**Respuesta correcta: d)** `also`

::: tip Retroalimentación
Acción extra sin alterar la cadena → `also`.
:::

- ❌ **a)** Devolvería el resultado de la lambda (por ejemplo, Unit) y rompería la cadena.
- ❌ **b)** También devuelve el resultado de la lambda.
- ❌ **c)** Puede devolver null: sirve para filtrar, no para registrar.
- ✅ **d)** Correcto. Ejecuta la acción extra y devuelve la misma lista, así que la cadena continúa igual.

### UP02 · Lambdas

#### 23. Pasar una lambda <Badge type="tip" text="RA2 · a" />

¿Qué imprime este código?

```kotlin
val f: (Int) -> Boolean = { it > 3 }
println(listOf(1, 5, 7).count(f))
```

**Respuesta correcta: a)** `2`

::: tip Retroalimentación
Una lambda guardada en una variable se pasa como cualquier otro valor.
:::

- ✅ **a)** Correcto. Cumplen la condición 5 y 7.
- ❌ **b)** Hay dos elementos mayores que 3.
- ❌ **c)** El 1 no cumple la condición.
- ❌ **d)** `count` devuelve un número; `filter` devolvería la lista.

#### 24. Función que devuelve una lambda <Badge type="tip" text="RA2 · a" />

¿Qué imprime este código?

```kotlin
fun multiplicador(n: Int): (Int) -> Int = { it * n }
println(multiplicador(3)(4))
```

**Respuesta correcta: a)** `12`

::: tip Retroalimentación
Las funciones pueden devolver lambdas, que recuerdan sus variables (closure).
:::

- ✅ **a)** Correcto. `multiplicador(3)` devuelve una función que multiplica por 3, y se aplica a 4.
- ❌ **b)** No se suma: se multiplica.
- ❌ **c)** Se aplica la función devuelta al 4.
- ❌ **d)** Si el resultado es una función, se puede llamar directamente.

#### 25. return en forEach <Badge type="tip" text="RA2 · a" />

¿Qué imprime este código?

```kotlin
fun buscar(l: List<Int>): Int {
    l.forEach { if (it > 2) return it }
    return -1
}
println(buscar(listOf(1, 3, 5)))
```

**Respuesta correcta: b)** `3`

::: tip Retroalimentación
`return` sin etiqueta dentro de `forEach` sale de la función; `return@forEach`, solo de la lambda.
:::

- ❌ **a)** La función termina con el primer elemento mayor que 2.
- ✅ **b)** Correcto. En `forEach`, que es inline, un `return` sin etiqueta sale de la función `buscar`.
- ❌ **c)** Ese valor solo se devuelve si ningún elemento es mayor que 2.
- ❌ **d)** La función devuelve un Int.

#### 26. Tipo función nulable <Badge type="tip" text="RA2 · b" />

Dada `var onFin: (() -> Unit)? = null`, ¿cuál es la forma **segura** de llamarla?

**Respuesta correcta: c)** `onFin?.invoke()`

::: tip Retroalimentación
Los callbacks opcionales de un composable suelen ser tipos función nulables.
:::

- ❌ **a)** No compila: `onFin` puede ser null.
- ❌ **b)** Compila, pero lanza `NullPointerException` si es null.
- ✅ **c)** Correcto. Solo se ejecuta si la función no es null.
- ❌ **d)** No compila sin la llamada segura.

#### 27. Lambdas en Compose <Badge type="tip" text="RA2 · b" />

En `Button(onClick = { contador++ }) { Text("Sumar") }`, ¿qué son los dos bloques entre llaves?

**Respuesta correcta: d)** Dos lambdas: la primera se ejecuta al pulsar; la segunda, pasada como lambda final, define el contenido del botón.

::: tip Retroalimentación
Evento → lambda (`onClick`). Contenido → lambda final (a menudo con receptor).
:::

- ❌ **a)** La segunda también es una lambda: Compose la ejecuta al componer el botón.
- ❌ **b)** Son funciones, no objetos Button.
- ❌ **c)** Es la lambda final: va fuera de los paréntesis y sin nombre.
- ✅ **d)** Correcto. Compose usa lambdas para los eventos y para el contenido.

#### 28. Lambda con receptor en apply <Badge type="tip" text="RA2 · a" />

¿Por qué podemos escribir `alias` sin `perfil.` delante?

```kotlin
val perfil = Perfil().apply {
    alias = "ana"
    nivel = 3
}
```

**Respuesta correcta: d)** Porque `apply` recibe una lambda con receptor (`Perfil.() -> Unit`): dentro, el objeto es `this` y sus miembros se usan directamente.

::: tip Retroalimentación
Lambda con receptor: `T.() -> R` → dentro, `this` es T.
:::

- ❌ **a)** Es una propiedad del objeto Perfil.
- ❌ **b)** Se modifica el propio objeto, no una copia.
- ❌ **c)** Con `apply` el objeto es `this`; `it` sería con `also`.
- ✅ **d)** Correcto. Es el mismo mecanismo que usan las funciones de Compose.

### UP02 · Particularidades de Kotlin

#### 29. when exhaustivo <Badge type="tip" text="RA2 · a" />

¿Qué afirmación es correcta sobre este código?

```kotlin
enum class Dificultad { FACIL, MEDIA, DIFICIL }
fun color(d: Dificultad) = when (d) {
    Dificultad.FACIL -> "verde"
    Dificultad.MEDIA -> "naranja"
    Dificultad.DIFICIL -> "rojo"
}
println(color(Dificultad.MEDIA))
```

**Respuesta correcta: c)** Imprime `naranja`; no hace falta `else` porque el `when` cubre todos los valores del enum.

::: tip Retroalimentación
`when` como expresión con enum o sealed: exhaustivo sin `else`.
:::

- ❌ **a)** Con un enum cubierto por completo, `else` no es necesario.
- ❌ **b)** Se devuelve el texto de la rama.
- ✅ **c)** Correcto. Y si se añade un valor nuevo al enum, el compilador obligará a actualizar el `when`.
- ❌ **d)** El compilador marcaría el `when` como no exhaustivo.

#### 30. Igualdad en data class <Badge type="tip" text="RA2 · a" />

¿Qué imprime este código?

```kotlin
data class P(val x: Int)
class C(val x: Int)
println("${P(1) == P(1)} ${C(1) == C(1)}")
```

**Respuesta correcta: b)** `true false`

::: tip Retroalimentación
`data class` genera `equals`, `hashCode`, `toString` y `copy`.
:::

- ❌ **a)** La data class compara contenido.
- ✅ **b)** Correcto. La data class genera `equals` que compara el contenido; la clase normal compara la referencia.
- ❌ **c)** Una clase normal compara si es el mismo objeto.
- ❌ **d)** Es justo al revés.

## Parte B · Solución de la práctica

La solución parte del [proyecto de referencia de la fase 1](../../proyecto/ejercicios/fase-1-solucion) (`es.dam.explora`). Cada alumno lo habrá resuelto sobre su propio modelo: lo que se evalúa es el concepto, no que el código coincida.

::: info-box Aclaraciones aplicadas en la corrección
- **Proyecto de partida.** Se podía trabajar sobre el proyecto propio o sobre el proyecto de referencia.
- **Criterio de orden.** En clase se acordó no implementar los retos ni las puntuaciones, y durante el examen se aclaró que bastaba con **ordenar alfabéticamente**. Por eso solo se exige el criterio por nombre: en B1, en B2 y en la captura de B4, que debe mostrar la lista ordenada alfabéticamente con «Solo pendientes» marcado. Cada uno podía adaptar el `enum` como quisiera. El orden por puntos de esta solución es un extra.
- **Visitados guardados como ids.** Si tu proyecto guarda los visitados en un conjunto de ids (`Set<Int>`) con `rememberSaveable`, como se recomendó en la corrección de la fase 1, vale cualquier versión equivalente de `pendientes()`, como `pendientes(idsVisitados)` o un filtro con `it.id !in idsVisitados`.
- **Cómo se ordena.** No se tiene en cuenta el método usado para ordenar (`sortedBy`, `sortedWith`, `compareBy`…). Se valoran el `enum` con su texto, la función con `when` sin `else` y que la interfaz cambie de criterio.
:::

### B1 · Modelo de datos (1,5 puntos) <Badge type="tip" text="RA2 · a" />

```kotlin [data/Modelo.kt]
import androidx.annotation.StringRes
import es.dam.explora.R

enum class Orden(@StringRes val etiqueta: Int) {
    NOMBRE(R.string.orden_nombre),
    PUNTOS(R.string.orden_puntos)
}

/** Devuelve una lista nueva ordenada según el criterio; no modifica la original. */
fun List<Lugar>.ordenar(orden: Orden): List<Lugar> = when (orden) {
    Orden.NOMBRE -> sortedBy { it.nombre }
    Orden.PUNTOS -> sortedByDescending { it.puntos }
}

fun List<Lugar>.pendientes(): List<Lugar> = filter { !it.visitado }
```

El `when` no necesita `else` porque cubre todos los valores del `enum`. Si se añade un criterio nuevo, el compilador obligará a tratarlo.

**Comprobación** con los datos de referencia, ordenando por puntos: primero Castillo de Peñíscola (60), luego L'Albufera (55) y Castillo de Sagunto (50), y después el resto, con 40.

### B2 · Interfaz (2 puntos) <Badge type="tip" text="RA2 · b" />

```kotlin [ui/PantallaLugares.kt]
private const val TAG = "Explora"

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaLugares(modifier: Modifier = Modifier) {
    val lugares = remember { lugaresEjemplo.toMutableStateList() }
    var busqueda by rememberSaveable { mutableStateOf("") }
    var soloPendientes by rememberSaveable { mutableStateOf(false) }
    var orden by rememberSaveable { mutableStateOf(Orden.NOMBRE) }

    // Lista visible: se CALCULA a partir del estado en cada recomposición.
    val mostrados = lugares
        .filter {
            it.nombre.contains(busqueda, ignoreCase = true) ||
                it.ciudad.contains(busqueda, ignoreCase = true)
        }
        .let { if (soloPendientes) it.pendientes() else it }
        .ordenar(orden)

    Scaffold(
        modifier = modifier,
        topBar = { TopAppBar(title = { Text(stringResource(R.string.app_name)) }) }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            CampoBusqueda(valor = busqueda, onValorChange = { busqueda = it })

            Row(verticalAlignment = Alignment.CenterVertically) {
                Checkbox(checked = soloPendientes, onCheckedChange = { soloPendientes = it })
                Text(stringResource(R.string.solo_pendientes))
            }

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Orden.entries.forEach { criterio ->
                    Button(
                        onClick = {
                            orden = criterio
                            Log.i(TAG, "Orden: $criterio · ${mostrados.size} lugares mostrados")
                        },
                        enabled = orden != criterio
                    ) {
                        Text(stringResource(criterio.etiqueta))
                    }
                }
            }

            Text(
                text = pluralStringResource(R.plurals.mostrando_lugares, mostrados.size, mostrados.size),
                style = MaterialTheme.typography.labelLarge
            )

            if (mostrados.isEmpty()) {
                Text(stringResource(R.string.sin_lugares), style = MaterialTheme.typography.bodyLarge)
            } else {
                ListaLugares(
                    lugares = mostrados,
                    onVisitadoChange = { lugar, marcado ->
                        val i = lugares.indexOfFirst { it.id == lugar.id }
                        if (i >= 0) lugares[i] = lugar.copy(visitado = marcado)
                    }
                )
            }
        }
    }
}
```

Claves que debe respetar la solución:
- **Lista calculada.** `mostrados` se calcula a partir del estado (lista, búsqueda, filtro y orden), con las funciones de extensión de B1 y un `let` para aplicar el filtro solo si está activo.
- **Estado que sobrevive al giro.** La búsqueda, el filtro y el orden usan `rememberSaveable`. Un `enum` se puede guardar en el `Bundle`.
- **Datos que no cambian.** Ordenar no cambia el número de lugares mostrados, así que el log puede usar `mostrados.size`.
- **Marcar visitado.** Se busca el lugar por `id` en la lista original, no por su posición en la lista ordenada.

### B3 · Recursos e idiomas (1,5 puntos) <Badge type="tip" text="RA1 · e" />

::: code-group
```xml [values/strings.xml]
<string name="solo_pendientes">Solo pendientes</string>
<string name="orden_nombre">Por nombre</string>
<string name="orden_puntos">Por puntos</string>
<string name="sin_lugares">No hay lugares que mostrar</string>
<plurals name="mostrando_lugares">
    <item quantity="one">Mostrando %d lugar</item>
    <item quantity="other">Mostrando %d lugares</item>
</plurals>
```

```xml [values-en/strings.xml]
<string name="solo_pendientes">Only pending</string>
<string name="orden_nombre">By name</string>
<string name="orden_puntos">By points</string>
<string name="sin_lugares">No places to show</string>
<plurals name="mostrando_lugares">
    <item quantity="one">Showing %d place</item>
    <item quantity="other">Showing %d places</item>
</plurals>
```

```xml [values-ca/strings.xml]
<string name="solo_pendientes">Només pendents</string>
<string name="orden_nombre">Per nom</string>
<string name="orden_puntos">Per punts</string>
<string name="sin_lugares">No hi ha llocs per mostrar</string>
<plurals name="mostrando_lugares">
    <item quantity="one">Es mostra %d lloc</item>
    <item quantity="other">Es mostren %d llocs</item>
</plurals>
```
:::

### B4 · Pruebas y depuración (1 punto) <Badge type="tip" text="RA2 · g" />

```kotlin [ui/PantallaLugares.kt]
@Preview(name = "Fuente grande", fontScale = 1.5f, showBackground = true)
@Composable
private fun PantallaFuenteGrandePreview() {
    ExploraTheme { PantallaLugares() }
}
```

Lo que debe verse en Logcat, filtrando con `package:mine tag:Explora level:info`:

```
I  Orden: PUNTOS · 6 lugares mostrados
I  Orden: NOMBRE · 6 lugares mostrados
```

En la captura tras girar, el orden, el filtro y la búsqueda se mantienen, pero los lugares marcados se pierden: es la limitación conocida.

### B5 · Documentación (1 punto) <Badge type="tip" text="RA2 · i" />

Respuestas esperadas en `CAMBIOS.md`:

1. **Archivos modificados o creados:**
   - `Modelo.kt`: `Orden`, `ordenar` y `pendientes`.
   - `PantallaLugares.kt`: estados nuevos, filtro, botones, contador, log y preview.
   - Los tres `strings.xml`.
2. **Por qué la lista se calcula.** La lista mostrada depende por completo de otros estados. Si se guardara aparte, habría que actualizarla a mano cada vez que cambiara la búsqueda, el filtro, el orden o un lugar, con riesgo de que se desincronizara. Al calcularla, Compose la recalcula sola al recomponer: hay una única fuente de verdad.
3. **Qué pasa al girar.**
   - La búsqueda, el filtro y el orden se conservan, porque `rememberSaveable` los guarda en el `Bundle` cuando la Activity se destruye y se recrea.
   - Las casillas de visitado se pierden, porque la lista usa `remember`, que vive solo mientras existe la Activity. Se resolverá con un `ViewModel`.

### Cómo se califica la parte práctica

Cada apartado se valora con la escala 0-4 del módulo y se convierte de forma proporcional a su peso: **nota del apartado = peso × nivel / 4**. Por ejemplo, un nivel 3 en B2 (2 puntos) vale 1,5 puntos.

| Nivel | Significado general |
|---|---|
| 0 | No entregado o sin relación con lo solicitado. |
| 1 | Incompleto o incorrecto: no compila, o faltan elementos esenciales. |
| 2 | Correcto y completo, pero sin justificar las decisiones. |
| 3 | Correcto, completo y justificado (en `CAMBIOS.md` o con comentarios en el código). |
| 4 | Además, coherente con el resto del proyecto (nombres, estilo, tema, idiomas) y bien comunicado. |

El nivel 2 es el mínimo para considerar superado un apartado.


| Apartado | Nivel 2 (mínimo) | Nivel 3 | Nivel 4 |
|---|---|---|---|
| B1 · Modelo | `enum` con texto y las dos funciones de extensión correctas. | `when` sin `else`, y explica por qué es exhaustivo. | Funciones sin efectos secundarios (devuelven listas nuevas); estilo coherente con el modelo. |
| B2 · Interfaz | Filtro, botones de orden y contador que funcionan combinados con la búsqueda. | Botón activo desactivado, mensaje sin resultados y el estado se conserva al girar. | Lista calculada sin estado duplicado; marcar visitado funciona con la lista ordenada (por `id`). |
| B3 · Recursos | Todos los textos nuevos en recursos y en todos los idiomas. | `plurals` correcto y criterios traducidos. | Ningún aviso de Lint por textos fijos; traducciones naturales. |
| B4 · Pruebas | Log y preview funcionan; al menos dos capturas. | Las tres capturas, que muestran lo que se pide. | Pruebas adicionales comentadas (modo oscuro, tablet, otro idioma). |
| B5 · Documentación | Lista de cambios. | Responde de forma razonada a las preguntas 2 y 3. | Clara, bien organizada y con capturas integradas. |

