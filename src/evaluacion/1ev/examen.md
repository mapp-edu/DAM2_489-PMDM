---
layout: doc
title: "Examen · 1.ª evaluación"
description: "Examen de la 1.ª evaluación de PMDM: test de teoría y práctica sobre el proyecto Explora"
sidebar: true
outline: [2, 3]
aside: true
---

# Examen · 1.ª evaluación

**Módulo:** Programación Multimedia y Dispositivos Móviles · DAM2  
**Contenidos:** UP01 (tipos de aplicaciones; arquitectura de Dalvik a ART; fragmentación) · UP02 (Kotlin: null safety, funciones de alcance, lambdas) · UP03 y vídeos de la UP04 (proyecto Explora)  
**Duración:** 150 minutos

| Parte | Contenido | Puntos | Tiempo orientativo |
|---|---|---|---|
| A · Test (Aules) | 30 preguntas: 10 de la UP01 y 20 de la UP02 | 3 | 30 min |
| B · Práctica | Ampliación de tu proyecto Explora (5 apartados) | 7 | 115 min |
| | **Total** | **10** | **145 min** |

::: info-box Normas de la parte A
- Cada pregunta tiene **una sola respuesta correcta** y vale **0,1 puntos**.
- Cada respuesta incorrecta **resta 0,025 puntos**, un cuarto del valor de la pregunta. Las preguntas en blanco no restan.
- La nota mínima de la parte A es 0.
:::

El examen se supera con una nota total de **5 o más**.

## Parte A · Test de teoría (3 puntos)

Esta parte se realiza en el cuestionario de Aules. Aquí tienes el mismo contenido para consultarlo.

### UP01 · Tipos de aplicaciones

#### 1. Ventaja de las multiplataforma <Badge type="tip" text="RA1 · b" />

¿Cuál de estas es una **ventaja** de las aplicaciones **multiplataforma**?

- **a)** Aprovechan todo el potencial del hardware.
- **b)** Reutilización de código: la aplicación se desarrolla una sola vez y se compila para varias plataformas.
- **c)** Tienen mayor rendimiento que las nativas.
- **d)** Su publicación es siempre más sencilla.

#### 2. Ventaja de una app nativa <Badge type="tip" text="RA1 · a" />

Explora usará ubicación, cámara, sensores y Bluetooth. ¿Qué **ventaja** le ofrece desarrollarse como aplicación nativa?

- **a)** Un único código para Android, iOS y web.
- **b)** No necesita pedir permisos al usuario.
- **c)** Se actualiza sin pasar por ninguna tienda.
- **d)** Acceso directo y completo al hardware y a las APIs, con mejor rendimiento y las novedades del sistema disponibles desde el primer momento.

#### 3. React Native <Badge type="tip" text="RA1 · b" />

Según la tabla de tecnologías de desarrollo, ¿en qué lenguaje se programa con **React Native**, de Meta?

- **a)** Dart.
- **b)** C#.
- **c)** JavaScript o TypeScript.
- **d)** Swift.

#### 4. Desarrollo nativo para Apple <Badge type="tip" text="RA1 · b" />

¿Con qué IDE y lenguajes se desarrollan las aplicaciones **nativas** para dispositivos **Apple**?

- **a)** Xcode, con Objective-C o Swift.
- **b)** Android Studio, con Java o Kotlin.
- **c)** Unity, con C#.
- **d)** Flutter, con Dart.

### UP01 · Arquitectura: de Dalvik a ART

#### 5. Capa HAL <Badge type="tip" text="RA1 · b" />

¿Qué función cumple la **capa de abstracción de hardware (HAL)**?

- **a)** Compila el bytecode DEX a código máquina.
- **b)** Gestiona los procesos, la memoria y los controladores.
- **c)** Proporciona clases como Activity o Intent a las aplicaciones.
- **d)** Ofrece interfaces estándar para que el framework use el hardware (cámara, Bluetooth, sensores) sin depender de cómo lo implementa cada fabricante.

#### 6. Aislamiento de las apps <Badge type="tip" text="RA1 · a" />

Entre las características de Android está un **nivel de seguridad aceptable**. ¿En qué se basa?

- **a)** En que todas las aplicaciones comparten la memoria para poder vigilarse entre ellas.
- **b)** En que las aplicaciones se ejecutan dentro del navegador del sistema.
- **c)** En que solo se pueden instalar aplicaciones de Google Play.
- **d)** En que cada aplicación se ejecuta «dentro de una caja» (sandbox), aislada del resto de aplicaciones.

#### 7. Compilación AOT <Badge type="tip" text="RA1 · a" />

ART compila el DEX bytecode **de forma anticipada (AOT)**, durante la instalación. ¿Qué consecuencia tiene frente a Dalvik?

- **a)** La instalación es instantánea, pero la ejecución es más lenta.
- **b)** La instalación tarda más y consume más recursos, pero la ejecución posterior es mucho más rápida.
- **c)** Las aplicaciones ya no necesitan el DEX bytecode.
- **d)** El código se compila cada vez que se ejecuta la aplicación.

### UP01 · Fragmentación

#### 8. Fragmentación: iOS frente a Android <Badge type="tip" text="RA1 · d" />

Según la comparativa entre iOS y Android, ¿por qué **Android tiene mucha más fragmentación** que iOS?

- **a)** Porque en Android las versiones disponibles para un dispositivo dependen de muchos factores, como sus características o el fabricante; en iOS la última versión se mantiene durante mucho tiempo.
- **b)** Porque iOS no recibe actualizaciones.
- **c)** Porque Android solo se puede instalar en dispositivos de Google.
- **d)** Porque las apps de Android se programan en Kotlin.

#### 9. Elegir el SDK mínimo <Badge type="tip" text="RA1 · d" />

¿Qué ocurre si se **sube** el nivel de API mínimo (*minSdk*) de una aplicación?

- **a)** Hay más dispositivos compatibles y menos funcionalidades disponibles.
- **b)** No cambia nada: el minSdk solo afecta al emulador.
- **c)** La aplicación ocupa menos espacio.
- **d)** Hay más funcionalidades disponibles, pero menos dispositivos compatibles.

#### 10. Bibliotecas de compatibilidad <Badge type="tip" text="RA1 · e" />

Para desarrollar a pesar de la fragmentación existen las bibliotecas de compatibilidad **AndroidX**. ¿Qué permiten?

- **a)** Obligar a los fabricantes a actualizar sus dispositivos.
- **b)** Ejecutar aplicaciones de iOS en Android.
- **c)** Usar funcionalidades modernas en versiones antiguas de Android.
- **d)** Cambiar la versión de Android instalada en el dispositivo.

### UP02 · Null safety

#### 11. Tipo de una llamada segura <Badge type="tip" text="RA2 · a" />

¿De qué tipo es `n`?

```kotlin
val s: String? = "Kotlin"
val n = s?.length
```

- **a)** `Int`
- **b)** `Int?`
- **c)** `String?`
- **d)** No compila.

#### 12. Elvis con String <Badge type="tip" text="RA2 · a" />

¿Qué imprime este código?

```kotlin
val ciudad: String? = null
val texto = ciudad ?: "Desconocida"
println(texto.length)
```

- **a)** `null`
- **b)** `11`
- **c)** Lanza `NullPointerException`.
- **d)** `0`

#### 13. ¿Dónde salta la excepción? <Badge type="tip" text="RA2 · a" />

¿Qué línea lanza `NullPointerException`?

```kotlin
val a: String? = null
println(a?.length)    // 1
println(a ?: "x")     // 2
println(a!!.length)   // 3
```

- **a)** La línea 3.
- **b)** La línea 1.
- **c)** La línea 2.
- **d)** Ninguna.

#### 14. Llamadas seguras encadenadas <Badge type="tip" text="RA2 · a" />

Si `alumno` no es null pero su propiedad `direccion` es null, ¿qué vale `alumno?.direccion?.ciudad`?

- **a)** Lanza `NullPointerException`.
- **b)** Una cadena vacía.
- **c)** `null`, sin lanzar ninguna excepción.
- **d)** No compila: no se pueden encadenar llamadas seguras.

#### 15. Elvis con return <Badge type="tip" text="RA2 · a" />

¿De qué tipo es `destino` después de esta línea?

```kotlin
fun enviar(email: String?) {
    val destino = email ?: return
    // …
}
```

- **a)** `String?`
- **b)** `Nothing`
- **c)** `String` (no nulable).
- **d)** `Unit`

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

- **a)** `5`
- **b)** `4`
- **c)** `9`
- **d)** No compila: `x` es `Any`.

### UP02 · Funciones de alcance

#### 17. Funciones que usan it <Badge type="tip" text="RA2 · a" />

¿Qué funciones de alcance reciben el objeto como **`it`**?

- **a)** `apply` y `run`
- **b)** `with` y `apply`
- **c)** `run` y `also`
- **d)** `let` y `also`

#### 18. apply en una cadena <Badge type="tip" text="RA2 · a" />

¿Qué valor tiene `n`?

```kotlin
val n = mutableListOf(1, 2).apply { add(3) }.size
```

- **a)** `2`
- **b)** `3`
- **c)** `true`
- **d)** No compila.

#### 19. run <Badge type="tip" text="RA2 · a" />

¿Qué valor tiene `r`?

```kotlin
val r = listOf(1, 2, 3).run { sum() * 2 }
```

- **a)** `12`
- **b)** `6`
- **c)** `[2, 4, 6]`
- **d)** La propia lista.

#### 20. also con println <Badge type="tip" text="RA2 · a" />

¿Qué ocurre al ejecutar esta línea?

```kotlin
val x = 5.also { println(it * 2) }
```

- **a)** Imprime 10 y `x` vale 10.
- **b)** Imprime 10 y `x` vale 5.
- **c)** Imprime 5 y `x` vale 10.
- **d)** No imprime nada y `x` vale 5.

#### 21. takeIf <Badge type="tip" text="RA2 · a" />

¿Qué valor tiene `alias`?

```kotlin
val alias = "  ".trim().takeIf { it.isNotEmpty() } ?: "Anónimo"
```

- **a)** `"Anónimo"`
- **b)** `""` (cadena vacía)
- **c)** `"  "`
- **d)** `null`

#### 22. Elegir la función de alcance <Badge type="tip" text="RA2 · a" />

En una cadena de operaciones sobre una lista, quieres **mostrar en Logcat cuántos elementos hay en un punto intermedio**, sin cambiar lo que fluye por la cadena. ¿Qué función usas?

- **a)** `let`
- **b)** `run`
- **c)** `takeIf`
- **d)** `also`

### UP02 · Lambdas

#### 23. Pasar una lambda <Badge type="tip" text="RA2 · a" />

¿Qué imprime este código?

```kotlin
val f: (Int) -> Boolean = { it > 3 }
println(listOf(1, 5, 7).count(f))
```

- **a)** `2`
- **b)** `1`
- **c)** `3`
- **d)** `[5, 7]`

#### 24. Función que devuelve una lambda <Badge type="tip" text="RA2 · a" />

¿Qué imprime este código?

```kotlin
fun multiplicador(n: Int): (Int) -> Int = { it * n }
println(multiplicador(3)(4))
```

- **a)** `12`
- **b)** `7`
- **c)** `3`
- **d)** No compila: no se puede llamar al resultado de una función.

#### 25. return en forEach <Badge type="tip" text="RA2 · a" />

¿Qué imprime este código?

```kotlin
fun buscar(l: List<Int>): Int {
    l.forEach { if (it > 2) return it }
    return -1
}
println(buscar(listOf(1, 3, 5)))
```

- **a)** `5`
- **b)** `3`
- **c)** `-1`
- **d)** `[3, 5]`

#### 26. Tipo función nulable <Badge type="tip" text="RA2 · b" />

Dada `var onFin: (() -> Unit)? = null`, ¿cuál es la forma **segura** de llamarla?

- **a)** `onFin()`
- **b)** `onFin!!()`
- **c)** `onFin?.invoke()`
- **d)** `onFin.invoke()`

#### 27. Lambdas en Compose <Badge type="tip" text="RA2 · b" />

En `Button(onClick = { contador++ }) { Text("Sumar") }`, ¿qué son los dos bloques entre llaves?

- **a)** La primera es una lambda; la segunda, un bloque de código que se ejecuta una sola vez.
- **b)** Dos objetos de tipo Button.
- **c)** La segunda es un parámetro nombrado obligatorio.
- **d)** Dos lambdas: la primera se ejecuta al pulsar; la segunda, pasada como lambda final, define el contenido del botón.

#### 28. Lambda con receptor en apply <Badge type="tip" text="RA2 · a" />

¿Por qué podemos escribir `alias` sin `perfil.` delante?

```kotlin
val perfil = Perfil().apply {
    alias = "ana"
    nivel = 3
}
```

- **a)** Porque `alias` es una variable global.
- **b)** Porque `apply` copia las propiedades a variables locales.
- **c)** No compila: hay que escribir `it.alias`.
- **d)** Porque `apply` recibe una lambda con receptor (`Perfil.() -> Unit`): dentro, el objeto es `this` y sus miembros se usan directamente.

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

- **a)** No compila: falta la rama `else`.
- **b)** Imprime `MEDIA`.
- **c)** Imprime `naranja`; no hace falta `else` porque el `when` cubre todos los valores del enum.
- **d)** Imprime `naranja`, pero si se añade un valor nuevo al enum el código sigue compilando sin avisar.

#### 30. Igualdad en data class <Badge type="tip" text="RA2 · a" />

¿Qué imprime este código?

```kotlin
data class P(val x: Int)
class C(val x: Int)
println("${P(1) == P(1)} ${C(1) == C(1)}")
```

- **a)** `false false`
- **b)** `true false`
- **c)** `true true`
- **d)** `false true`

## Parte B · Práctica sobre el proyecto Explora (7 puntos)

Vas a añadir a tu app un **filtro de lugares pendientes** y la posibilidad de **ordenar la lista**.

### Condiciones de la parte práctica

- Trabajas sobre **tu propio proyecto Explora**, tal como lo entregaste. Antes de empezar, haz una copia de la carpeta del proyecto.
- Los nombres de este enunciado son los del vídeo 2 de la UP03 (`Lugar`, `PantallaLugares`, `TarjetaLugar`, `lugaresEjemplo`). Si en tu proyecto se llaman de otra forma, usa los tuyos. Si a tu modelo le falta algún dato que se pide (por ejemplo, los puntos), usa otro dato numérico equivalente y explícalo en `CAMBIOS.md`.
- Puedes consultar la documentación oficial de Android y Kotlin. No puedes usar asistentes de IA ni comunicarte con otras personas.
- El proyecto debe **compilar y ejecutarse**. Si una parte no funciona, déjala comentada y explícalo en `CAMBIOS.md`: se valora el resto.

### Entrega

Sube a la tarea de Aules un único archivo `.zip` llamado `Apellido_Nombre_Explora.zip` con:

1. La carpeta del proyecto. Antes, haz *Build › Clean Project* para que pese menos.
2. Un archivo `CAMBIOS.md` en la raíz del proyecto, con lo que pide el apartado B5.
3. Una carpeta `capturas/` con las capturas que se piden.


### B1 · Modelo de datos (1,5 puntos) <Badge type="tip" text="RA2 · a" />

1. Crea una `enum class Orden` con al menos dos criterios: por nombre y por puntos, o por otro dato numérico de tu modelo. Cada valor debe tener una propiedad con el **identificador del texto** que lo nombra (`@StringRes val etiqueta: Int`).
2. Escribe una **función de extensión** `fun List<Lugar>.ordenar(orden: Orden): List<Lugar>`. Debe usar un `when` **sin rama `else`**:
   - Por nombre: alfabéticamente.
   - Por puntos: de mayor a menor.
3. Escribe una segunda función de extensión, `fun List<Lugar>.pendientes(): List<Lugar>`, que devuelva solo los lugares no visitados.

### B2 · Interfaz (2 puntos) <Badge type="tip" text="RA2 · b" />

1. Añade una casilla (`Checkbox`) con el texto **«Solo pendientes»**. Al marcarla, la lista muestra solo los lugares no visitados, combinado con la búsqueda.
2. Añade un **botón por cada criterio de orden**. El botón del criterio activo debe aparecer desactivado. La lista se muestra en el orden elegido.
3. Muestra un texto **«Mostrando N lugares»** con el número de lugares visibles. Si no hay ninguno, la app debe mostrar un mensaje en lugar de una lista vacía.
4. La búsqueda, el filtro y el orden deben **conservarse al girar la pantalla**.

### B3 · Recursos e idiomas (1,5 puntos) <Badge type="tip" text="RA1 · e" />

1. Todos los textos nuevos deben estar en `strings.xml`, traducidos a **todos los idiomas** que ya tenga tu app (como mínimo, dos).
2. «Mostrando N lugares» debe usar un recurso **`plurals`**: «Mostrando 1 lugar», «Mostrando 3 lugares».
3. Los nombres de los criterios de orden también deben estar traducidos.

### B4 · Pruebas y depuración (1 punto) <Badge type="tip" text="RA2 · g" />

1. Cada vez que cambie el orden, escribe en Logcat con `Log.i` y la etiqueta de tu app **el criterio elegido y el número de lugares mostrados**.
2. Añade una **preview** de la pantalla con fuente grande (`fontScale = 1.5f`).
3. Guarda en `capturas/` estas tres capturas:
   - La app ordenada por puntos con «Solo pendientes» marcado.
   - La misma pantalla después de girar el emulador.
   - Logcat filtrado mostrando al menos dos cambios de orden.

### B5 · Documentación (1 punto) <Badge type="tip" text="RA2 · i" />

En `CAMBIOS.md`, explica brevemente:

1. Qué archivos has modificado o creado, y para qué.
2. Por qué la lista que se muestra se **calcula** a partir del estado en lugar de guardarse como un estado más.
3. Qué se conserva y qué se pierde al girar la pantalla (búsqueda, filtro, orden y casillas de visitado), y por qué.

::: tip-box Solución
Cuando hayas repasado el examen, consulta la [solución comentada](./examen-solucion).
:::
