package com.example.auth

/**
 * Lightweight, immutable representation of the authenticated Firebase user.
 */
data class AuthUser(
    val uid: String,
    val email: String,
    val displayName: String?,
    val isEmailVerified: Boolean,
)

/**
 * Outcome returned after creating an account so the UI can always route the new
 * unverified account to the verification-pending screen even if the initial
 * email dispatch encounters a transient error.
 */
data class RegistrationOutcome(
    val user: AuthUser,
    val verificationEmailSent: Boolean,
    val verificationError: AuthError? = null,
)

sealed interface AuthError {
    data object InvalidCredentials : AuthError
    data object EmailAlreadyInUse : AuthError
    data object WeakPassword : AuthError
    data object InvalidEmail : AuthError
    data object TooManyRequests : AuthError
    data object NetworkError : AuthError
    data object UserDisabled : AuthError
    data object OperationNotAllowed : AuthError
    data object NotConfigured : AuthError
    data object SessionExpired : AuthError
    data class Unknown(val code: String? = null) : AuthError
}

sealed interface AuthResult<out T> {
    data class Success<T>(val data: T) : AuthResult<T>
    data class Failure(val error: AuthError) : AuthResult<Nothing>
}

/**
 * Abstraction over Firebase Email/Password authentication so ViewModel logic
 * stays decoupled from the Android/Firebase SDK and fully unit-testable.
 */
interface AuthRepository {
    fun isConfigured(): Boolean
    fun getCurrentUser(): AuthUser?

    suspend fun registerWithEmail(
        fullName: String,
        email: String,
        password: String,
    ): AuthResult<RegistrationOutcome>

    suspend fun signInWithEmail(
        email: String,
        password: String,
    ): AuthResult<AuthUser>

    suspend fun reloadCurrentUser(): AuthResult<AuthUser?>

    suspend fun sendEmailVerification(): AuthResult<Unit>

    suspend fun sendPasswordResetEmail(email: String): AuthResult<Unit>

    fun signOut()
}
