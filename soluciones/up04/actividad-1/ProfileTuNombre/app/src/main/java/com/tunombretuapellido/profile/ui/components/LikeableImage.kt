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
