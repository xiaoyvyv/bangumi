package com.xiaoyv.bangumi.features.main.tab.rakuen

import com.xiaoyv.bangumi.features.main.tab.rakuen.business.RaKuenViewModel
import com.xiaoyv.bangumi.features.main.tab.rakuen.page.RaKuenPageViewModel
import com.xiaoyv.bangumi.shared.ui.components.Text
import org.koin.core.module.dsl.viewModel
import org.koin.core.module.dsl.viewModelOf
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import com.xiaoyv.bangumi.shared.ui.components.ListDetailSceneStrategy
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.sp
import com.xiaoyv.bangumi.shared.ui.component.navigation.Screen
import com.xiaoyv.bangumi.shared.ui.component.navigation.navScope
import com.xiaoyv.bangumi.shared.ui.component.navigation.navigator
import org.koin.compose.viewmodel.koinViewModel
import org.koin.core.parameter.parametersOf
import org.koin.dsl.module
import org.koin.dsl.navigation3.navigation

val raKuenModule = module {
    viewModelOf(::RaKuenViewModel)
    viewModel { (type: String) ->
        RaKuenPageViewModel(ugcRepository = get(), type = type)
    }

    navScope {
        navigation<Screen.RaKuen>(
            metadata = ListDetailSceneStrategy.listPane(
                detailPlaceholder = {
                    Column(
                        modifier = Modifier.fillMaxSize(),
                        verticalArrangement = Arrangement.Center,
                    ) {
                        Text("Choose a product from the list", fontSize = 26.sp)
                    }
                }
            )
        ) { key ->
            RaKuenRoute(
                viewModel = koinViewModel { parametersOf(key) },
                onNavScreen = { navigator.navigate(it) },
                onNavUp = { navigator.goBack() }
            )
        }
    }
}
