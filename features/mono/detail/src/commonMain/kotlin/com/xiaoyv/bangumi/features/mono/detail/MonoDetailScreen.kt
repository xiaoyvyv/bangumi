package com.xiaoyv.bangumi.features.mono.detail

import androidx.compose.foundation.background
import androidx.compose.foundation.basicMarquee
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.paging.compose.LazyPagingItems
import androidx.paging.compose.collectAsLazyPagingItems
import com.xiaoyv.bangumi.core_resource.resources.Res
import com.xiaoyv.bangumi.core_resource.resources.global_image
import com.xiaoyv.bangumi.core_resource.resources.ic_action_bookmark_add
import com.xiaoyv.bangumi.core_resource.resources.ic_action_bookmark_added
import com.xiaoyv.bangumi.core_resource.resources.ic_action_create
import com.xiaoyv.bangumi.core_resource.resources.subject_action_more
import com.xiaoyv.bangumi.features.index.page.dialog.IndexDialog
import com.xiaoyv.bangumi.features.mono.detail.business.MonoDetailEvent
import com.xiaoyv.bangumi.features.mono.detail.business.MonoDetailState
import com.xiaoyv.bangumi.features.mono.detail.business.MonoDetailViewModel
import com.xiaoyv.bangumi.features.mono.detail.page.MonoDetailAlbumScreen
import com.xiaoyv.bangumi.features.mono.detail.page.MonoDetailCastsScreen
import com.xiaoyv.bangumi.features.mono.detail.page.MonoDetailCollabsScreen
import com.xiaoyv.bangumi.features.mono.detail.page.MonoDetailCollectionsScreen
import com.xiaoyv.bangumi.features.mono.detail.page.MonoDetailIndexScreen
import com.xiaoyv.bangumi.features.mono.detail.page.MonoDetailMainScreen
import com.xiaoyv.bangumi.features.mono.detail.page.MonoDetailPicturesScreen
import com.xiaoyv.bangumi.features.mono.detail.page.MonoDetailWorksScreen
import com.xiaoyv.bangumi.features.pixiv.illust.page.IllustPageRoute
import com.xiaoyv.bangumi.shared.core.mvi.UiState
import com.xiaoyv.bangumi.shared.core.mvi.rememberInterceptEvent
import com.xiaoyv.bangumi.shared.core.types.ButtonType
import com.xiaoyv.bangumi.shared.core.types.IndexCatType
import com.xiaoyv.bangumi.shared.core.types.MonoDetailTab
import com.xiaoyv.bangumi.shared.core.types.MonoType
import com.xiaoyv.bangumi.shared.core.types.PublishPostType
import com.xiaoyv.bangumi.shared.core.types.list.ListIllustType
import com.xiaoyv.bangumi.shared.core.types.pixiv.PixivIllustSearchMode
import com.xiaoyv.bangumi.shared.core.types.pixiv.PixivIllustSearchRating
import com.xiaoyv.bangumi.shared.core.types.pixiv.PixivIllustrationSearchType
import com.xiaoyv.bangumi.shared.data.manager.shared.LocalSharedState
import com.xiaoyv.bangumi.shared.data.model.request.bgm.IndexCreateParam
import com.xiaoyv.bangumi.shared.data.model.request.list.pixiv.IllustSearchBody
import com.xiaoyv.bangumi.shared.data.model.request.list.pixiv.ListIllustParam
import com.xiaoyv.bangumi.shared.data.model.response.image.ComposeGallery
import com.xiaoyv.bangumi.shared.ui.component.action.LocalActionHandler
import com.xiaoyv.bangumi.shared.ui.component.bar.BgmTopAppBar
import com.xiaoyv.bangumi.shared.ui.component.chip.DropMenuActionButton
import com.xiaoyv.bangumi.shared.ui.component.dialog.sheet.rememberSheetDialogState
import com.xiaoyv.bangumi.shared.ui.component.image.ImageColorState
import com.xiaoyv.bangumi.shared.ui.component.image.StateImage
import com.xiaoyv.bangumi.shared.ui.component.image.rememberImageColorState
import com.xiaoyv.bangumi.shared.ui.component.layout.BgmCollapsingScaffold
import com.xiaoyv.bangumi.shared.ui.component.layout.rememberCollapsingScaffoldState
import com.xiaoyv.bangumi.shared.ui.component.layout.state.StateLayout
import com.xiaoyv.bangumi.shared.ui.component.navigation.Screen
import com.xiaoyv.bangumi.shared.ui.component.pager.BgmTabHorizontalPager
import com.xiaoyv.bangumi.shared.ui.component.pager.rememberPagerState
import com.xiaoyv.bangumi.shared.ui.component.tab.rememberButtonTypeMenu
import com.xiaoyv.bangumi.shared.ui.component.text.StarColor
import com.xiaoyv.bangumi.shared.ui.kts.collectBaseSideEffect
import com.xiaoyv.bangumi.shared.ui.platform.component.image.BlurImage
import com.xiaoyv.bangumi.shared.ui.theme.ContentMargin
import com.xiaoyv.bangumi.shared.ui.theme.ContentMarginHalf
import kotlinx.coroutines.flow.drop
import kotlinx.coroutines.launch
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.resources.vectorResource
import org.orbitmvi.orbit.compose.collectAsState

@Composable
fun MonoDetailRoute(
    viewModel: MonoDetailViewModel,
    onNavUp: () -> Unit,
    onNavScreen: (Screen) -> Unit,
) {
    val baseState by viewModel.collectAsState()
    val animePicImageItems = viewModel.animePicImages.collectAsLazyPagingItems()
    val pixivImageItems = viewModel.pixivImages.collectAsLazyPagingItems()

    viewModel.collectBaseSideEffect {

    }

    MonoDetailScreen(
        uiState = baseState,
        pixivImageItems = pixivImageItems,
        animePicImageItems = animePicImageItems,
        onActionEvent = viewModel::onEvent,
        onUiEvent = {
            when (it) {
                is MonoDetailEvent.UI.OnNavUp -> onNavUp()
                is MonoDetailEvent.UI.OnNavScreen -> onNavScreen(it.screen)
                else -> Unit
            }
        },
    )
}

@Composable
private fun MonoDetailScreen(
    uiState: UiState<MonoDetailState>,
    pixivImageItems: LazyPagingItems<ComposeGallery>,
    animePicImageItems: LazyPagingItems<ComposeGallery>,
    onUiEvent: (MonoDetailEvent.UI) -> Unit,
    onActionEvent: (MonoDetailEvent.Action) -> Unit,
) {
    val imageColorState = rememberImageColorState()
    val collapsingState = rememberCollapsingScaffoldState()
    val tabs = uiState.data.rememberTabs()
    val pagerState = rememberPagerState { tabs.size }

    LaunchedEffect(pagerState, collapsingState) {
        snapshotFlow { pagerState.currentPage }
            .drop(1)
            .collect { page ->
                if (page != 0) {
                    collapsingState.collapse()
                }
            }
    }

    BgmCollapsingScaffold(
        modifier = Modifier.fillMaxSize(),
        collapsingState = collapsingState,
        topBar = { progressProvider ->
            val progress = progressProvider()
            val iconColor = androidx.compose.ui.graphics.lerp(
                imageColorState.contentColor,
                MaterialTheme.colorScheme.onSurface,
                progress
            )
            BgmTopAppBar(
                modifier = Modifier.fillMaxWidth(),
                title = uiState.data.mono.displayName,
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surface.copy(alpha = progress),
                    titleContentColor = MaterialTheme.colorScheme.onSurface.copy(alpha = progress),
                    navigationIconContentColor = iconColor,
                    actionIconContentColor = iconColor.copy(alpha = 0.75f)
                ),
                actions = {
                    uiState.data.run {
                        val actionHandler = LocalActionHandler.current
                        val sharedState = LocalSharedState.current
                        val sheetDialogState = rememberSheetDialogState()

                        IndexDialog(
                            state = sheetDialogState,
                            target = remember(mono) {
                                IndexCreateParam(
                                    cat = if (type == MonoType.PERSON) IndexCatType.PERSON else IndexCatType.CHARACTER,
                                    displayName = mono.displayName,
                                    sid = mono.id
                                )
                            }
                        )

                        IconButton(
                            onClick = {
                                onUiEvent(
                                    MonoDetailEvent.UI.OnNavScreen(
                                        Screen.PublishMain(
                                            type = if (type == MonoType.PERSON) PublishPostType.COMMENT_PERSON else PublishPostType.COMMENT_CHARACTER,
                                            publishAttachId = mono.id.toString()
                                        )
                                    )
                                )
                            }
                        ) {
                            Icon(
                                imageVector = vectorResource(Res.drawable.ic_action_create),
                                contentDescription = stringResource(Res.string.subject_action_more)
                            )
                        }


                        IconButton(onClick = { onActionEvent(MonoDetailEvent.Action.OnToggleBookmarkMono) }) {
                            Icon(
                                imageVector = if (mono.collectedAt > 0) vectorResource(Res.drawable.ic_action_bookmark_added) else vectorResource(Res.drawable.ic_action_bookmark_add),
                                contentDescription = stringResource(Res.string.global_image),
                                tint = if (mono.collectedAt > 0) StarColor else LocalContentColor.current
                            )
                        }

                        DropMenuActionButton(
                            options = rememberButtonTypeMenu {
                                add(ButtonType.AddToIndex)
                                add(ButtonType.Share)
                                add(ButtonType.CopyLink)
                                add(ButtonType.OpenInBrowser)
                            }
                        ) { item ->
                            when (item.type) {
                                ButtonType.AddToIndex -> {
                                    if (sharedState.isLogin) sheetDialogState.show() else {
                                        onUiEvent(MonoDetailEvent.UI.OnNavScreen(Screen.SignIn))
                                    }
                                }

                                ButtonType.Share -> actionHandler.shareContent(mono.shareUrl(type))
                                ButtonType.OpenInBrowser -> actionHandler.openInBrowser(mono.shareUrl(type))
                                ButtonType.CopyLink -> actionHandler.copyContent(mono.shareUrl(type))
                                else -> Unit
                            }
                        }
                    }
                },
                onNavigationClick = { onUiEvent(MonoDetailEvent.UI.OnNavUp) }
            )
        },
        collapse = {
            uiState.data.run {
                MonoDetailScreenHeader(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(300.dp)
                        .background(MaterialTheme.colorScheme.secondaryContainer),
                    insets = it,
                    state = this,
                    imageColorState = imageColorState,
                    onUiEvent = onUiEvent,
                    onActionEvent = onActionEvent
                )
            }
        },
        content = { _ ->
            StateLayout(
                modifier = Modifier.fillMaxSize(),
                onRefresh = { onActionEvent(MonoDetailEvent.Action.OnRefresh(it)) },
                uiState = uiState,
            ) { state ->
                MonoDetailScreenContent(
                    state = state,
                    pixivImageItems = pixivImageItems,
                    animePicImageItems = animePicImageItems,
                    pagerState = pagerState,
                    onUiEvent = onUiEvent,
                    onActionEvent = onActionEvent
                )
            }
        }
    )
}

@Composable
private fun MonoDetailScreenHeader(
    modifier: Modifier,
    insets: PaddingValues,
    state: MonoDetailState,
    imageColorState: ImageColorState,
    onUiEvent: (MonoDetailEvent.UI) -> Unit,
    onActionEvent: (MonoDetailEvent.Action) -> Unit,
) {
    Box(modifier = modifier) {
        BlurImage(
            modifier = Modifier.matchParentSize(),
            contentScale = ContentScale.FillBounds,
            model = state.mono.images.displayGridImage,
            contentDescription = state.mono.displayName,
            onState = imageColorState.onImageState
        )

        CompositionLocalProvider(
            LocalContentColor provides imageColorState.contentColor
        ) {
            Row(
                modifier = Modifier
                    .matchParentSize()
                    .padding(insets)
            ) {
                StateImage(
                    modifier = Modifier
                        .padding(
                            top = ContentMarginHalf,
                            bottom = ContentMargin,
                            start = ContentMargin,
                            end = ContentMarginHalf
                        )
                        .fillMaxHeight()
                        .aspectRatio(3 / 4f)
                        .clickable { onUiEvent(MonoDetailEvent.UI.OnNavScreen(Screen.PreviewMain(state.mono.images.displayOriginalUrl))) },
                    shape = MaterialTheme.shapes.small,
                    model = state.mono.images.displayMediumImage,
                    alignment = Alignment.TopCenter,
                    contentDescription = stringResource(Res.string.global_image)
                )

                Column(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight()
                        .padding(
                            top = ContentMarginHalf,
                            bottom = ContentMargin,
                            start = ContentMarginHalf,
                            end = ContentMargin
                        ),
                    verticalArrangement = Arrangement.spacedBy(ContentMarginHalf)
                ) {
                    Text(
                        text = state.mono.displayName,
                        style = MaterialTheme.typography.titleLarge,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )

                    Text(
                        modifier = Modifier.basicMarquee(),
                        text = state.mono.name,
                        style = MaterialTheme.typography.bodyLarge,
                        maxLines = 1,
                    )

                    // 职业
                    Text(
                        text = "",
                        style = MaterialTheme.typography.bodySmall,
                        color = LocalContentColor.current.copy(alpha = 0.75f),
                        maxLines = 1,
                        overflow = TextOverflow.MiddleEllipsis,
                    )

                    Spacer(modifier = Modifier.weight(1f))
                }
            }
        }
    }
}

@Composable
private fun MonoDetailScreenContent(
    state: MonoDetailState,
    pixivImageItems: LazyPagingItems<ComposeGallery>,
    animePicImageItems: LazyPagingItems<ComposeGallery>,
    pagerState: androidx.compose.foundation.pager.PagerState,
    onUiEvent: (MonoDetailEvent.UI) -> Unit,
    onActionEvent: (MonoDetailEvent.Action) -> Unit,
) {
    val tabs = state.rememberTabs()
    val scope = rememberCoroutineScope()

    BgmTabHorizontalPager(
        modifier = Modifier.fillMaxSize(),
        pagerState = pagerState,
        tabs = tabs,
    ) {
        when (tabs[it].type) {
            MonoDetailTab.OVERVIEW -> MonoDetailMainScreen(
                state = state,
                onUiEvent = rememberInterceptEvent(onUiEvent) { event ->
                    if (event is MonoDetailEvent.UI.OnSelectedPageType) {
                        scope.launch {
                            pagerState.animateScrollToPage(tabs.indexOfFirst { tab -> tab.type == event.page })
                        }
                    }
                    false
                },
                onActionEvent = onActionEvent
            )

            MonoDetailTab.WORKS -> MonoDetailWorksScreen(
                state = state,
                onUiEvent = onUiEvent,
                onActionEvent = onActionEvent
            )

            MonoDetailTab.CASTS -> MonoDetailCastsScreen(
                state = state,
                onUiEvent = onUiEvent,
                onActionEvent = onActionEvent
            )

            MonoDetailTab.COLLABS -> MonoDetailCollabsScreen(
                state = state,
                onUiEvent = onUiEvent,
                onActionEvent = onActionEvent
            )

            MonoDetailTab.ALBUM -> MonoDetailAlbumScreen(
                state = state,
                onUiEvent = onUiEvent,
                onActionEvent = onActionEvent
            )

            MonoDetailTab.COLLECTIONS -> MonoDetailCollectionsScreen(
                state = state,
                onUiEvent = onUiEvent,
                onActionEvent = onActionEvent
            )

            MonoDetailTab.ANIME_PICTURES -> MonoDetailPicturesScreen(
                state = state,
                imageItems = animePicImageItems,
                onUiEvent = onUiEvent,
                onActionEvent = onActionEvent
            )

            MonoDetailTab.PIXIV -> IllustPageRoute(
                param = ListIllustParam(
                    type = ListIllustType.SEARCH,
                    search = IllustSearchBody(
                        keyword = state.mono.name,
                        rating = PixivIllustSearchRating.ALL,
                        searchMode = PixivIllustSearchMode.TAG_PARTIAL,
                        illustrationType = PixivIllustrationSearchType.ILLUST,
                    )
                ),
                onNavScreen = { onUiEvent(MonoDetailEvent.UI.OnNavScreen(it)) }
            )

            MonoDetailTab.INDEX -> MonoDetailIndexScreen(
                state = state,
                onUiEvent = onUiEvent,
                onActionEvent = onActionEvent
            )
        }
    }
}
