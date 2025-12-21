package com.mobbelldev.mandirinews.ui.screen.main.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.mobbelldev.mandirinews.R
import com.mobbelldev.mandirinews.domain.model.TopHeadline
import com.mobbelldev.mandirinews.util.convertDate

@Composable
fun TopHeadlineCard(
    topHeadlineArticleItem: TopHeadline.ArticlesItem,
    topHeadlineSource: TopHeadline.Source,
) {
    Card(
        modifier = Modifier
            .padding(8.dp)
            .width(250.dp),
        shape = MaterialTheme.shapes.medium
    ) {
        Column {
            // Image
            AsyncImage(
                modifier = Modifier
                    .height(150.dp)
                    .clip(MaterialTheme.shapes.medium),
                model = topHeadlineArticleItem.urlToImage,
                contentDescription = topHeadlineArticleItem.title,
                error = painterResource(R.drawable.rounded_broken_image_24),
                contentScale = ContentScale.Crop
            )

            // Title
            Text(
                text = topHeadlineArticleItem.title ?: "No title available",
                style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(
                        top = 8.dp,
                        start = 8.dp,
                        end = 8.dp
                    )
            )

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 8.dp, vertical = 16.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                // Source
                Text(
                    modifier = Modifier.weight(1F),
                    text = topHeadlineSource.name ?: "No source available",
                    style = MaterialTheme.typography.bodySmall.copy(
                        textAlign = TextAlign.Start,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    ),
                    maxLines = 1
                )
                // Date
                Text(
                    modifier = Modifier.weight(1F),
                    text = topHeadlineArticleItem.publishedAt?.convertDate() ?: "No date available",
                    style = MaterialTheme.typography.bodySmall.copy(
                        textAlign = TextAlign.End,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    ),
                    maxLines = 1
                )
            }
        }
    }
}

@Preview
@Composable
private fun TopHeadlineCardPreview() {
    TopHeadlineCard(
        topHeadlineArticleItem = TopHeadline.ArticlesItem(
            title = "Bank Mandiri Mobile Apps Developer Project Based Internship Program",
            publishedAt = "2025-12-01T00:00:00Z"
        ),
        topHeadlineSource = TopHeadline.Source("Rakamin x Bank Mandiri")
    )
}