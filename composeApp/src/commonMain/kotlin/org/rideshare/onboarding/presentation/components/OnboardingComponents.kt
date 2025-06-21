package org.rideshare.onboarding.presentation.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import org.jetbrains.compose.resources.painterResource
import rideshare.composeapp.generated.resources.Res
import rideshare.composeapp.generated.resources.icon_onboarding_car
import kotlin.math.roundToInt

@Composable
fun CarProgressIndicator(xOffsetPx: Float, modifier: Modifier = Modifier) {
    Image(
        painter = painterResource(Res.drawable.icon_onboarding_car),
        contentDescription = "Car",
        modifier = modifier
            .size(40.dp)
            .offset { IntOffset(xOffsetPx.roundToInt(), 0) }
    )
}

@Composable
fun RoadLine(
    modifier: Modifier = Modifier
) {
    Canvas(modifier = modifier
        .fillMaxWidth()
        .height(2.dp)
        .padding(bottom = 5.dp)) {
        val segmentWidth = 20f
        val gap = 20f
        val y = size.height
        var startX = 0f
        while (startX < size.width) {
            drawLine(
                color = Color.Gray,
                start = Offset(startX, y),
                end = Offset(startX + segmentWidth, y),
                strokeWidth = 8f
            )
            startX += segmentWidth + gap
        }
    }
}

@Composable
fun DotsIndicator(currentPage: Int, totalDots: Int) {
    Row(
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.fillMaxWidth().padding(vertical = 16.dp)
    ) {
        repeat(totalDots) { index ->
            val color = if (index == currentPage) Color.Green else Color.LightGray
            Box(
                modifier = Modifier
                    .padding(horizontal = 4.dp)
                    .size(10.dp)
                    .background(color = color, shape = RoundedCornerShape(50))
            )
        }
    }
}