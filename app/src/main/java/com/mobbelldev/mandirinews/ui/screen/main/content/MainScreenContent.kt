package com.mobbelldev.mandirinews.ui.screen.main.content

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.mobbelldev.mandirinews.ui.screen.main.component.EverythingCard
import com.mobbelldev.mandirinews.ui.screen.main.component.TopHeadlineCard
import com.mobbelldev.mandirinews.ui.screen.main.viewmodel.MainViewModel

@Composable
fun MainScreenContent(
    modifier: Modifier = Modifier,
    viewModel: MainViewModel,
) {
    val topHeadlines by viewModel.topHeadlineList.collectAsStateWithLifecycle()
    val everything by viewModel.everythingList.collectAsStateWithLifecycle()

    LazyColumn(modifier = modifier) {
        // TOP HEADLINE
        item {
            Text(
                modifier = Modifier.padding(8.dp),
                text = "Berita Terkini"
            )
        }
        item {
            LazyRow {
                items(topHeadlines) { article ->
                    article?.source?.let {
                        TopHeadlineCard(
                            topHeadlineArticleItem = article,
                            topHeadlineSource = it
                        )
                    }
                }
            }
        }

        // EVERYTHING
        item {
            Text(
                modifier = Modifier.padding(8.dp),
                text = "Berita Lainnya"
            )
        }
        items(everything) { everything ->
            everything?.let {
                EverythingCard(
                    everythingArticlesItem = it
                )
            }
        }
    }
}