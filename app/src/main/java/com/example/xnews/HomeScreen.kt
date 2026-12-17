package com.example.xnews

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.xnews.api.NewsViewModel
import com.example.xnews.ui.component.NewsItem
import com.example.xnews.ui.component.StyledButton


@Composable
fun HomeScreen(
    viewModel: NewsViewModel = androidx.lifecycle.viewmodel.compose.viewModel(),

) {
    var searchText by remember { mutableStateOf("") }


    LaunchedEffect(Unit) {
        viewModel.loadNews()
    }

    val news by viewModel.headlines.observeAsState()

    val articles = news?.articles ?: emptyList()

    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,

    ) {
        Row(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
        ) {
            OutlinedTextField(
                modifier = Modifier.fillMaxWidth(0.6f),
                value = searchText,
                onValueChange = { searchText = it },
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Default.Search,
                        contentDescription = "Search icon",
                        tint = Color.Gray
                    )
                },
                placeholder = {
                    Text(
                        text = stringResource(R.string.search),
                        fontSize = 18.sp,
                        maxLines = 1
                    )
                }
            )
            StyledButton(
                onClick = {
                    if (searchText.isBlank()) {
                        viewModel.loadNews()
                    } else {
                        viewModel.searchNews(searchText)
                    }
                },
            ) {
                Text(
                    text = stringResource(R.string.search),
                    maxLines = 1
                )
            }
        }
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 8.dp)
        ) {
            StyledButton(

                onClick = {
                    viewModel.previousPage()
                },
                modifier = Modifier.padding(end = 16.dp)

            ) {
                Text("Previous")
            }
            StyledButton(
                modifier = Modifier.fillMaxWidth(),
                onClick = {
                    viewModel.nextPage()
                }
            ) {
                Text("Next")
            }

        }
        Spacer(modifier = Modifier.height(10.dp))
        LazyColumn {
            items(articles) {
                NewsItem(
                    modifier = Modifier.padding(10.dp),
                    newsItem = it,
                    onReadClicked = {
                        viewModel.openUrl(context, it)
                    }
                )

            }
        }
        }
    }