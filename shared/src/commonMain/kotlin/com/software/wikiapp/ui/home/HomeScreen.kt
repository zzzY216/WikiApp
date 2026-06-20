package com.software.wikiapp.ui.home

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.software.wikiapp.domain.model.TocItem
import org.koin.compose.viewmodel.koinViewModel
import org.koin.core.annotation.KoinExperimentalAPI

@OptIn(KoinExperimentalAPI::class)
@Composable
fun HomeScreen() {
    val viewModel = koinViewModel<HomeViewModel>()
    val uiState = viewModel.uiState.collectAsStateWithLifecycle()
    LazyColumn(
        modifier = Modifier.padding(16.dp)
    ) {
        item {
            Button(
                onClick = {
                    viewModel.fetchContent()
                }
            ) {
                Text(text = "fetchContent")
            }
        }
        uiState.value.terrariaPage?.let { page ->
            item {
                Text(text = "页面标题: ${page.title}")
                Text(text = "目录数量: ${page.tableOfContents.size}")
                Text(text = "正文长度: ${page.htmlContent.length}")
            }
        }
        uiState.value.terrariaPage?.let { it ->
            items(it.tableOfContents) { tocItem ->
                HomeTextCard(tocItem)
            }
        }
    }
}

@Composable
fun HomeTextCard(
    tocItem: TocItem
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(8.dp),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxSize()
        ) {
            HomeTextCardItem(
                title = "Level",
                value = tocItem.level.toString(),
                modifier = Modifier.weight(1f)
            )
            HomeTextCardItem(
                title = "title",
                value = tocItem.title,
                modifier = Modifier.weight(1f)
            )
            HomeTextCardItem(
                title = "anchor",
                value = tocItem.anchor,
                modifier = Modifier.weight(1f)
            )
        }
    }
}

@Composable
fun HomeTextCardItem(
    title: String,
    value: String,
    modifier: Modifier
) {
    Column(
        modifier = modifier
    ) {
        Text(text = title)
        Text(text = value)
    }
}