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
