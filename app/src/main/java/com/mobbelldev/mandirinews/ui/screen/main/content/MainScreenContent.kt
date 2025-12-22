package com.mobbelldev.mandirinews.ui.screen.main.content

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.paging.LoadState
import androidx.paging.compose.collectAsLazyPagingItems
import com.mobbelldev.mandirinews.ui.screen.main.component.EverythingCard
import com.mobbelldev.mandirinews.ui.screen.main.component.TopHeadlineCard
import com.mobbelldev.mandirinews.ui.screen.main.viewmodel.MainViewModel

@Composable
fun MainScreenContent(
    modifier: Modifier = Modifier,
    viewModel: MainViewModel,
) {
    val topHeadlinesPaging = viewModel.topHeadlinePaging.collectAsLazyPagingItems()
    val everythingPaging = viewModel.everythingPaging.collectAsLazyPagingItems()

    LazyColumn(modifier = modifier) {
        // TOP HEADLINE
        item {
            Text(
                modifier = Modifier.padding(8.dp),
                text = "Berita Terkini"
            )
        }
        item {
            // SETUP PAGING TOP HEADLINE NEWS
            LazyRow {
                items(topHeadlinesPaging.itemCount) { index ->
                    val item = topHeadlinesPaging[index]
                    item?.source?.let {
                        TopHeadlineCard(
                            topHeadlineArticleItem = item,
                            topHeadlineSource = it
                        )
                    }
                }

                item {
                    when {
                        topHeadlinesPaging.loadState.refresh is LoadState.Loading -> CircularProgressIndicator()

                        topHeadlinesPaging.loadState.append is LoadState.Loading -> CircularProgressIndicator()

                        topHeadlinesPaging.loadState.append is LoadState.NotLoading &&
                                topHeadlinesPaging.loadState.append.endOfPaginationReached &&
                                topHeadlinesPaging.itemCount > 0 -> Text(text = "No more headlines")

                        topHeadlinesPaging.loadState.append is LoadState.Error -> Text(text = "Failed to load more")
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
        items(everythingPaging.itemCount) { index ->
            val everything = everythingPaging[index]
            everything?.let {
                EverythingCard(
                    everythingArticlesItem = it
                )
            }
        }

        // SETUP PAGING EVERYTHING NEWS
        item {
            when {
                everythingPaging.loadState.refresh is LoadState.Loading -> CircularProgressIndicator()

                everythingPaging.loadState.append is LoadState.Loading -> CircularProgressIndicator()

                everythingPaging.loadState.append is LoadState.NotLoading &&
                        everythingPaging.loadState.append.endOfPaginationReached &&
                        everythingPaging.itemCount > 0 -> Text(text = "You’ve reached the end of the list.")

                everythingPaging.loadState.append is LoadState.Error -> Text(text = "Failed to load more")
            }
        }
    }
}