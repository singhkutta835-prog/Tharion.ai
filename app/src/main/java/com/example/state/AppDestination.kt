package com.example.state

/**
 * Navigation destinations for THARION.AI authentication and entry flow.
 *
 * Protected access rule: when a cloud auth provider is active, [InitialBlack]
 * is reachable only after [com.example.auth.AuthUser.isEmailVerified] is confirmed.
 */
sealed interface AppDestination {
    data object Splash : AppDestination
    data object Auth : AppDestination
    data object VerifyEmail : AppDestination
    data object InitialBlack : AppDestination
}
