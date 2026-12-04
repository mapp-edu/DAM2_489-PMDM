# Solucionario UP04 — Componentes Jetpack Compose

Soluciones de referencia del boletín de la UP04 (`src/up04/ejercicios/index.md`). **Se publican en la web del curso**: el script `soluciones/build_solutions_up04.py` genera a partir de estos proyectos las páginas `src/up04/ejercicios/solucion-N.md` y los `.zip` de descarga en `src/public/descargas/up04/`. De momento están publicadas las actividades **1 y 2**.

```bash
# desde la raíz del repositorio, cada vez que cambies algo en soluciones/up04
python3 soluciones/build_solutions_up04.py . 1 2
```

Las páginas toman las claves de cada actividad de las secciones `## Actividad N — …` de este README y las pruebas de la tabla «Comprobaciones para corregir». Los `.zip` contienen la carpeta del proyecto sin `.gradle`, `.idea`, `build` ni `local.properties`.

## Estructura

```txt
soluciones/up04/
├── actividad-1/ProfileTuNombre/      Perfil de red social con BadgedBox y «me gusta»
└── actividad-2/ConverterTuNombre/    Conversor decimal ↔ binario con validación
```

Cada carpeta es un **proyecto completo de Android Studio** (plantilla *Empty Activity*, Compose, paquete `com.tunombretuapellido.<app>`, minSdk 28) con la misma organización:

```txt
app/src/main/java/com/tunombretuapellido/<app>/
├── MainActivity.kt        solo aplica el tema y llama a la pantalla
├── model/                 lógica sin Android (se prueba con JUnit)
└── ui/
    ├── screens/           la pantalla, sus estados y sus datos fijos
    ├── components/        componentes propios stateless
    └── theme/             tema de la plantilla
```

Para abrir un proyecto: **File → Open** y selecciona su carpeta. No incluye `gradlew` ni `gradle-wrapper.jar`: Android Studio descarga Gradle 8.9 al sincronizar. Las versiones son las mismas que en la UP03 (AGP 8.7.3, Kotlin 2.0.21, Compose BOM 2024.12.01) más `material-icons-extended`; si tu Android Studio es más reciente, el *AGP Upgrade Assistant* propondrá actualizarlas y puedes aceptarlo.

### Qué está comprobado y qué no

- **Lógica (`model`) y tests:** compilados con Kotlin 2.0.21 y con los **10 tests** de `app/src/test` superados (mensajes pendientes y conversión decimal ↔ binario).
- **Recursos:** XML válidos; todas las referencias `R.string`, `R.dimen`, `R.color` y `R.drawable` existen.
- **Interfaces Compose:** comprobadas solo a nivel de tipos (el código de `MainActivity` y `ui/`, compilado contra *stubs* de las APIs de Compose y Material 3 y un `R` generado desde `res`, con las APIs experimentales marcadas para que falle si falta un `@OptIn`). Eso garantiza nombres, parámetros, tipos y *opt-ins*, pero no el aspecto ni el comportamiento en pantalla: **antes de enseñarlas, ábrelas una vez en Android Studio y ejecútalas en el emulador.**

## Decisiones comunes

| Decisión | Por qué | Criterio |
|:---|:---|:---|
| `MainActivity` sin componentes; pantalla en `ui/screens` y piezas en `ui/components` | Es la organización que pide el boletín (apartado 1.2) | RA2.a |
| La pantalla guarda todos los estados y los componentes son *stateless* (reciben valor + lambda) | State Hoisting: los componentes se reutilizan y se previsualizan sin estado propio (apartado 2.5) | RA2.a/b |
| Lo que se puede calcular **no** es estado (error de la entrada, texto del `Badge`) | Un valor calculado en cada recomposición nunca queda desactualizado | RA2.a/b |
| Estado con `rememberSaveable` | El estado sobrevive al giro y al cambio de tema | RA2.a/b |
| Lógica en `model`, sin dependencias de Android | Se prueba con tests unitarios sin emulador; la interfaz solo pinta y llama a funciones | RA2.a, RA2.g |
| Textos en `strings.xml`, tamaños en `dimens.xml`, colores en `colors.xml` | Nada *hardcoded*. El nombre de la app, el del autor y los formatos se marcan `translatable="false"` | RA2.i |
| `contentDescription` en todas las imágenes con significado y `null` en las decorativas | Accesibilidad con TalkBack (apartado 1.10) | RA2.b |
| Foto del autor: `res/drawable/author_photo.xml`, un vector de ejemplo | Cada alumno pone **su foto** como `author_photo.webp` y borra el `.xml` (dos recursos no pueden llamarse igual) | RA2.b |
| `verticalScroll` en las pantallas largas | El contenido sigue siendo accesible en móviles pequeños o con letra grande | RA2.b |

## Actividad 1 — Perfil personal

- `ui/screens/ProfileScreen.kt` guarda tres estados: `following` (Boolean), `pendingMessages` (Int) y `likes`, una `List<Boolean>` con un valor por imagen. Al cambiar un «me gusta» se crea una **lista nueva** (`toMutableList().also { … }`): si se modificara la misma lista, Compose no detectaría el cambio.
- `ui/screens/ProfileData.kt`: los cinco gustos (`Hobby`, con `@StringRes` e `ImageVector`) y las dos imágenes (`GalleryImage`, con `@DrawableRes`). Así la pantalla los recorre con `forEach` en lugar de repetir código.
- Componentes: `ProfileHeader` (foto con `clip` y `border` de la **misma forma**, nombre y `FollowButton`), `HobbyItem`, `SectionTitle`, `LikeableImage` (`Card` con la imagen y un `IconToggleButton`) y `MessagesBadge` (`BadgedBox` con el sobre).
- `FollowButton` cambia de variante: `Button` para seguir (acción principal) y `OutlinedButton` con ✓ para dejar de seguir, así el estado se ve sin depender solo del texto.
- `model/Messages.kt`: el `Badge` muestra **99+** a partir de 100 y con 0 mensajes no se dibuja. `increment` no desborda el `Int`.
- Usa iconos de `material-icons-extended` (`Hiking`, `SportsEsports`, `Mail`…), declarada en `libs.versions.toml` y `build.gradle.kts`.

## Actividad 2 — Conversor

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

## Puntos clave para el vídeo (RA2.i)

Lo que debería explicar una entrega de nivel 3-4:

1. La estructura de paquetes y por qué `MainActivity` no tiene componentes.
2. Qué estados hay, dónde se declaran y por qué los componentes reciben valor + lambda (State Hoisting).
3. Qué se calcula en lugar de guardarse como estado (el error de la entrada, el texto del `Badge`).
4. A2: cómo se valida la entrada y cómo se informa al usuario (`isError`, `supportingText`, teclado).

## Comprobaciones para corregir (RA2.g)

| Actividad | Prueba | Resultado esperado |
|:---|:---|:---|
| 1 | Pulsar **+** muchas veces | El número del sobre aumenta; desde 100 muestra 99+ |
| 1 | Dar «me gusta» a una imagen y girar la pantalla | Se conservan los «me gusta», el seguimiento y los mensajes |
| 2 | Escribir `102` en modo «A decimal» | Error: un binario solo tiene ceros y unos; **Convertir** desactivado |
| 2 | Escribir `-5`, `3.5` o letras con teclado físico | Error de cifras no válidas |
| 2 | Número decimal de 20 cifras | Error: número demasiado grande (sin excepción) |
| 2 | Cambiar el `Switch` después de convertir | El resultado anterior desaparece |
