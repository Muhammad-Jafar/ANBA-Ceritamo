package id.arizona.ceritamo.navigation

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import id.arizona.ceritamo.components.widgets.popEnterHorizontalAnim
import id.arizona.ceritamo.components.widgets.popExitHorizontalAnim
import id.arizona.ceritamo.components.widgets.slideInHorizontalAnim
import id.arizona.ceritamo.components.widgets.slideOutHorizontalAnim
import id.arizona.ceritamo.features.auth.AuthViewModel
import id.arizona.ceritamo.features.auth.loginscreen.LoginScreen
import id.arizona.ceritamo.features.auth.signupscreen.SignupScreen
import id.arizona.ceritamo.features.auth.welcomescreen.WelcomeScreen
import id.arizona.ceritamo.features.home.addstory.AddStoryScreen
import id.arizona.ceritamo.features.home.dashboard.HomeScreen
import id.arizona.ceritamo.features.home.detail.DetailStoryScreen
import id.arizona.ceritamo.features.profile.ProfileScreen
import org.koin.androidx.compose.koinViewModel

@Composable
fun RootNavigation(
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController(),
    viewModel: AuthViewModel = koinViewModel()
) {
    NavHost(
        modifier = modifier,
        navController = navController,
        startDestination =
            if (viewModel.hasLogin) {
                Destination.HomeScreen.route
            } else {
                Destination.WelcomeScreen.route
            },
    ) {
        with(navController) {
            /* AUTH SECTION */
            composable(
                route = Destination.WelcomeScreen.route,
                enterTransition = { slideInHorizontalAnim },
                exitTransition = { slideOutHorizontalAnim },
                popEnterTransition = { popEnterHorizontalAnim },
                popExitTransition = { popExitHorizontalAnim }
            ) {
                WelcomeScreen(
                    modifier = Modifier
                        .fillMaxSize()
                        .testTag("welcomeScreen"),
                    gotoLogin = {
                        navigate(Destination.LoginScreen.route)
                    },
                    gotoSignup = {
                        navigate(Destination.SignupScreen.route)
                    }
                )
            }

            composable(
                route = Destination.LoginScreen.route,
                enterTransition = { slideInHorizontalAnim },
                exitTransition = { slideOutHorizontalAnim },
                popEnterTransition = { popEnterHorizontalAnim },
                popExitTransition = { popExitHorizontalAnim }
            ) {
                LoginScreen(
                    modifier = Modifier
                        .fillMaxSize()
                        .testTag("loginScreen"),
                    gotoSignup = {
                        navigate(Destination.SignupScreen.route) {
                            popUpTo(navController.graph.id) { inclusive = true }
                            launchSingleTop = true
                        }
                    },
                    gotoHome = {
                        navigate(Destination.HomeScreen.route) {
                            popUpTo(navController.graph.id) { inclusive = true }
                            launchSingleTop = true
                        }
                    }
                )
            }

            composable(
                route = Destination.SignupScreen.route,
                enterTransition = { slideInHorizontalAnim },
                exitTransition = { slideOutHorizontalAnim },
                popEnterTransition = { popEnterHorizontalAnim },
                popExitTransition = { popExitHorizontalAnim }
            ) {
                SignupScreen(
                    modifier = Modifier.fillMaxSize(),
                    gotoLogin = {
                        navigate(Destination.LoginScreen.route) {
                            popUpTo(navController.graph.id) { inclusive = true }
                            launchSingleTop = true
                        }
                    }
                )
            }

            /* HOME SECTION */
            composable(
                route = Destination.HomeScreen.route,
                enterTransition = { slideInHorizontalAnim },
                exitTransition = { slideOutHorizontalAnim },
                popEnterTransition = { popEnterHorizontalAnim },
                popExitTransition = { popExitHorizontalAnim }
            ) {
                HomeScreen(
                    modifier = Modifier
                        .fillMaxSize()
                        .testTag("homeScreen"),
                    gotoDetailStory = { id ->
                        navigate("${Destination.DetailStoryScreen.route}/$id")
                    },
                    gotoProfile = {
                        navigate(Destination.ProfileScreen.route)
                    },
                    gotoAddStory = {
                        navigate(Destination.AddStoryScreen.route)
                    },
                )
            }
            composable(
                route = "${Destination.DetailStoryScreen.route}/{storyId}",
                arguments = listOf(navArgument("storyId") {
                    type = NavType.StringType
                }),
                enterTransition = { slideInHorizontalAnim },
                exitTransition = { slideOutHorizontalAnim },
                popEnterTransition = { popEnterHorizontalAnim },
                popExitTransition = { popExitHorizontalAnim }
            ) { backStackEntry ->
                DetailStoryScreen(
                    modifier = Modifier
                        .fillMaxSize()
                        .testTag("detailStoryScreen"),
                    goback = { navigateUp() },
                    storyId = backStackEntry.arguments?.getString("storyId")!!,
                )
            }
            composable(
                route = Destination.AddStoryScreen.route,
                enterTransition = { slideInHorizontalAnim },
                exitTransition = { slideOutHorizontalAnim },
                popEnterTransition = { popEnterHorizontalAnim },
                popExitTransition = { popExitHorizontalAnim }
            ) {
                AddStoryScreen(
                    modifier = Modifier
                        .fillMaxSize()
                        .testTag("addStoryScreen"),
                    goback = { navigateUp() },
                    gotoHome = {
                        navigate(Destination.HomeScreen.route) {
                            popUpTo(navController.graph.id) {
                                inclusive = true
                            }
                            launchSingleTop = true
                        }
                    }
                )
            }

            /* PROFILE SECTION */
            composable(
                route = Destination.ProfileScreen.route,
                enterTransition = { slideInHorizontalAnim },
                exitTransition = { slideOutHorizontalAnim },
                popEnterTransition = { popEnterHorizontalAnim },
                popExitTransition = { popExitHorizontalAnim }
            ) {
                ProfileScreen(
                    modifier = Modifier
                        .fillMaxSize()
                        .testTag("profileScreen"),
                    goback = { navigateUp() },
                    gotoWelcome = {
                        navigate(Destination.WelcomeScreen.route) {
                            popUpTo(navController.graph.id) {
                                inclusive = true
                            }
                            launchSingleTop = true
                        }
                    },
                )
            }
        }
    }

}
