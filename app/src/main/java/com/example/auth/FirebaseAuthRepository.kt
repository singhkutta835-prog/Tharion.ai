package com.example.auth

import android.content.Context
import com.google.android.gms.tasks.Task
import com.google.firebase.FirebaseApp
import com.google.firebase.FirebaseNetworkException
import com.google.firebase.FirebaseTooManyRequestsException
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseAuthException
import com.google.firebase.auth.FirebaseAuthInvalidCredentialsException
import com.google.firebase.auth.FirebaseAuthInvalidUserException
import com.google.firebase.auth.FirebaseAuthUserCollisionException
import com.google.firebase.auth.FirebaseAuthWeakPasswordException
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.auth.userProfileChangeRequest
import kotlin.coroutines.resume
import kotlin.coroutines.resumeWithException
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.suspendCancellableCoroutine

/**
 * Production Firebase Email/Password authentication implementation.
 *
 * Security notes:
 * - Never persists or logs passwords, tokens, or credentials.
 * - Always calls reload() before reporting email verification status on login/restore/refresh.
 * - Maps invalid-user and wrong-password login errors to a unified message to avoid user enumeration.
 * - Gracefully reports [AuthError.NotConfigured] if google-services.json is absent at build time.
 */
class FirebaseAuthRepository(
    context: Context,
) : AuthRepository {

    private val appContext = context.applicationContext

    private fun resolveAuth(): FirebaseAuth? {
        return runCatching {
            if (FirebaseApp.getApps(appContext).isEmpty()) {
                FirebaseApp.initializeApp(appContext)
            }
            if (FirebaseApp.getApps(appContext).isEmpty()) {
                null
            } else {
                FirebaseAuth.getInstance()
            }
        }.getOrNull()
    }

    override fun isConfigured(): Boolean = resolveAuth() != null

    override fun getCurrentUser(): AuthUser? {
        return resolveAuth()?.currentUser?.toAuthUser()
    }

    override suspend fun registerWithEmail(
        fullName: String,
        email: String,
        password: String,
    ): AuthResult<RegistrationOutcome> {
        val auth = resolveAuth() ?: return AuthResult.Failure(AuthError.NotConfigured)
        val normalizedEmail = email.trim()
        val trimmedName = fullName.trim()

        return try {
            val result = auth.createUserWithEmailAndPassword(normalizedEmail, password).awaitResult()
            val createdUser = result.user ?: return AuthResult.Failure(AuthError.Unknown("USER_NULL"))

            // Save display name natively on Firebase Auth profile (never store passwords).
            if (trimmedName.isNotEmpty()) {
                runCatching {
                    val profileUpdates = userProfileChangeRequest {
                        displayName = trimmedName
                    }
                    createdUser.updateProfile(profileUpdates).awaitResult()
                }
            }

            // Immediately dispatch Firebase email verification link.
            val verificationResult = sendVerificationForUser(createdUser)
            val refreshedUser = auth.currentUser?.toAuthUser() ?: createdUser.toAuthUser()

            AuthResult.Success(
                RegistrationOutcome(
                    user = refreshedUser,
                    verificationEmailSent = verificationResult is AuthResult.Success,
                    verificationError = (verificationResult as? AuthResult.Failure)?.error,
                ),
            )
        } catch (ce: CancellationException) {
            throw ce
        } catch (t: Throwable) {
            AuthResult.Failure(mapException(t, forSignIn = false))
        }
    }

    override suspend fun signInWithEmail(
        email: String,
        password: String,
    ): AuthResult<AuthUser> {
        val auth = resolveAuth() ?: return AuthResult.Failure(AuthError.NotConfigured)
        val normalizedEmail = email.trim()

        return try {
            auth.signInWithEmailAndPassword(normalizedEmail, password).awaitResult()
            val user = auth.currentUser ?: return AuthResult.Failure(AuthError.InvalidCredentials)

            // Reload from Firebase servers before evaluating verification state.
            user.reload().awaitResult()
            val verifiedUser = auth.currentUser?.toAuthUser()
                ?: return AuthResult.Failure(AuthError.SessionExpired)

            AuthResult.Success(verifiedUser)
        } catch (ce: CancellationException) {
            throw ce
        } catch (t: Throwable) {
            AuthResult.Failure(mapException(t, forSignIn = true))
        }
    }

    override suspend fun reloadCurrentUser(): AuthResult<AuthUser?> {
        val auth = resolveAuth() ?: return AuthResult.Failure(AuthError.NotConfigured)
        val current = auth.currentUser ?: return AuthResult.Success(null)

        return try {
            current.reload().awaitResult()
            val reloaded = auth.currentUser?.toAuthUser()
            AuthResult.Success(reloaded)
        } catch (ce: CancellationException) {
            throw ce
        } catch (t: FirebaseAuthInvalidUserException) {
            auth.signOut()
            AuthResult.Failure(AuthError.SessionExpired)
        } catch (t: Throwable) {
            AuthResult.Failure(mapException(t, forSignIn = false))
        }
    }

    override suspend fun sendEmailVerification(): AuthResult<Unit> {
        val auth = resolveAuth() ?: return AuthResult.Failure(AuthError.NotConfigured)
        val user = auth.currentUser ?: return AuthResult.Failure(AuthError.SessionExpired)
        return sendVerificationForUser(user)
    }

    private suspend fun sendVerificationForUser(user: FirebaseUser): AuthResult<Unit> {
        return try {
            user.sendEmailVerification().awaitResult()
            AuthResult.Success(Unit)
        } catch (ce: CancellationException) {
            throw ce
        } catch (t: Throwable) {
            AuthResult.Failure(mapException(t, forSignIn = false))
        }
    }

    override suspend fun sendPasswordResetEmail(email: String): AuthResult<Unit> {
        val auth = resolveAuth() ?: return AuthResult.Failure(AuthError.NotConfigured)
        val normalizedEmail = email.trim()

        return try {
            auth.sendPasswordResetEmail(normalizedEmail).awaitResult()
            AuthResult.Success(Unit)
        } catch (ce: CancellationException) {
            throw ce
        } catch (_: FirebaseAuthInvalidUserException) {
            // Avoid leaking whether an account exists for the requested address.
            AuthResult.Success(Unit)
        } catch (t: Throwable) {
            AuthResult.Failure(mapException(t, forSignIn = false))
        }
    }

    override fun signOut() {
        resolveAuth()?.signOut()
    }

    private fun FirebaseUser.toAuthUser(): AuthUser = AuthUser(
        uid = uid,
        email = email.orEmpty(),
        displayName = displayName,
        isEmailVerified = isEmailVerified,
    )

    private fun mapException(
        error: Throwable,
        forSignIn: Boolean,
    ): AuthError = when (error) {
        is FirebaseNetworkException -> AuthError.NetworkError
        is FirebaseTooManyRequestsException -> AuthError.TooManyRequests
        is FirebaseAuthWeakPasswordException -> AuthError.WeakPassword
        is FirebaseAuthUserCollisionException -> AuthError.EmailAlreadyInUse
        is FirebaseAuthInvalidUserException -> {
            if (error.errorCode == "ERROR_USER_DISABLED") {
                AuthError.UserDisabled
            } else if (forSignIn) {
                AuthError.InvalidCredentials
            } else {
                AuthError.SessionExpired
            }
        }
        is FirebaseAuthInvalidCredentialsException -> {
            if (forSignIn) {
                AuthError.InvalidCredentials
            } else if (error.errorCode == "ERROR_INVALID_EMAIL") {
                AuthError.InvalidEmail
            } else {
                AuthError.InvalidCredentials
            }
        }
        is FirebaseAuthException -> when (error.errorCode) {
            "ERROR_INVALID_EMAIL" -> AuthError.InvalidEmail
            "ERROR_EMAIL_ALREADY_IN_USE" -> AuthError.EmailAlreadyInUse
            "ERROR_WEAK_PASSWORD" -> AuthError.WeakPassword
            "ERROR_USER_DISABLED" -> AuthError.UserDisabled
            "ERROR_OPERATION_NOT_ALLOWED" -> AuthError.OperationNotAllowed
            "ERROR_TOO_MANY_REQUESTS" -> AuthError.TooManyRequests
            "ERROR_INVALID_CREDENTIAL",
            "ERROR_WRONG_PASSWORD",
            "ERROR_USER_NOT_FOUND",
            -> AuthError.InvalidCredentials
            "ERROR_NETWORK_REQUEST_FAILED" -> AuthError.NetworkError
            else -> AuthError.Unknown(error.errorCode)
        }
        else -> AuthError.Unknown()
    }
}

private suspend fun <T> Task<T>.awaitResult(): T =
    suspendCancellableCoroutine { continuation ->
        addOnCompleteListener { task ->
            if (!continuation.isActive) return@addOnCompleteListener
            val exception = task.exception
            when {
                exception != null -> continuation.resumeWithException(exception)
                task.isCanceled -> continuation.cancel()
                else -> continuation.resume(task.result)
            }
        }
    }
