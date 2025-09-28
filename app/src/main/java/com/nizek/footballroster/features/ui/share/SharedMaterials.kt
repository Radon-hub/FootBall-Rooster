package com.nizek.footballroster.features.ui.share
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.LocalTextStyle
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import coil.compose.rememberAsyncImagePainter
import com.bumptech.glide.Glide
import com.skydoves.landscapist.glide.GlideImage


@Preview
@Composable
private fun showtopbar() {
    SharedMaterials.TopBar {

    }
}

object SharedMaterials {

    @Composable
    fun CircularImage(modifier: Modifier = Modifier,url: String, size: Dp=100.dp, border: Boolean = false) {
        val color = Theme.colors

        Image(
            painter = rememberAsyncImagePainter(url),
            contentDescription = "Circular image",
            modifier = modifier
                .size(size)
                .clip(CircleShape)
                .then(if(border) Modifier.border(4.dp,color.primaryMain,CircleShape) else Modifier),
            contentScale = ContentScale.Crop
        )
    }


    @Composable
    fun TopBar(
        modifier: Modifier = Modifier,
        end: @Composable (RowScope.() -> Unit)? = null,
        start: @Composable (RowScope.() -> Unit)? = null,
        content: @Composable (BoxScope.() -> Unit)?,
    ) {

        val typography = Theme.typography
        val color = Theme.colors

        val statusBarHeight = StatusBarHeight.current

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .background(color.backgroundDarkMedium),
            elevation = CardDefaults.cardElevation(
                defaultElevation = 10.dp
            ),
            shape = RoundedCornerShape(0.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(color.backgroundDarkMedium)
                    .padding(paddingValues = PaddingValues(bottom = 14.dp,top = (statusBarHeight + 10.dp), start = 18.dp, end = 18.dp))
                    .then(modifier),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Row(
                    modifier = Modifier.weight(1f),
                    horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.Start),
                    content = { start?.invoke(this) }
                )
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier.padding(paddingValues = PaddingValues(horizontal = 4.dp)),
                    content = {
                        CompositionLocalProvider(
                            LocalTextStyle provides typography.h1.copy(color = color.textPrimary)
                        ) {
                            content?.invoke(this)
                        }
                    }
                )
                Row(
                    modifier = Modifier
                        .weight(1f),
                    horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.End),
                    content = { end?.invoke(this) }
                )
            }
        }

    }
}