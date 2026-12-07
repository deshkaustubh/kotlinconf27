package tech.kaustubhdeshpande.ganesh.designsystem.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import org.jetbrains.compose.resources.painterResource
import tech.kaustubhdeshpande.ganesh.designsystem.generated.resources.UiRes
import tech.kaustubhdeshpande.ganesh.designsystem.generated.resources.ic_logo
import tech.kaustubhdeshpande.ganesh.designsystem.util.PreviewHelper

@Composable
fun LogoImage(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier,
        contentAlignment = Alignment.Center,
    ) {
        Image(
            painter = painterResource(UiRes.drawable.ic_logo),
            contentDescription = null,
            modifier =
            Modifier
                .size(160.dp)
                .align(Alignment.Center),
        )
    }
}

@Composable
@Preview
internal fun LogoImagePreview() {
    PreviewHelper {
        LogoImage()
    }
}
