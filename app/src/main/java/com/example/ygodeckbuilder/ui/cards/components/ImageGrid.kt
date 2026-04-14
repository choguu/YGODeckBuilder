package com.example.ygodeckbuilder.ui.cards.components

import android.util.LruCache
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Composable
fun ImageGrid(
    urls: List<String>,
) {
    val cache = remember { LruCache<String, Boolean>(100) }
    val coroutineScope = rememberCoroutineScope()

    LazyVerticalGrid(
        columns = GridCells.Adaptive(120.dp),
        modifier = Modifier.fillMaxSize()
    ) {
        items(urls.size) { index ->
            val url = urls[index]

            AsyncImage(
                model = url,
                contentDescription = "Image $index",
                modifier = Modifier.fillMaxSize(),
                onSuccess = { cache.put(url, true) },
                onError = { cache.put(url, false) },
                onLoading = {
                    coroutineScope.launch {
                        // Delay if not cached
                        if (cache.get(url) == null) {
                            delay(100)
                        }
                    }
                }
            )
        }
    }
}