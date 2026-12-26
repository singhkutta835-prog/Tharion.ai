package com.example.state

/**
 * Navigation destinations for THARION.AI authentication and entry flow.
 *
 * Protected access rule: [InitialBlack] is reachable ONLY after Firebase
 * confirms the user's reloaded [com.example.auth.AuthUser.isEmailVerified] is true.
 */
sealed interface AppDestination {
    data object Splash : AppDestination
    data object Auth : AppDestination
    data object VerifyEmail : AppDestination
    data object InitialBlack : AppDestination
}
