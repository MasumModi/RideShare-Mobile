package org.rideshare.onboarding.presentation.onboarding_home_screen

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.launch
import org.jetbrains.compose.resources.painterResource
import org.rideshare.onboarding.data.OnboardingPage
import org.rideshare.onboarding.presentation.components.CarProgressIndicator
import org.rideshare.onboarding.presentation.components.DotsIndicator
import org.rideshare.onboarding.presentation.components.RoadLine
import rideshare.composeapp.generated.resources.Res
import rideshare.composeapp.generated.resources.compose_multiplatform

@Composable
fun OnboardingScreen(onFinish: () -> Unit) {
    val pages = listOf(
        OnboardingPage(
            title = "Personalized & Networks",
            description = "Customize your carpooling experience and build lasting social connections with like-minded riders."
        ),
        OnboardingPage(
            title = "Saving the Planet",
            description = "Join the movement to reduce emissions and create a greener tomorrow — one ride at a time."
        ),
        OnboardingPage(
            title = "Affordable Friendly Carpooling",
            description = "Enjoy cost-saving, trusted rides and connect with commuters for a smooth travel experience every day."
        )
    )

    val pagerState = rememberPagerState(pageCount = { pages.size })
    val scope = rememberCoroutineScope()

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val screenWidthPx = with(LocalDensity.current) { maxWidth.toPx() }
        val carWidthPx = with(LocalDensity.current) { 40.dp.toPx() }
        val horizontalPaddingPx = with(LocalDensity.current) { 36.dp.toPx() }
        val startX = 0
        val endX = screenWidthPx - horizontalPaddingPx - carWidthPx

        val swipeProgress = (pagerState.currentPage + pagerState.currentPageOffsetFraction)
            .coerceIn(0f, (pages.size - 1).toFloat()) / (pages.size - 1).coerceAtLeast(1)

        val carX = startX + (endX - startX) * swipeProgress

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Spacer(modifier = Modifier.height(24.dp))

            HorizontalPager(state = pagerState) { page ->
                AnimatedVisibility(
                    visible = pagerState.currentPage == page,
                    enter = fadeIn() + slideInVertically(initialOffsetY = { it / 2 }),
                    exit = fadeOut()
                ) {
                    OnboardingContent(pages[page])
                }
            }

            DotsIndicator(pagerState.currentPage, pages.size)

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp) // enough to position both
                    .padding(bottom = 12.dp)
            ) {
                RoadLine(modifier = Modifier.align(Alignment.BottomCenter))
                CarProgressIndicator(xOffsetPx = carX, modifier = Modifier.align(Alignment.CenterStart))
            }

            Button(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 16.dp),
                onClick = {
                    if (pagerState.currentPage < pages.lastIndex) {
                        scope.launch {
                            pagerState.animateScrollToPage(pagerState.currentPage + 1)
                        }
                    } else {
                        onFinish()
                    }
                },
                shape = RoundedCornerShape(10.dp)
            ) {
                Text(if (pagerState.currentPage == pages.lastIndex) "Get Started" else "Next")
            }
        }
    }
}

@Composable
fun OnboardingContent(page: OnboardingPage) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.fillMaxWidth()
    ) {
        Spacer(modifier = Modifier.height(20.dp))
        Image(
            painter = painterResource(Res.drawable.compose_multiplatform), // Replace with your asset
            contentDescription = null,
            contentScale = ContentScale.Fit,
            modifier = Modifier.height(250.dp)
        )
        Spacer(modifier = Modifier.height(32.dp))
        Text(page.title, fontWeight = FontWeight.Bold, fontSize = 20.sp)
        Spacer(modifier = Modifier.height(12.dp))
        Text(
            page.description,
            fontSize = 14.sp,
            color = Color.DarkGray,
            modifier = Modifier.padding(horizontal = 12.dp),
            lineHeight = 20.sp
        )
    }
}
