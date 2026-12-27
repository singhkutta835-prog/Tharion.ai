package com.example.state

/**
 * Active authentication flow mode inside [com.example.ui.screens.AuthScreen].
 */
enum class AuthMode {
    REGISTER,
    LOGIN,
    RESET_PASSWORD,
}

/**
 * Progressive two-step registration UI stages.
 */
enum class AuthStep(val index: Int) {
    IDENTITY(0),
    PASSWORD(1),
}

/**
 * In-memory-only form state.
 * Sensitive fields (passwords) are never logged, serialized, or persisted locally.
 */
data class AuthFormState(
    val fullName: String = "",
    val mobileNumber: String = "",
    val email: String = "",
    val password: String = "",
    val isPasswordVisible: Boolean = false,
)

enum class FullNameError {
    REQUIRED,
    TOO_SHORT,
}

enum class MobileError {
    REQUIRED,
    INVALID_FORMAT,
}

enum class EmailError {
    REQUIRED,
    INVALID_FORMAT,
}

enum class PasswordError {
    REQUIRED,
    MIN_LENGTH,
    MISSING_LETTER,
    MISSING_NUMBER,
}

data class AuthFieldErrors(
    val fullName: FullNameError? = null,
    val mobileNumber: MobileError? = null,
    val email: EmailError? = null,
    val password: PasswordError? = null,
) {
    val hasIdentityErrors: Boolean
        get() = fullName != null || mobileNumber != null || email != null

    val hasPasswordError: Boolean
        get() = password != null
}

data class PasswordRuleStatus(
    val hasMinLength: Boolean,
    val hasLetter: Boolean,
    val hasNumber: Boolean,
) {
    val allMet: Boolean
        get() = hasMinLength && hasLetter && hasNumber
}

/**
 * Pure frontend validation rules for registration, login, and password reset.
 * Server-side validation and authentication apply when a cloud auth provider is active.
 */
object AuthValidator {
    private val EMAIL_REGEX = Regex("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")
    private val ALLOWED_PHONE_CHARS = Regex("^[+]?[0-9\\s()\\-]{7,22}$")

    fun validateFullName(value: String): FullNameError? {
        val trimmed = value.trim()
        return when {
            trimmed.isEmpty() -> FullNameError.REQUIRED
            trimmed.length < 2 -> FullNameError.TOO_SHORT
            else -> null
        }
    }

    fun validateMobile(value: String): MobileError? {
        val trimmed = value.trim()
        if (trimmed.isEmpty()) return MobileError.REQUIRED
        if (!ALLOWED_PHONE_CHARS.matches(trimmed)) return MobileError.INVALID_FORMAT
        val digitCount = trimmed.count { it.isDigit() }
        return if (digitCount in 7..15) null else MobileError.INVALID_FORMAT
    }

    fun validateEmail(value: String): EmailError? {
        val trimmed = value.trim()
        return when {
            trimmed.isEmpty() -> EmailError.REQUIRED
            !EMAIL_REGEX.matches(trimmed) -> EmailError.INVALID_FORMAT
            else -> null
        }
    }

    fun evaluatePasswordRules(value: String): PasswordRuleStatus = PasswordRuleStatus(
        hasMinLength = value.length >= 8,
        hasLetter = value.any { it.isLetter() },
        hasNumber = value.any { it.isDigit() },
    )

    fun validatePassword(value: String): PasswordError? {
        if (value.isEmpty()) return PasswordError.REQUIRED
        val rules = evaluatePasswordRules(value)
        return when {
            !rules.hasMinLength -> PasswordError.MIN_LENGTH
            !rules.hasLetter -> PasswordError.MISSING_LETTER
            !rules.hasNumber -> PasswordError.MISSING_NUMBER
            else -> null
        }
    }

    /**
     * For login, avoid blocking existing users whose passwords were created under
     * slightly different policy rules; only require a non-empty password.
     */
    fun validateLoginPassword(value: String): PasswordError? {
        return if (value.isEmpty()) PasswordError.REQUIRED else null
    }

    fun validateIdentityStep(form: AuthFormState): AuthFieldErrors = AuthFieldErrors(
        fullName = validateFullName(form.fullName),
        mobileNumber = validateMobile(form.mobileNumber),
        email = validateEmail(form.email),
    )

    fun validateLoginForm(form: AuthFormState): AuthFieldErrors = AuthFieldErrors(
        email = validateEmail(form.email),
        password = validateLoginPassword(form.password),
    )
}
