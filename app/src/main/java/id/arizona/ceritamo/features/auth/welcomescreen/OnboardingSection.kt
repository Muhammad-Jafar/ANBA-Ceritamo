package id.arizona.ceritamo.features.auth.welcomescreen

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.pager.HorizontalPager
import id.arizona.ceritamo.R
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import id.arizona.ceritamo.components.icons.CIcons
import id.arizona.ceritamo.components.units.LSpace
import id.arizona.ceritamo.components.units.LargeRounded
import id.arizona.ceritamo.components.units.MIconSize
import id.arizona.ceritamo.components.units.OnboardingSize
import id.arizona.ceritamo.components.units.SSpace
import id.arizona.ceritamo.components.units.SSpacer
import id.arizona.ceritamo.components.units.XSSpace
import id.arizona.ceritamo.components.units.XlSpace
import id.arizona.ceritamo.models.screens.Onboarding

/**
 * Created by: Muhammad Jafar
 * At: 28.08.25
 * Reach me: 131.powerfull@gmail.com
 */

@Composable
fun OnboardingSection(
    modifier: Modifier = Modifier,
) {
    val pagerState = rememberPagerState(pageCount = { 3 })
    val onboardingPages =
        listOf(
            Onboarding(
                image = CIcons.aboutApp, //FIXME: remember to update the images
                title = stringResource(R.string.wel_title_first),
                description = stringResource(R.string.wel_desc_first)
            ),
            Onboarding(
                image = CIcons.aboutApp,
                title = stringResource(R.string.wel_title_second),
                description = stringResource(R.string.wel_desc_second)
            ),
            Onboarding(
                image = CIcons.aboutApp,
                title = stringResource(R.string.wel_title_third),
                description = stringResource(R.string.wel_desc_third)
            )
        )

    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceEvenly
    ) {
        HorizontalPager(
            modifier = Modifier
                .fillMaxWidth()
                .weight(9F),
            state = pagerState,
            pageContent = { OnboardingPage(item = onboardingPages[it]) }
        )
        Row(
            modifier = Modifier
                .wrapContentHeight()
                .fillMaxWidth()
                .padding(bottom = LSpace),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            repeat(pagerState.pageCount) { iteration ->
                Box(
                    modifier = Modifier
                        .padding(XSSpace)
                        .clip(LargeRounded)
                        .background(
                            color =
                                if (pagerState.currentPage == iteration) {
                                    MaterialTheme.colorScheme.primary
                                } else {
                                    Color.LightGray
                                }
                        )
                        .width(width = if (pagerState.currentPage == iteration) XlSpace else SSpace)
                        .size(SSpace)
                )
            }
        }
    }
}

@Composable
fun OnboardingPage(
    item: Onboarding
) {
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Image(
            modifier = Modifier.size(OnboardingSize),
            painter = painterResource(id = item.image),
            contentDescription = null
        )
        SSpacer()
        Text(
            text = item.title,
            style = MaterialTheme.typography.titleLarge,
            color = MaterialTheme.colorScheme.onSurface,
            fontWeight = FontWeight.Bold,
        )
        Text(
            modifier = Modifier.padding(horizontal = MIconSize),
            text = item.description,
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurface,
            textAlign = TextAlign.Center
        )
    }
}
