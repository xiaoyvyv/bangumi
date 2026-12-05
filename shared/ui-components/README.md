# 公共 UI 组件

本模块为项目提供统一的 Compose 组件接口，支持 Material 和 Miuix 两种风格。业务代码从
`com.xiaoyv.bangumi.shared.ui.components` 导入组件、主题和 Defaults，继续使用 Material 风格的
参数与插槽。

```kotlin
import com.xiaoyv.bangumi.shared.ui.components.Button
import com.xiaoyv.bangumi.shared.ui.components.ButtonDefaults
import com.xiaoyv.bangumi.shared.ui.components.MaterialTheme
import com.xiaoyv.bangumi.shared.ui.components.Text

Button(
    onClick = onClick,
    colors = ButtonDefaults.buttonColors(
        containerColor = MaterialTheme.colorScheme.primary,
    ),
) {
    Text(text = label)
}
```

应用根主题 `BgmAppTheme` 根据已保存的界面风格和深浅色设置提供对应主题。用户可在界面设置中
切换风格；新增业务页面应继续使用该主题，不需要单独读取设置。预览或组件测试可通过
`ProvideUiStyle(style, darkTheme)` 显式指定风格。

组件优先使用对应风格的实现。对于 Miuix 原生组件无法表达的窗口属性或交互参数，公共层会使用
兼容实现以保留调用方的配置。默认弹窗在两套原生窗口之间切换时，窗口内容中的临时组合状态可能
重建；需要跨窗口保留的数据应由调用方提升到弹窗外部。

业务模块可直接依赖 `projects.shared.uiComponents`；`shared/ui-material3` 保留为旧依赖入口。
公共组件测试位于 `src/commonTest`，可通过 `:shared:ui-components:jvmTest` 执行。
