package com.example.auth

/**
 * Temporary local-only development implementation of [AuthRepository].
 *
 * Strictly guarantees:
 * - No Firebase, backend API, or network calls.
 * - Never persists credentials, profiles, or passwords anywhere on disk.
 * - Immediately discards submitted passwords.
 * - Never claims an account was created, an email was verified, or a verification email was sent.
 * - Keeps an in-memory session only for the active process so users can explore the frontend.
 */
class LocalDevAuthRepository : AuthRepository {

    override val isLocalDevMode: Boolean = true

    private var activeSessionUser: AuthUser? = null

    override fun isConfigured(): Boolean = true

    override fun getCurrentUser(): AuthUser? = activeSessionUser

    override suspend fun registerWithEmail(
        fullName: String,
        email: String,
        password: String,
    ): AuthResult<RegistrationOutcome> {
        // Password is intentionally ignored and never stored, hashed, or logged.
        val user = AuthUser(
            uid = LOCAL_DEV_UID,
            email = email.trim(),
            displayName = fullName.trim().ifBlank { null },
            isEmailVerified = false,
        )
        activeSessionUser = user
        return AuthResult.Success(
            RegistrationOutcome(
                user = user,
                verificationEmailSent = false,
                verificationError = null,
            ),
        )
    }

    override suspend fun signInWithEmail(
        email: String,
        password: String,
    ): AuthResult<AuthUser> {
        // Password is intentionally ignored and never stored, hashed, or logged.
        val user = AuthUser(
            uid = LOCAL_DEV_UID,
            email = email.trim(),
            displayName = null,
            isEmailVerified = false,
        )
        activeSessionUser = user
        return AuthResult.Success(user)
    }

    override suspend fun reloadCurrentUser(): AuthResult<AuthUser?> {
        return AuthResult.Success(activeSessionUser)
    }

    override suspend fun sendEmailVerification(): AuthResult<Unit> {
        return AuthResult.Failure(AuthError.OperationNotAllowed)
    }

    override suspend fun sendPasswordResetEmail(email: String): AuthResult<Unit> {
        return AuthResult.Failure(AuthError.OperationNotAllowed)
    }

    override fun signOut() {
        activeSessionUser = null
    }

    companion object {
        const val LOCAL_DEV_UID = "local-dev"
    }
}
