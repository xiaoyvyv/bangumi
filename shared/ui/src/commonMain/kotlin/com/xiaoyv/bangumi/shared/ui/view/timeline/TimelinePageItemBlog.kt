package com.xiaoyv.bangumi.shared.ui.view.timeline

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.xiaoyv.bangumi.core_resource.resources.Res
import com.xiaoyv.bangumi.core_resource.resources.timeline_reply_cnt
import com.xiaoyv.bangumi.shared.data.model.response.bgm.ComposeBlogEntry
import com.xiaoyv.bangumi.shared.data.model.response.bgm.timeline.ComposeTimeline
import com.xiaoyv.bangumi.shared.ui.components.MaterialTheme
import com.xiaoyv.bangumi.shared.ui.components.OutlinedCard
import com.xiaoyv.bangumi.shared.ui.components.Text
import com.xiaoyv.bangumi.shared.ui.theme.ContentMarginHalf
import org.jetbrains.compose.resources.stringResource

@Composable
internal fun TimelinePageItemBlog(
    item: ComposeTimeline,
    onClick: (ComposeBlogEntry) -> Unit,
    contentPaddings: PaddingValues = PaddingValues(12.dp),
) {
    OutlinedCard(modifier = Modifier.fillMaxWidth(), onClick = { onClick(item.memo.blog) }) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(contentPaddings),
            verticalArrangement = Arrangement.spacedBy(ContentMarginHalf)
        ) {
            Text(
                text = item.memo.blog.title,
                style = MaterialTheme.typography.bodyLarge.copy(
                    color = MaterialTheme.colorScheme.onSurface,
                    fontWeight = FontWeight.SemiBold
                )
            )
            if (item.memo.blog.summary.isNotBlank()) Text(
                text = item.memo.blog.summary,
                style = MaterialTheme.typography.bodyMedium.copy(
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                ),
                maxLines = 3,
                overflow = TextOverflow.Ellipsis
            )
            if (item.memo.blog.replies > 0) Text(
                text = stringResource(Res.string.timeline_reply_cnt, item.memo.blog.replies),
                style = MaterialTheme.typography.bodySmall.copy(
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            )
        }
    }
}
