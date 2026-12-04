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
