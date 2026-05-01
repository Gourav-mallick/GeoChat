package com.example.geochat.navigation


import androidx.compose.runtime.Composable
import androidx.navigation.*
import androidx.navigation.compose.*
import com.example.geochat.MainAppScreen
import com.example.geochat.presentation.*

@Composable
fun GeoChatNavHost() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "splash"
    ) {

        composable("splash") {
            SplashScreen(navController)
        }

        composable("login") {
            LoginScreen(navController)
        }

        composable("signup") {
            SignUpScreen(navController)
        }

        composable("main") {
            MainAppScreen(navController)
        }

        composable(
            "chat/{userId}",
            arguments = listOf(
                navArgument("userId") { type = NavType.StringType }
            )
        ) { backStackEntry ->

            val userId =
                backStackEntry.arguments?.getString("userId") ?: ""

            PrivateChatScreen(
                navController = navController,
                userId = userId
            )
        }

        composable(
            "group/{groupId}",
            arguments = listOf(
                navArgument("groupId") { type = NavType.StringType }
            )
        ) { backStackEntry ->

            val groupId =
                backStackEntry.arguments?.getString("groupId") ?: ""

            GroupChatScreen(
                navController = navController,
                groupId = groupId
            )
        }

        composable("create_group") {
            CreateGroupScreen(navController)
        }

        composable("message_requests") {
            MessageRequestScreen(navController)
        }
    }
}