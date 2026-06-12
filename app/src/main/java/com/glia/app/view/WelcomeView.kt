package com.glia.app.view

import androidx.compose.animation.*
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.ImageLoader
import coil.compose.AsyncImage
import coil.decode.ImageDecoderDecoder
import com.glia.app.R
import com.glia.app.components.LargeButton
import com.glia.app.ui.theme.Geist
import com.glia.app.ui.theme.NyghtSerif
import com.glia.app.viewmodel.WelcomeViewModel

@Composable
fun WelcomeView(
    viewModel: WelcomeViewModel,
    onNavigateToHome: () -> Unit
) {
    val pagerState = rememberPagerState(pageCount = { 2 })

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = Color.White
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.weight(1F))
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                Image(
                    painter = painterResource(R.drawable.glia_logo),
                    contentDescription = null,
                    modifier = Modifier.size(90.dp)
                )
                Spacer(modifier = Modifier.width(10.dp))
                Text(
                    text = "Glia",
                    fontFamily = NyghtSerif,
                    fontSize = 90.sp,
                    fontStyle = FontStyle.Italic,
                    fontWeight = FontWeight.Normal,
                    color = Color.Black
                )
            }

            Spacer(modifier = Modifier.weight(1F))

            HorizontalPager(
                state = pagerState,
                modifier = Modifier.height(360.dp)
            ) { page ->
                WelcomePage(page = page)
            }

            Row(
                Modifier
                    .fillMaxWidth()
                    .padding(top = 5.dp),
                horizontalArrangement = Arrangement.Center
            ) {
                repeat(2) { iteration ->
                    val color = if (pagerState.currentPage == iteration) Color(0xFF333333) else Color(0xFFF5F5F5)
                    Box(
                        modifier = Modifier
                            .padding(2.dp)
                            .background(color, RoundedCornerShape(5.dp))
                            .size(width = 15.dp, height = 3.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(15.dp))

            AnimatedContent(
                targetState = pagerState.currentPage,
                transitionSpec = {
                    val springSpec = spring<IntOffset>(
                        dampingRatio = Spring.DampingRatioMediumBouncy,
                        stiffness = Spring.StiffnessLow
                    )
                    if (targetState > initialState) {
                        (slideInVertically(animationSpec = springSpec) { height -> height } + fadeIn()).togetherWith(
                            slideOutVertically(animationSpec = springSpec) { height -> -height } + fadeOut())
                    } else {
                        (slideInVertically(animationSpec = springSpec) { height -> -height } + fadeIn()).togetherWith(
                            slideOutVertically(animationSpec = springSpec) { height -> height } + fadeOut())
                    }.using(
                        SizeTransform(clip = false)
                    )
                },
                label = "WelcomeTextAnimation"
            ) { page ->
                Text(
                    text = if (page == 0) stringResource(R.string.welcome_page_1_description)
                    else stringResource(R.string.welcome_page_2_description),
                    fontFamily = Geist,
                    fontSize = 20.sp,
                    textAlign = TextAlign.Center,
                    color = Color.Black,
                    modifier = Modifier.width(280.dp),
                    lineHeight = 24.sp
                )
            }

            Spacer(modifier = Modifier.weight(1f))

            LargeButton(
                text = stringResource(R.string.welcome_button_start),
                icon = painterResource(R.drawable.icon_forward),
                contentDescription = stringResource(R.string.welcome_button_start),
                onClick = { viewModel.onStartClicked(onNavigateToHome) },
                modifier = Modifier.padding(horizontal = 25.dp)
            )

            Spacer(modifier = Modifier.height(25.dp))
        }
    }
}

@Composable
fun WelcomePage(page: Int) {
    val context = androidx.compose.ui.platform.LocalContext.current
    val imageLoader = ImageLoader.Builder(context)
        .components {
            add(ImageDecoderDecoder.Factory())
        }
        .build()

    val gifRes = if (page == 0) R.drawable.glia_adaptive else R.drawable.glia_integration

    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .width(320.dp)
                .height(313.dp)
                .background(Color(0xFFF7F7F7), RoundedCornerShape(15.dp)),
            contentAlignment = Alignment.Center
        ) {
            AsyncImage(
                model = gifRes,
                contentDescription = null,
                imageLoader = imageLoader,
                modifier = Modifier.fillMaxSize()
                    .padding(25.dp)
            )
        }
    }
}
