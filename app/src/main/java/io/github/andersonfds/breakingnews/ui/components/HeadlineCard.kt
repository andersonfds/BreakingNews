package io.github.andersonfds.breakingnews.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun HeadlineCard(
    title: String,
    imageUrl: String?,
    onHeadlineClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Card(onClick = onHeadlineClick, modifier = modifier) {
        Column {
            NetworkImage(
                model = imageUrl,
                contentDescription = title,
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(4f / 3f)
            )
            Text(
                text = title,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(4.dp, 8.dp),
            )
        }
    }
}

@Preview(
    showBackground = true,
    widthDp = 320,
)
@Composable
fun HeadlineCardPreview() {
    HeadlineCard(
        title = "Sample Headline",
        imageUrl = null,
        onHeadlineClick = {}
    )
}