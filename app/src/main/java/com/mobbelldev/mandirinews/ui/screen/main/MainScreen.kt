package com.mobbelldev.mandirinews.ui.screen.main

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil3.compose.AsyncImage
import com.mobbelldev.mandirinews.R
import com.mobbelldev.mandirinews.domain.model.Everything
import com.mobbelldev.mandirinews.domain.model.TopHeadline
import com.mobbelldev.mandirinews.ui.screen.main.viewmodel.MainViewModel
import com.mobbelldev.mandirinews.util.convertDate
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun MainScreen(
    modifier: Modifier = Modifier,
    viewModel: MainViewModel = koinViewModel(),
) {
    MainScreenContent(
        modifier = modifier,
        viewModel = viewModel
    )
}

@Composable
private fun MainScreenContent(
    modifier: Modifier = Modifier,
    viewModel: MainViewModel,
) {
    val topHeadlines by viewModel.topHeadlineList.collectAsStateWithLifecycle()
    val everything by viewModel.everythingList.collectAsStateWithLifecycle()

    LazyColumn(modifier = modifier) {
        // ===== TOP HEADLINE SECTION =====
        item {
            Text(
                text = "Berita Terkini",
                style = MaterialTheme.typography.titleMedium.copy(
                    fontWeight = FontWeight.Bold
                ),
                modifier = Modifier.padding(8.dp)
            )
        }

        item {
            LazyRow {
                items(topHeadlines) { article ->
                    if (article != null && article.source != null) {
                        TopHeadlineContent(
                            topHeadlineArticleItem = article,
                            topHeadlineSource = article.source
                        )
                    }
                }
            }
        }

        // ===== EVERYTHING SECTION =====
        item {
            Text(
                text = "Berita Lainnya",
                style = MaterialTheme.typography.titleMedium.copy(
                    fontWeight = FontWeight.Bold
                ),
                modifier = Modifier.padding(8.dp)
            )
        }

        items(everything) { article ->
            if (article != null) {
                Row(modifier = modifier.fillMaxWidth()) {
                    EverythingContent(
                        everythingArticlesItem = article
                    )
                }
            }
        }
    }
}


@Composable
fun TopHeadlineContent(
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
private fun TopHeadlineContentPreview() {
    TopHeadlineContent(
        topHeadlineArticleItem = TopHeadline.ArticlesItem(
            title = "Bank Mandiri Mobile Apps Developer Project Based Internship Program",
            publishedAt = "2025-12-01T00:00:00Z"
        ),
        topHeadlineSource = TopHeadline.Source("Rakamin x Bank Mandiri")
    )
}

@Composable
fun EverythingContent(
    everythingArticlesItem: Everything.ArticlesItem,
) {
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

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.Bottom
                ) {
                    // Author
                    Text(
                        modifier = Modifier.weight(1F),
                        text = if (everythingArticlesItem.author == null) "No author available" else everythingArticlesItem.author.toString(),
                        style = MaterialTheme.typography.bodySmall.copy(
                            textAlign = TextAlign.Start,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        ),
                        maxLines = 1
                    )
                    // Date
                    Text(
                        modifier = Modifier.weight(1F),
                        text = everythingArticlesItem.publishedAt?.convertDate()
                            ?: "No date available",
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
}

@Preview
@Composable
private fun EverythingContentPreview() {
    EverythingContent(
        everythingArticlesItem = Everything.ArticlesItem(
            author = "Zaenal Arif",
            title = "Ini adalah judul berita contoh untuk konten Everything",
            urlToImage = null,
            publishedAt = "2025-12-01T00:00:00Z"
        )
    )
}