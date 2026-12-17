package com.example.xnews.category

import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.xnews.api.NewsViewModel
import com.example.xnews.ui.component.NewsItem
import com.example.xnews.ui.component.StyledButton

@Composable
fun CategoryScreen(
    viewModel: NewsViewModel = viewModel(),
) {
    val categories = listOf(
        "Business", "Entertainment", "General",
        "Health", "Science", "Sports", "Technology"
    )

    var selectedCategory by remember { mutableStateOf<String?>(null) }
    val news by viewModel.headlines.observeAsState()
    val articles = news?.articles ?: emptyList()
    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFFFBFE))
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState())
                .padding(horizontal = 8.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            categories.forEach { category ->
                StyledButton(
                    onClick = {
                        selectedCategory = category
                        viewModel.getCategoryNews(category.lowercase())
                    }
                ) {
                    Text(category)
                }
            }
        }

        selectedCategory?.let {
            Text(
                text = it,
                fontSize = 20.sp,
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp)
            )
        }

        when {
            selectedCategory == null -> {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) { Text("Select a category") }
            }
            articles.isEmpty() -> {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) { Text("Loading...") }
            }
            else -> {
                LazyColumn(modifier = Modifier.fillMaxSize()) {
                    items(articles) { item ->
                        NewsItem(
                            modifier = Modifier.padding(10.dp),
                            newsItem = item,
                            onReadClicked = { viewModel.openUrl(context, item) }
                        )
                    }
                }
            }
        }
    }
}