package com.example.state

/**
 * Strict Phase 1 navigation destinations.
 * Designed as an explicit state model so future Mobile Mode and PC Mode
 * presentation layers can share the exact same navigation and flow state.
 */
sealed interface AppDestination {
    data object Splash : AppDestination
    data object Auth : AppDestination
    data object InitialBlack : AppDestination
}
