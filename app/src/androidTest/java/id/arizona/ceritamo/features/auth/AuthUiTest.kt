package id.arizona.ceritamo.features.auth

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsEnabled
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onAllNodesWithTag
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import androidx.test.espresso.IdlingRegistry
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.filters.LargeTest
import id.arizona.ceritamo.MainActivity
import id.arizona.ceritamo.util.MyIdlingResource
import org.junit.After
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

/**
 * Created by: Muhammad Jafar
 * At: 06.09.25
 * Reach me: 131.powerfull@gmail.com
 */

@RunWith(AndroidJUnit4::class)
@LargeTest
class AuthUiTest {
    @get:Rule
    val composeTestRule = createAndroidComposeRule<MainActivity>()

    @Before
    fun setup() {
        IdlingRegistry.getInstance()
            .register(MyIdlingResource.instance)
    }

    @After
    fun tearDown() {
        IdlingRegistry.getInstance()
            .unregister(MyIdlingResource.instance)
    }


    @Test
    fun loginFlow() {
        composeTestRule.onNodeWithTag("toLoginScreenButton")
            .performClick()

        composeTestRule.onNodeWithTag("loginScreen")
            .assertIsDisplayed()

        composeTestRule.onNodeWithTag("emailTextField")
            .performTextInput("akasha@example.com")

        composeTestRule.onNodeWithTag("passwordTextField")
            .performClick()
            .performTextInput("akasha12345")

        composeTestRule.onNodeWithTag("loginButton")
            .assertIsEnabled()
            .performClick()
    }

    @Test
    fun logoutFlow() {
        composeTestRule.onNodeWithTag("profileButton")
            .performClick()

        composeTestRule.onNodeWithTag("profileScreen")
            .assertIsDisplayed()

        composeTestRule.onNodeWithTag("toLogoutButton")
            .performClick()

        composeTestRule.waitUntil(2_000L) {
            composeTestRule.onAllNodesWithTag("logoutButton")
                .fetchSemanticsNodes()
                .isNotEmpty()
        }

        composeTestRule.onNodeWithTag("logoutButton")
            .performClick()
    }
}
