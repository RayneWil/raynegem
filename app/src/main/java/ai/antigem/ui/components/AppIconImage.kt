package ai.antigem.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import ai.antigem.R

@Composable
fun AppIconImage(contentDescription: String?, modifier: Modifier = Modifier) {
    Box(
        modifier
            .clipToBounds()
            .background(Color(0xFF0B0E14))
    ) {
        Image(
            painter = painterResource(id = R.drawable.ic_raynegem_foreground),
            contentDescription = contentDescription,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .matchParentSize()
                .graphicsLayer { scaleX = 1.25f; scaleY = 1.25f }
        )
    }
}
