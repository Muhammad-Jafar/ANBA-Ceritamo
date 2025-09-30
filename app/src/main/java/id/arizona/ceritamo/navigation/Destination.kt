package id.arizona.ceritamo.navigation

/**
 * Created by: Muhammad Jafar
 * At: 28.08.25
 * Reach me: 131.powerfull@gmail.com
 */

enum class Destination(
    val route: String
) {
    WelcomeScreen("welcome_screen"),
    SignupScreen("signup_screen"),
    LoginScreen("login_screen"),
    HomeScreen("home_screen"),
    DetailStoryScreen("detail_story_screen"),
    AddStoryScreen("add_story_screen"),
    ProfileScreen("profile_screen"),
}
