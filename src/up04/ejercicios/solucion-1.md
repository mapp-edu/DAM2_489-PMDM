---
layout: doc
title: "Solución Actividad 1 — Perfil personal"
sidebar: true
outline: [2, 3]
aside: true
---

<script setup>
import { withBase } from 'vitepress'
</script>

# ✅ Solución Actividad 1 — Perfil personal

Solución de referencia de la [Actividad 1](./#actividad-1) del boletín. Hay muchas soluciones correctas: úsala para **comparar** con la tuya después de intentarlo, no para copiarla.

::: tip-box Descarga
Proyecto completo: <a :href="withBase('/descargas/up04/soluciones-up04-actividad-1.zip')" download>soluciones-up04-actividad-1.zip</a>. Descomprímelo y, en Android Studio, elige **File → Open** y selecciona la carpeta `ProfileTuNombre`. Al sincronizar, Android Studio descarga Gradle; si tu versión es más reciente, acepta la actualización que propone el *AGP Upgrade Assistant*.
:::

Paquete: `com.tunombretuapellido.profile` · SDK mínimo: API 28.

## Organización y decisiones comunes

Se aplican a las cuatro soluciones de la unidad. Todas organizan el código igual:

```txt
app/src/main/java/com/tunombretuapellido/<app>/
├── MainActivity.kt        solo aplica el tema y llama a la pantalla
├── model/                 lógica sin Android (se prueba con JUnit)
└── ui/
    ├── screens/           la pantalla, sus estados y sus datos fijos
    ├── components/        componentes propios stateless
    └── theme/             tema de la plantilla
```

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

## Claves de la solución

- `ui/screens/ProfileScreen.kt` guarda tres estados: `following` (Boolean), `pendingMessages` (Int) y `likes`, una `List<Boolean>` con un valor por imagen. Al cambiar un «me gusta» se crea una **lista nueva** (`toMutableList().also { … }`): si se modificara la misma lista, Compose no detectaría el cambio.
- `ui/screens/ProfileData.kt`: los cinco gustos (`Hobby`, con `@StringRes` e `ImageVector`) y las dos imágenes (`GalleryImage`, con `@DrawableRes`). Así la pantalla los recorre con `forEach` en lugar de repetir código.
- Componentes: `ProfileHeader` (foto con `clip` y `border` de la **misma forma**, nombre y `FollowButton`), `HobbyItem`, `SectionTitle`, `LikeableImage` (`Card` con la imagen y un `IconToggleButton`) y `MessagesBadge` (`BadgedBox` con el sobre).
- `FollowButton` cambia de variante: `Button` para seguir (acción principal) y `OutlinedButton` con ✓ para dejar de seguir, así el estado se ve sin depender solo del texto.
- `model/Messages.kt`: el `Badge` muestra **99+** a partir de 100 y con 0 mensajes no se dibuja. `increment` no desborda el `Int`.
- Usa iconos de `material-icons-extended` (`Hiking`, `SportsEsports`, `Mail`…), declarada en `libs.versions.toml` y `build.gradle.kts`.

## Comprueba tu versión

| Prueba | Resultado esperado |
|:---|:---|
| Pulsar **+** muchas veces | El número del sobre aumenta; desde 100 muestra 99+ |
| Dar «me gusta» a una imagen y girar la pantalla | Se conservan los «me gusta», el seguimiento y los mensajes |

## Código

### `MainActivity.kt`

```kotlin [MainActivity.kt]
/**
 * Punto de entrada de la aplicación (UP04 · Actividad 1 — Perfil personal).
 *
 * Como se explica en el apartado 1.2, la `MainActivity` no define componentes: solo aplica el
 * tema y llama a la pantalla, que está en `ui/screens`.
 *
 * @author Solucionario PMDM
 * @version 1.0
 */
package com.tunombretuapellido.profile

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.tunombretuapellido.profile.ui.screens.ProfileScreen
import com.tunombretuapellido.profile.ui.theme.ProfileTheme

/** Única actividad de la aplicación. */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ProfileTheme {
                ProfileScreen()
            }
        }
    }
}
```

### `model/Messages.kt`

```kotlin [model/Messages.kt]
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
```

### `ui/screens/ProfileData.kt`

```kotlin [ui/screens/ProfileData.kt]
package com.tunombretuapellido.profile.ui.screens

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Hiking
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material.icons.filled.PhotoCamera
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.material.icons.filled.SportsEsports
import androidx.compose.ui.graphics.vector.ImageVector
import com.tunombretuapellido.profile.R

/**
 * Un gusto o afición del perfil.
 *
 * @property name texto en `strings.xml`.
 * @property icon icono de Material que se muestra delante.
 */
data class Hobby(@StringRes val name: Int, val icon: ImageVector)

/**
 * Una imagen de la galería.
 *
 * @property drawable imagen en `res/drawable`.
 * @property description descripción para TalkBack.
 */
data class GalleryImage(@DrawableRes val drawable: Int, @StringRes val description: Int)

/** Los cinco gustos del perfil. */
val hobbies = listOf(
    Hobby(R.string.hobby_hiking, Icons.Filled.Hiking),
    Hobby(R.string.hobby_music, Icons.Filled.MusicNote),
    Hobby(R.string.hobby_games, Icons.Filled.SportsEsports),
    Hobby(R.string.hobby_photography, Icons.Filled.PhotoCamera),
    Hobby(R.string.hobby_cooking, Icons.Filled.Restaurant),
)

/** Las dos imágenes pequeñas con «me gusta». */
val galleryImages = listOf(
    GalleryImage(R.drawable.gallery_mountains, R.string.gallery_mountains),
    GalleryImage(R.drawable.gallery_beach, R.string.gallery_beach),
)
```

### `ui/screens/ProfileScreen.kt`

```kotlin [ui/screens/ProfileScreen.kt]
package com.tunombretuapellido.profile.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.tunombretuapellido.profile.R
import com.tunombretuapellido.profile.model.Messages
import com.tunombretuapellido.profile.ui.components.HobbyItem
import com.tunombretuapellido.profile.ui.components.LikeableImage
import com.tunombretuapellido.profile.ui.components.MessagesBadge
import com.tunombretuapellido.profile.ui.components.ProfileHeader
import com.tunombretuapellido.profile.ui.components.SectionTitle
import com.tunombretuapellido.profile.ui.theme.ProfileTheme

/**
 * Pantalla de perfil de una red social.
 *
 * Aquí viven **todos los estados** (State Hoisting): los componentes de `ui/components` son
 * *stateless*, reciben el valor y avisan de los cambios con lambdas.
 */
@Composable
fun ProfileScreen(modifier: Modifier = Modifier) {
    var following by rememberSaveable { mutableStateOf(false) }
    var pendingMessages by rememberSaveable { mutableIntStateOf(3) }
    // Un Boolean por imagen. Una List se puede guardar en el Bundle de rememberSaveable
    var likes by rememberSaveable { mutableStateOf(List(galleryImages.size) { false }) }

    val padding = dimensionResource(R.dimen.screen_padding)
    val spacing = dimensionResource(R.dimen.section_spacing)

    Scaffold(modifier = modifier.fillMaxSize()) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(padding),
            verticalArrangement = Arrangement.spacedBy(spacing),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End
            ) {
                MessagesBadge(count = pendingMessages)
            }

            ProfileHeader(
                name = stringResource(R.string.author_name),
                following = following,
                onFollowingChange = { following = it }
            )

            SectionTitle(text = stringResource(R.string.hobbies_title))
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.item_spacing))
            ) {
                hobbies.forEach { hobby -> HobbyItem(hobby = hobby) }
            }

            SectionTitle(text = stringResource(R.string.gallery_title))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(spacing)
            ) {
                galleryImages.forEachIndexed { index, image ->
                    LikeableImage(
                        image = image,
                        liked = likes[index],
                        onLikedChange = { liked ->
                            // Se crea una lista nueva: así Compose detecta el cambio y recompone
                            likes = likes.toMutableList().also { it[index] = liked }
                        },
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            Button(onClick = { pendingMessages = Messages.increment(pendingMessages) }) {
                Icon(imageVector = Icons.Filled.Add, contentDescription = null)
                Spacer(modifier = Modifier.width(dimensionResource(R.dimen.item_spacing)))
                Text(text = stringResource(R.string.add_message))
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun ProfileScreenPreview() {
    ProfileTheme(dynamicColor = false) {
        ProfileScreen()
    }
}
```

### `ui/components/HobbyItem.kt`

```kotlin [ui/components/HobbyItem.kt]
package com.tunombretuapellido.profile.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import com.tunombretuapellido.profile.R
import com.tunombretuapellido.profile.ui.screens.Hobby

/**
 * Una fila con el icono y el nombre de un gusto. El icono es decorativo
 * (`contentDescription = null`) porque el texto ya dice lo mismo.
 */
@Composable
fun HobbyItem(hobby: Hobby, modifier: Modifier = Modifier) {
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.section_spacing))
    ) {
        Icon(
            imageVector = hobby.icon,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.primary,
            modifier = Modifier.size(dimensionResource(R.dimen.hobby_icon_size))
        )
        Text(text = stringResource(hobby.name), style = MaterialTheme.typography.bodyLarge)
    }
}

/** Título de sección con una línea debajo. */
@Composable
fun SectionTitle(text: String, modifier: Modifier = Modifier) {
    Column(modifier = modifier.fillMaxWidth()) {
        Text(text = text, style = MaterialTheme.typography.titleLarge)
        HorizontalDivider()
    }
}
```

### `ui/components/LikeableImage.kt`

```kotlin [ui/components/LikeableImage.kt]
package com.tunombretuapellido.profile.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.IconToggleButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import com.tunombretuapellido.profile.R
import com.tunombretuapellido.profile.ui.screens.GalleryImage

/**
 * Imagen pequeña con un botón de «me gusta».
 *
 * `IconToggleButton` ya tiene los dos estados (marcado o no): solo cambiamos el icono,
 * el color y la descripción según `liked`.
 *
 * @param liked si la imagen tiene «me gusta».
 * @param onLikedChange se llama con el nuevo valor.
 */
@Composable
fun LikeableImage(
    image: GalleryImage,
    liked: Boolean,
    onLikedChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    val description = stringResource(image.description)
    Card(modifier = modifier) {
        Column {
            Image(
                painter = painterResource(image.drawable),
                contentDescription = description,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(1f)
                    .clip(RoundedCornerShape(dimensionResource(R.dimen.gallery_corner)))
            )
            Row(verticalAlignment = Alignment.CenterVertically) {
                IconToggleButton(checked = liked, onCheckedChange = onLikedChange) {
                    Icon(
                        imageVector = if (liked) Icons.Filled.Favorite else Icons.Filled.FavoriteBorder,
                        contentDescription = stringResource(if (liked) R.string.unlike else R.string.like),
                        tint = if (liked) colorResource(R.color.like) else MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Text(text = description, style = MaterialTheme.typography.labelMedium)
            }
        }
    }
}
```

### `ui/components/MessagesBadge.kt`

```kotlin [ui/components/MessagesBadge.kt]
package com.tunombretuapellido.profile.ui.components

import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Mail
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import com.tunombretuapellido.profile.R
import com.tunombretuapellido.profile.model.Messages

/**
 * Sobre con el número de mensajes pendientes. Con 0 mensajes no se dibuja el `Badge`.
 *
 * @param count mensajes pendientes.
 */
@Composable
fun MessagesBadge(count: Int, modifier: Modifier = Modifier) {
    BadgedBox(
        modifier = modifier,
        badge = {
            if (count > 0) {
                Badge { Text(text = Messages.badgeText(count)) }
            }
        }
    ) {
        Icon(
            imageVector = Icons.Filled.Mail,
            contentDescription = stringResource(R.string.pending_messages, count),
            modifier = Modifier.size(dimensionResource(R.dimen.badge_icon_size))
        )
    }
}
```

### `ui/components/ProfileHeader.kt`

```kotlin [ui/components/ProfileHeader.kt]
package com.tunombretuapellido.profile.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.PersonAdd
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import com.tunombretuapellido.profile.R

/**
 * Cabecera del perfil: foto, nombre y botón de seguir.
 *
 * @param name nombre que se muestra.
 * @param following si ya se sigue al usuario.
 * @param onFollowingChange se llama con el nuevo valor al pulsar el botón.
 */
@Composable
fun ProfileHeader(
    name: String,
    following: Boolean,
    onFollowingChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.item_spacing))
    ) {
        Image(
            painter = painterResource(R.drawable.author_photo),
            contentDescription = stringResource(R.string.author_photo_description, name),
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .size(dimensionResource(R.dimen.photo_size))
                .clip(CircleShape)
                // El borde con la misma forma que el clip (apartado 1.10)
                .border(
                    width = dimensionResource(R.dimen.photo_border),
                    color = MaterialTheme.colorScheme.primary,
                    shape = CircleShape
                )
        )
        Text(text = name, style = MaterialTheme.typography.headlineMedium)
        FollowButton(following = following, onFollowingChange = onFollowingChange)
    }
}

/**
 * Botón de seguir o dejar de seguir. Cambia de variante para que se note el estado:
 * `Button` (acción principal) para seguir y `OutlinedButton` para dejar de seguir.
 */
@Composable
fun FollowButton(
    following: Boolean,
    onFollowingChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    val spacer = dimensionResource(R.dimen.item_spacing)
    if (following) {
        OutlinedButton(onClick = { onFollowingChange(false) }, modifier = modifier) {
            Icon(imageVector = Icons.Filled.Check, contentDescription = null)
            Spacer(modifier = Modifier.width(spacer))
            Text(text = stringResource(R.string.unfollow))
        }
    } else {
        Button(onClick = { onFollowingChange(true) }, modifier = modifier) {
            Icon(imageVector = Icons.Filled.PersonAdd, contentDescription = null)
            Spacer(modifier = Modifier.width(spacer))
            Text(text = stringResource(R.string.follow))
        }
    }
}
```

## Tests unitarios

La lógica del paquete `model` no depende de Android, así que se prueba con JUnit sin emulador: clic derecho sobre la carpeta `test` → **Run 'Tests in ...'**.

```kotlin [MessagesTest.kt]
package com.tunombretuapellido.profile.model

import org.junit.Assert.assertEquals
import org.junit.Test

class MessagesTest {

    @Test
    fun badgeShowsTheNumberUpTo99() {
        assertEquals("0", Messages.badgeText(0))
        assertEquals("7", Messages.badgeText(7))
        assertEquals("99", Messages.badgeText(99))
    }

    @Test
    fun badgeShows99PlusFrom100() {
        assertEquals("99+", Messages.badgeText(100))
        assertEquals("99+", Messages.badgeText(5000))
    }

    @Test
    fun incrementAddsOneWithoutOverflow() {
        assertEquals(4, Messages.increment(3))
        assertEquals(Int.MAX_VALUE, Messages.increment(Int.MAX_VALUE))
    }
}
```

## Recursos

::: code-group
```xml [values/strings.xml]
<resources>
    <string name="app_name" translatable="false">Perfil TuNombre</string>
    <!-- Cambia estos datos por los tuyos -->
    <string name="author_name" translatable="false">Tu Nombre Tu Apellido</string>
    <string name="author_photo_description">Foto de %1$s</string>

    <string name="follow">Seguir</string>
    <string name="unfollow">Dejar de seguir</string>

    <string name="hobbies_title">Mis gustos</string>
    <string name="hobby_hiking">Senderismo</string>
    <string name="hobby_music">Música</string>
    <string name="hobby_games">Videojuegos</string>
    <string name="hobby_photography">Fotografía</string>
    <string name="hobby_cooking">Cocina</string>

    <string name="gallery_title">Mis fotos</string>
    <string name="gallery_mountains">Montañas</string>
    <string name="gallery_beach">Playa</string>
    <string name="like">Me gusta</string>
    <string name="unlike">Quitar me gusta</string>

    <string name="pending_messages">Mensajes pendientes: %1$d</string>
    <string name="add_message">Nuevo mensaje</string>
</resources>
```
```xml [values/dimens.xml]
<resources>
    <dimen name="screen_padding">16dp</dimen>
    <dimen name="section_spacing">16dp</dimen>
    <dimen name="item_spacing">8dp</dimen>
    <dimen name="photo_size">140dp</dimen>
    <dimen name="photo_border">4dp</dimen>
    <dimen name="hobby_icon_size">28dp</dimen>
    <dimen name="badge_icon_size">36dp</dimen>
    <dimen name="gallery_corner">12dp</dimen>
</resources>
```
```xml [values/colors.xml]
<resources>
    <!-- Color del corazón de «me gusta» -->
    <color name="like">#FFE53935</color>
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
