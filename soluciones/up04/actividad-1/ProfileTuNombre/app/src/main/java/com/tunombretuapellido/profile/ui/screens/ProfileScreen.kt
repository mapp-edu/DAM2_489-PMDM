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
