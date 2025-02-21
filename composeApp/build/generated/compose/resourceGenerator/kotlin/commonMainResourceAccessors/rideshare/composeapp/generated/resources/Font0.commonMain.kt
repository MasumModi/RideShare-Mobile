@file:OptIn(org.jetbrains.compose.resources.InternalResourceApi::class)

package rideshare.composeapp.generated.resources

import kotlin.OptIn
import kotlin.String
import kotlin.collections.MutableMap
import org.jetbrains.compose.resources.FontResource
import org.jetbrains.compose.resources.InternalResourceApi

private object CommonMainFont0 {
  public val lato_regular: FontResource by 
      lazy { init_lato_regular() }

  public val open_sans_italic: FontResource by 
      lazy { init_open_sans_italic() }

  public val open_sans_regular: FontResource by 
      lazy { init_open_sans_regular() }
}

@InternalResourceApi
internal fun _collectCommonMainFont0Resources(map: MutableMap<String, FontResource>) {
  map.put("lato_regular", CommonMainFont0.lato_regular)
  map.put("open_sans_italic", CommonMainFont0.open_sans_italic)
  map.put("open_sans_regular", CommonMainFont0.open_sans_regular)
}

internal val Res.font.lato_regular: FontResource
  get() = CommonMainFont0.lato_regular

private fun init_lato_regular(): FontResource = org.jetbrains.compose.resources.FontResource(
  "font:lato_regular",
    setOf(
      org.jetbrains.compose.resources.ResourceItem(setOf(),
    "composeResources/rideshare.composeapp.generated.resources/font/lato_regular.ttf", -1, -1),
    )
)

internal val Res.font.open_sans_italic: FontResource
  get() = CommonMainFont0.open_sans_italic

private fun init_open_sans_italic(): FontResource = org.jetbrains.compose.resources.FontResource(
  "font:open_sans_italic",
    setOf(
      org.jetbrains.compose.resources.ResourceItem(setOf(),
    "composeResources/rideshare.composeapp.generated.resources/font/open_sans_italic.ttf", -1, -1),
    )
)

internal val Res.font.open_sans_regular: FontResource
  get() = CommonMainFont0.open_sans_regular

private fun init_open_sans_regular(): FontResource = org.jetbrains.compose.resources.FontResource(
  "font:open_sans_regular",
    setOf(
      org.jetbrains.compose.resources.ResourceItem(setOf(),
    "composeResources/rideshare.composeapp.generated.resources/font/open_sans_regular.ttf", -1, -1),
    )
)
