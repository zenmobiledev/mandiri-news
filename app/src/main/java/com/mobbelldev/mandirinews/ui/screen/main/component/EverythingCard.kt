package com.mobbelldev.mandirinews.ui.screen.main.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBox
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.mobbelldev.mandirinews.R
import com.mobbelldev.mandirinews.domain.model.Everything
import com.mobbelldev.mandirinews.util.convertDate

@Composable
fun EverythingCard(everythingArticlesItem: Everything.ArticlesItem) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        shape = MaterialTheme.shapes.medium
    ) {
        Row {
            AsyncImage(
                modifier = Modifier
                    .size(96.dp)
                    .clip(shape = MaterialTheme.shapes.medium),
                model = everythingArticlesItem.urlToImage,
                contentDescription = everythingArticlesItem.title,
                error = painterResource(R.drawable.rounded_broken_image_24),
                contentScale = ContentScale.Crop
            )

            Column(
                modifier = Modifier
                    .height(96.dp)
                    .padding(
                        vertical = 4.dp,
                        horizontal = 8.dp
                    )
            ) {
                // Title
                Text(
                    text = everythingArticlesItem.title ?: "No title available",
                    style = MaterialTheme.typography.bodySmall,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )

                Spacer(modifier = Modifier.weight(1F))

                Row(modifier = Modifier.fillMaxWidth()) {
                    // Author
                    Row(
                        modifier = Modifier.weight(1F),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.AccountBox,
                            contentDescription = "Author",
                            tint = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Text(
                            modifier = Modifier.weight(1F),
                            text = if (everythingArticlesItem.author == null) "No author available" else everythingArticlesItem.author.toString(),
                            style = MaterialTheme.typography.bodySmall.copy(color = MaterialTheme.colorScheme.onSurfaceVariant),
                            maxLines = 1,
                        )
                    }
                    // Date
                    Row(
                        modifier = Modifier.weight(1F),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.End
                    ) {
                        Icon(
                            imageVector = Icons.Default.DateRange,
                            contentDescription = "Author",
                            tint = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Text(
                            text = everythingArticlesItem.publishedAt?.convertDate()
                                ?: "No date available",
                            style = MaterialTheme.typography.bodySmall.copy(color = MaterialTheme.colorScheme.onSurfaceVariant),
                            maxLines = 1
                        )
                    }
                }
            }
        }
    }
}

@Preview
@Composable
private fun EverythingCardPreview() {
    EverythingCard(
        everythingArticlesItem = Everything.ArticlesItem(
            author = "Zaenal Arif",
            title = "Ini adalah judul berita contoh untuk konten Everything",
            urlToImage = null,
            publishedAt = "2025-12-01T00:00:00Z"
        )
    )
}