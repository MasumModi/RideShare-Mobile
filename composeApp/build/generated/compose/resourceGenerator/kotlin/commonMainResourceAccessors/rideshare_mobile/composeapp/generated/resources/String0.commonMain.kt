@file:OptIn(org.jetbrains.compose.resources.InternalResourceApi::class)

package rideshare_mobile.composeapp.generated.resources

import kotlin.OptIn
import kotlin.String
import kotlin.collections.MutableMap
import org.jetbrains.compose.resources.InternalResourceApi
import org.jetbrains.compose.resources.StringResource

private object CommonMainString0 {
  public val web_client_id: StringResource by 
      lazy { init_web_client_id() }
}

@InternalResourceApi
internal fun _collectCommonMainString0Resources(map: MutableMap<String, StringResource>) {
  map.put("web_client_id", CommonMainString0.web_client_id)
}

internal val Res.string.web_client_id: StringResource
  get() = CommonMainString0.web_client_id

private fun init_web_client_id(): StringResource = org.jetbrains.compose.resources.StringResource(
  "string:web_client_id", "web_client_id",
    setOf(
      org.jetbrains.compose.resources.ResourceItem(setOf(),
    "composeResources/rideshare_mobile.composeapp.generated.resources/values/string.commonMain.cvr",
    10, 117),
    )
)
