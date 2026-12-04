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
