package com.xiaoyv.bangumi.features.main.tab.profile

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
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
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.xiaoyv.bangumi.core_resource.resources.Res
import com.xiaoyv.bangumi.core_resource.resources.global_edit
import com.xiaoyv.bangumi.core_resource.resources.global_image
import com.xiaoyv.bangumi.core_resource.resources.global_message
import com.xiaoyv.bangumi.core_resource.resources.global_more
import com.xiaoyv.bangumi.core_resource.resources.global_notification
import com.xiaoyv.bangumi.core_resource.resources.global_settings
import com.xiaoyv.bangumi.core_resource.resources.ic_section_edit
import com.xiaoyv.bangumi.core_resource.resources.ic_section_mail
import com.xiaoyv.bangumi.core_resource.resources.ic_section_menu
import com.xiaoyv.bangumi.core_resource.resources.ic_section_notification
import com.xiaoyv.bangumi.core_resource.resources.ic_section_settings
import com.xiaoyv.bangumi.core_resource.resources.login_first_tip
import com.xiaoyv.bangumi.features.main.tab.profile.business.ProfileEvent
import com.xiaoyv.bangumi.features.main.tab.profile.business.ProfileState
import com.xiaoyv.bangumi.features.main.tab.profile.business.ProfileViewModel
import com.xiaoyv.bangumi.features.main.tab.profile.page.ProfileBlogScreen
import com.xiaoyv.bangumi.features.main.tab.profile.page.ProfileCollectionScreen
import com.xiaoyv.bangumi.features.main.tab.profile.page.ProfileFriendScreen
import com.xiaoyv.bangumi.features.main.tab.profile.page.ProfileGroupScreen
import com.xiaoyv.bangumi.features.main.tab.profile.page.ProfileIndexScreen
import com.xiaoyv.bangumi.features.main.tab.profile.page.ProfileMonoScreen
import com.xiaoyv.bangumi.shared.core.mvi.UiState
import com.xiaoyv.bangumi.shared.core.types.ProfileTab
import com.xiaoyv.bangumi.shared.core.utils.clickWithoutRipped
import com.xiaoyv.bangumi.shared.data.manager.shared.LocalSharedState
import com.xiaoyv.bangumi.shared.data.manager.shared.currentUser
import com.xiaoyv.bangumi.shared.ui.component.bar.BgmTopAppBar
import com.xiaoyv.bangumi.shared.ui.component.chip.DropMenuActionButton
import com.xiaoyv.bangumi.shared.ui.component.image.ImageColorState
import com.xiaoyv.bangumi.shared.ui.component.image.StateImage
import com.xiaoyv.bangumi.shared.ui.component.image.rememberImageColorState
import com.xiaoyv.bangumi.shared.ui.component.layout.BgmCollapsingScaffold
import com.xiaoyv.bangumi.shared.ui.component.layout.BgmRequireLogin
import com.xiaoyv.bangumi.shared.ui.component.layout.rememberCollapsingScaffoldState
import com.xiaoyv.bangumi.shared.ui.component.layout.state.StateLayout
import com.xiaoyv.bangumi.shared.ui.component.navigation.Screen
import com.xiaoyv.bangumi.shared.ui.component.pager.BgmTabHorizontalPager
import com.xiaoyv.bangumi.shared.ui.component.pager.rememberPagerState
import com.xiaoyv.bangumi.shared.ui.kts.collectBaseSideEffect
import com.xiaoyv.bangumi.shared.ui.platform.component.image.BlurImage
import com.xiaoyv.bangumi.shared.ui.theme.ContentMarginHalf
import com.xiaoyv.bangumi.shared.ui.theme.PreviewColumn
import kotlinx.coroutines.flow.drop
import kotlinx.coroutines.launch
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource
import org.orbitmvi.orbit.compose.collectAsState
import com.xiaoyv.bangumi.shared.ui.component.scroll.rememberScrollUpScrollState as rememberScrollState

@Composable
fun ProfileRoute(
    viewModel: ProfileViewModel,
    onNavUp: () -> Unit,
    onNavScreen: (Screen) -> Unit,
) {
    val baseState by viewModel.collectAsState()

    viewModel.collectBaseSideEffect {

    }

    ProfileScreen(
        uiState = baseState,
        onActionEvent = viewModel::onEvent,
        onUiEvent = {
            when (it) {
                is ProfileEvent.UI.OnNavUp -> onNavUp()
                is ProfileEvent.UI.OnNavScreen -> onNavScreen(it.screen)
            }
        }
    )
}

@Composable
private fun ProfileScreen(
    uiState: UiState<ProfileState>,
    onUiEvent: (ProfileEvent.UI) -> Unit,
    onActionEvent: (ProfileEvent.Action) -> Unit,
) {
    val scrollState = rememberScrollState()
    val user = currentUser()
    val sharedState = LocalSharedState.current
    val imageColorState = rememberImageColorState()
    val collapsingState = rememberCollapsingScaffoldState()
    val pagerState = rememberPagerState { uiState.data.tabs.size }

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
        state = scrollState,
        collapsingState = collapsingState,
        topBar = { progressProvider ->
            val progress = progressProvider()
            val iconColor = androidx.compose.ui.graphics.lerp(
                imageColorState.contentColor,
                MaterialTheme.colorScheme.onSurface,
                progress
            )
            BgmTopAppBar(
                title = currentUser().nickname,
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surface.copy(alpha = progress),
                    titleContentColor = MaterialTheme.colorScheme.onSurface.copy(alpha = progress),
                    navigationIconContentColor = iconColor,
                    actionIconContentColor = iconColor.copy(alpha = 0.75f)
                ),
                navigationIcon = {
                    DropMenuActionButton(
                        iconPainter = painterResource(Res.drawable.ic_section_menu),
                        iconContentDescription = stringResource(Res.string.global_more),
                        options = uiState.data.topBarMenu
                    ) { item ->
                        val target = if (sharedState.isLogin) {
                            Screen.UserDetail(user.username, tab = item.type)
                        } else {
                            Screen.SignIn
                        }
                        onUiEvent(ProfileEvent.UI.OnNavScreen(target))
                    }
                },
                actions = {
                    BadgedBox(
                        badge = {
                            if (sharedState.unread.notifyCount > 0) {
                                Badge { Text(text = sharedState.unread.notifyCount.toString()) }
                            }
                        },
                        content = {
                            IconButton(onClick = { onUiEvent(ProfileEvent.UI.OnNavScreen(Screen.Notification)) }) {
                                Icon(
                                    painter = painterResource(Res.drawable.ic_section_notification),
                                    contentDescription = stringResource(Res.string.global_notification)
                                )
                            }
                        }
                    )
                    Spacer(Modifier.width(ContentMarginHalf))
                    BadgedBox(
                        badge = {
                            if (sharedState.unread.pmCount > 0) {
                                Badge { Text(text = sharedState.unread.pmCount.toString()) }
                            }
                        },
                        content = {
                            IconButton(onClick = { onUiEvent(ProfileEvent.UI.OnNavScreen(Screen.MessageMain)) }) {
                                Icon(
                                    painter = painterResource(Res.drawable.ic_section_mail),
                                    contentDescription = stringResource(Res.string.global_message)
                                )
                            }
                        }
                    )
                    Spacer(Modifier.width(ContentMarginHalf))
                    IconButton(onClick = { onUiEvent(ProfileEvent.UI.OnNavScreen(Screen.SettingsMain)) }) {
                        Icon(
                            painter = painterResource(Res.drawable.ic_section_settings),
                            contentDescription = stringResource(Res.string.global_settings)
                        )
                    }
                },
            )
        },
        collapse = {
            uiState.data.run {
                ProfileScreenHeader(state = this, it, imageColorState, onUiEvent, onActionEvent)
            }
        }
    ) { _ ->
        StateLayout(
            modifier = Modifier.fillMaxSize(),
            uiState = uiState,
        ) { state ->
            val scope = rememberCoroutineScope()
            ProfileScreenContent(state, pagerState, onUiEvent, onActionEvent) {
                scope.launch { scrollState.animateScrollTo(scrollState.maxValue) }
            }
        }
    }
}

@Composable
private fun ProfileScreenHeader(
    state: ProfileState,
    padding: PaddingValues,
    imageColorState: ImageColorState,
    onUiEvent: (ProfileEvent.UI) -> Unit,
    onActionEvent: (ProfileEvent.Action) -> Unit,
) {
    Box(
        Modifier
            .fillMaxWidth()
            .height(300.dp)
            .background(MaterialTheme.colorScheme.primaryContainer)
    ) {
        val currentUser = currentUser()
        val avatar = currentUser.avatar.displayMediumImage

        BlurImage(
            modifier = Modifier.fillMaxSize(),
            model = avatar,
            contentDescription = stringResource(Res.string.global_image),
            androidSampling = if (avatar.isBlank()) 20f else 5f,
            onState = imageColorState.onImageState
        )

        CompositionLocalProvider(
            LocalContentColor provides imageColorState.contentColor
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(ContentMarginHalf, Alignment.CenterVertically)
            ) {
                Box(modifier = Modifier.clickWithoutRipped { onUiEvent(ProfileEvent.UI.OnNavScreen(Screen.SettingsAccount)) }) {
                    StateImage(
                        modifier = Modifier
                            .size(80.dp)
                            .border(2.dp, MaterialTheme.colorScheme.surface, CircleShape),
                        model = avatar,
                        shape = CircleShape,
                    )
                    Icon(
                        modifier = Modifier
                            .align(Alignment.BottomEnd)
                            .size(24.dp)
                            .background(MaterialTheme.colorScheme.surface, CircleShape)
                            .padding(4.dp),
                        painter = painterResource(Res.drawable.ic_section_edit),
                        tint = MaterialTheme.colorScheme.onSurface,
                        contentDescription = stringResource(Res.string.global_edit)
                    )
                }
                Text(
                    modifier = Modifier.padding(top = ContentMarginHalf),
                    text = currentUser.nickname.ifBlank { stringResource(Res.string.login_first_tip) },
                    style = MaterialTheme.typography.titleLarge
                )
                Text(
                    text = "@" + currentUser.username.ifBlank { "bangumi" },
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }
    }
}

@Composable
private fun ProfileScreenContent(
    state: ProfileState,
    pagerState: androidx.compose.foundation.pager.PagerState,
    onUiEvent: (ProfileEvent.UI) -> Unit,
    onActionEvent: (ProfileEvent.Action) -> Unit,
    onTabSelected: (Int) -> Unit,
) {
    BgmRequireLogin(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState()),
    ) {
        BgmTabHorizontalPager(
            modifier = Modifier.fillMaxSize(),
            pagerState = pagerState,
            onTabSelected = onTabSelected,
            tabs = state.tabs,
        ) {
            when (state.tabs[it].type) {
                ProfileTab.COLLECTION -> ProfileCollectionScreen(state, onUiEvent, onActionEvent)
                ProfileTab.MONO -> ProfileMonoScreen(state, onUiEvent, onActionEvent)
                ProfileTab.BLOG -> ProfileBlogScreen(state, onUiEvent, onActionEvent)
                ProfileTab.INDEX -> ProfileIndexScreen(state, onUiEvent, onActionEvent)
                ProfileTab.GROUP -> ProfileGroupScreen(state, onUiEvent, onActionEvent)
                ProfileTab.FRIEND -> ProfileFriendScreen(state, onUiEvent, onActionEvent)
            }
        }
    }
}

@Preview
@Composable
private fun PreviewProfileScreen() {
    PreviewColumn(modifier = Modifier.fillMaxSize()) {
        ProfileScreen(
            uiState = UiState(
                ProfileState()
            ),
            onUiEvent = {},
            onActionEvent = {}
        )
    }
}
