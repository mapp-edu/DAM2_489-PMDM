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
