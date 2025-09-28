package com.nizek.footballroster.features.ui.share

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

fun LazyListScope.state(
    state: UIState,
    content: @Composable (() -> Unit)? = null,
    loading: @Composable () -> Unit = { LoadingItem() },
    failure: @Composable () -> Unit = { FailureItem() },
) {
    item() {
        when (state) {
            is UIState.Fetching -> {
                if (state.isLoading) {
                    loading()
                } else {
                    content?.invoke()
                }
            }

            is UIState.Failure -> failure()
            UIState.NoData -> { return@item }
        }
    }
}

@Composable
fun LoadingItem() {
    Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
        CircularProgressIndicator(
            modifier = Modifier
                .width(28.dp)
        )
    }
}

@Composable
fun FailureItem() {
    Text(text = "Error")
}