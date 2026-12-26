package com.example.ui.screens

import android.graphics.RenderEffect as PlatformRenderEffect
import android.graphics.Shader
import android.os.Build
import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asComposeRenderEffect
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.state.AuthBannerMessage
import com.example.state.AuthFieldErrors
import com.example.state.AuthFormState
import com.example.state.AuthMode
import com.example.state.AuthStep
import com.example.state.AuthValidator
import com.example.state.EmailError
import com.example.state.FullNameError
import com.example.state.MobileError
import com.example.state.PasswordError
import com.example.state.PasswordRuleStatus
import com.example.ui.components.TharionLogoMark
import com.example.ui.components.TharionPrimaryButton
import com.example.ui.components.TharionStatusBanner
import com.example.ui.components.TharionTextField
import com.example.ui.motion.MotionTokens
import com.example.ui.motion.rememberPrefersReducedMotion
import com.example.ui.theme.TharionAtmosphereRight
import com.example.ui.theme.TharionAtmosphereTop
import com.example.ui.theme.TharionBlack
import com.example.ui.theme.TharionBorderSubtle
import com.example.ui.theme.TharionLavender
import com.example.ui.theme.TharionSuccess
import com.example.ui.theme.TharionTextBrand
import com.example.ui.theme.TharionTextPrimary
import com.example.ui.theme.TharionTextSecondary
import com.example.ui.theme.TharionTextTertiary
import com.example.ui.theme.TharionTypeTokens
import kotlin.math.PI
import kotlin.math.sin

/**
 * Screen Two — THARION.AI authentication experience preserving the exact original
 * two-step progressive registration flow while adding Email/Password sign-in and
 * password reset in the same obsidian visual language.
 */
@Composable
fun AuthScreen(
    mode: AuthMode,
    step: AuthStep,
    form: AuthFormState,
    errors: AuthFieldErrors,
    isLoading: Boolean,
    banner: AuthBannerMessage?,
    onSwitchMode: (AuthMode) -> Unit,
    onFullNameChanged: (String) -> Unit,
    onMobileNumberChanged: (String) -> Unit,
    onEmailChanged: (String) -> Unit,
    onPasswordChanged: (String) -> Unit,
    onTogglePasswordVisibility: () -> Unit,
    onContinueFromIdentity: () -> Unit,
    onBackToIdentity: () -> Unit,
    onSubmitRegistration: () -> Unit,
    onSubmitLogin: () -> Unit,
    onSubmitPasswordReset: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val prefersReducedMotion = rememberPrefersReducedMotion()
    val focusManager = LocalFocusManager.current
    val density = LocalDensity.current
    val scrollState = rememberScrollState()

    val backAction: (() -> Unit)? = when {
        mode == AuthMode.REGISTER && step == AuthStep.PASSWORD -> {
            {
                focusManager.clearFocus()
                onBackToIdentity()
            }
        }
        mode == AuthMode.RESET_PASSWORD -> {
            {
                focusManager.clearFocus()
                onSwitchMode(AuthMode.LOGIN)
            }
        }
        else -> null
    }

    BackHandler(enabled = backAction != null && !isLoading) {
        backAction?.invoke()
    }

    LaunchedEffect(mode, step) {
        if (scrollState.value > 0) {
            scrollState.animateScrollTo(0)
        }
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(TharionBlack)
            .drawBehind {
                drawRect(
                    brush = Brush.radialGradient(
                        colors = listOf(TharionAtmosphereTop, Color.Transparent),
                        center = Offset(size.width * 0.14f, 0f),
                        radius = size.width * 0.95f,
                    ),
                )
                drawRect(
                    brush = Brush.radialGradient(
                        colors = listOf(TharionAtmosphereRight, Color.Transparent),
                        center = Offset(size.width * 0.96f, size.height * 0.08f),
                        radius = size.width * 0.85f,
                    ),
                )
            }
            .testTag("auth_screen"),
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
                .imePadding()
                .verticalScroll(scrollState)
                .padding(horizontal = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            BoxWithConstraints(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 460.dp)
                    .padding(top = 18.dp, bottom = 28.dp),
            ) {
                val containerWidthPx = with(density) { maxWidth.toPx() }
                val travelDistancePx = containerWidthPx * 0.30f

                Column(modifier = Modifier.fillMaxWidth()) {
                    AuthHeader(
                        onBack = if (!isLoading) backAction else null,
                    )

                    Spacer(modifier = Modifier.height(32.dp))

                    AnimatedContent(
                        targetState = mode,
                        transitionSpec = {
                            if (prefersReducedMotion) {
                                fadeIn(tween(150)) togetherWith fadeOut(tween(120))
                            } else {
                                fadeIn(
                                    tween(
                                        durationMillis = MotionTokens.SCREEN_TRANSITION_ENTER_MS / 2,
                                        easing = MotionTokens.EaseOutQuint,
                                    ),
                                ) togetherWith fadeOut(
                                    tween(
                                        durationMillis = MotionTokens.SCREEN_TRANSITION_EXIT_MS / 2,
                                        easing = MotionTokens.EaseInOutRefined,
                                    ),
                                )
                            }
                        },
                        label = "auth_mode_transition",
                    ) { activeMode ->
                        when (activeMode) {
                            AuthMode.REGISTER -> RegisterModeContent(
                                step = step,
                                form = form,
                                errors = errors,
                                isLoading = isLoading,
                                banner = banner,
                                prefersReducedMotion = prefersReducedMotion,
                                travelDistancePx = travelDistancePx,
                                onFullNameChanged = onFullNameChanged,
                                onMobileNumberChanged = onMobileNumberChanged,
                                onEmailChanged = onEmailChanged,
                                onPasswordChanged = onPasswordChanged,
                                onTogglePasswordVisibility = onTogglePasswordVisibility,
                                onContinueFromIdentity = {
                                    focusManager.clearFocus()
                                    onContinueFromIdentity()
                                },
                                onSubmitRegistration = {
                                    focusManager.clearFocus()
                                    onSubmitRegistration()
                                },
                                onSwitchToLogin = {
                                    focusManager.clearFocus()
                                    onSwitchMode(AuthMode.LOGIN)
                                },
                            )

                            AuthMode.LOGIN -> LoginModeContent(
                                form = form,
                                errors = errors,
                                isLoading = isLoading,
                                banner = banner,
                                onEmailChanged = onEmailChanged,
                                onPasswordChanged = onPasswordChanged,
                                onTogglePasswordVisibility = onTogglePasswordVisibility,
                                onSubmitLogin = {
                                    focusManager.clearFocus()
                                    onSubmitLogin()
                                },
                                onForgotPassword = {
                                    focusManager.clearFocus()
                                    onSwitchMode(AuthMode.RESET_PASSWORD)
                                },
                                onSwitchToRegister = {
                                    focusManager.clearFocus()
                                    onSwitchMode(AuthMode.REGISTER)
                                },
                            )

                            AuthMode.RESET_PASSWORD -> ResetPasswordModeContent(
                                form = form,
                                errors = errors,
                                isLoading = isLoading,
                                banner = banner,
                                onEmailChanged = onEmailChanged,
                                onSubmitReset = {
                                    focusManager.clearFocus()
                                    onSubmitPasswordReset()
                                },
                                onBackToLogin = {
                                    focusManager.clearFocus()
                                    onSwitchMode(AuthMode.LOGIN)
                                },
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun RegisterModeContent(
    step: AuthStep,
    form: AuthFormState,
    errors: AuthFieldErrors,
    isLoading: Boolean,
    banner: AuthBannerMessage?,
    prefersReducedMotion: Boolean,
    travelDistancePx: Float,
    onFullNameChanged: (String) -> Unit,
    onMobileNumberChanged: (String) -> Unit,
    onEmailChanged: (String) -> Unit,
    onPasswordChanged: (String) -> Unit,
    onTogglePasswordVisibility: () -> Unit,
    onContinueFromIdentity: () -> Unit,
    onSubmitRegistration: () -> Unit,
    onSwitchToLogin: () -> Unit,
) {
    val density = LocalDensity.current
    val transitionProgress = remember { Animatable(if (step == AuthStep.PASSWORD) 1f else 0f) }

    LaunchedEffect(step, prefersReducedMotion) {
        val target = if (step == AuthStep.PASSWORD) 1f else 0f
        if (prefersReducedMotion) {
            transitionProgress.snapTo(target)
        } else {
            val duration = if (target > transitionProgress.value) {
                MotionTokens.AUTH_STEP_ENTER_MS
            } else {
                MotionTokens.AUTH_STEP_EXIT_MS
            }
            transitionProgress.animateTo(
                targetValue = target,
                animationSpec = tween(
                    durationMillis = duration,
                    easing = MotionTokens.EaseOutQuint,
                ),
            )
        }
    }

    val progress = transitionProgress.value
    val maxBlurPx = with(density) { MotionTokens.AUTH_STEP_MAX_BLUR_DP.dp.toPx() }
    val directionalBlurPx = if (prefersReducedMotion) {
        0f
    } else {
        (sin(progress.coerceIn(0f, 1f) * PI).toFloat()) * maxBlurPx
    }

    Column(modifier = Modifier.fillMaxWidth()) {
        StepProgressTrack(
            currentStep = step,
            prefersReducedMotion = prefersReducedMotion,
        )

        Spacer(modifier = Modifier.height(36.dp))

        Box(modifier = Modifier.fillMaxWidth()) {
            val showIdentity = progress < 0.999f
            val showPassword = progress > 0.001f

            if (showIdentity) {
                val identityAlpha = (1f - progress * 1.15f).coerceIn(0f, 1f)
                IdentityStepPanel(
                    form = form,
                    errors = errors,
                    isLoading = isLoading,
                    banner = if (step == AuthStep.IDENTITY) banner else null,
                    onFullNameChanged = onFullNameChanged,
                    onMobileNumberChanged = onMobileNumberChanged,
                    onEmailChanged = onEmailChanged,
                    onContinue = onContinueFromIdentity,
                    onSwitchToLogin = onSwitchToLogin,
                    modifier = Modifier
                        .fillMaxWidth()
                        .graphicsLayer {
                            alpha = identityAlpha
                            translationX = if (prefersReducedMotion) {
                                0f
                            } else {
                                -progress * travelDistancePx
                            }
                            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S && directionalBlurPx > 0.25f) {
                                renderEffect = PlatformRenderEffect.createBlurEffect(
                                    directionalBlurPx,
                                    0.01f,
                                    Shader.TileMode.CLAMP,
                                ).asComposeRenderEffect()
                            }
                        },
                )
            }

            if (showPassword) {
                val passwordAlpha = ((progress - 0.05f) / 0.95f).coerceIn(0f, 1f)
                PasswordStepPanel(
                    form = form,
                    errors = errors,
                    isLoading = isLoading,
                    banner = if (step == AuthStep.PASSWORD) banner else null,
                    onPasswordChanged = onPasswordChanged,
                    onTogglePasswordVisibility = onTogglePasswordVisibility,
                    onSubmit = onSubmitRegistration,
                    modifier = Modifier
                        .fillMaxWidth()
                        .graphicsLayer {
                            alpha = passwordAlpha
                            translationX = if (prefersReducedMotion) {
                                0f
                            } else {
                                (1f - progress) * travelDistancePx
                            }
                            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S && directionalBlurPx > 0.25f) {
                                renderEffect = PlatformRenderEffect.createBlurEffect(
                                    directionalBlurPx,
                                    0.01f,
                                    Shader.TileMode.CLAMP,
                                ).asComposeRenderEffect()
                            }
                        },
                )
            }
        }
    }
}

@Composable
private fun LoginModeContent(
    form: AuthFormState,
    errors: AuthFieldErrors,
    isLoading: Boolean,
    banner: AuthBannerMessage?,
    onEmailChanged: (String) -> Unit,
    onPasswordChanged: (String) -> Unit,
    onTogglePasswordVisibility: () -> Unit,
    onSubmitLogin: () -> Unit,
    onForgotPassword: () -> Unit,
    onSwitchToRegister: () -> Unit,
) {
    val passwordFocusRequester = remember { FocusRequester() }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("auth_mode_login"),
    ) {
        Text(
            text = stringResource(R.string.auth_login_title),
            style = MaterialTheme.typography.displayMedium,
            color = TharionTextPrimary,
        )
        Spacer(modifier = Modifier.height(10.dp))
        Text(
            text = stringResource(R.string.auth_login_subtitle),
            style = MaterialTheme.typography.bodyLarge,
            color = TharionTextSecondary,
        )

        Spacer(modifier = Modifier.height(28.dp))

        TharionStatusBanner(
            banner = banner,
            modifier = Modifier.padding(bottom = if (banner != null) 20.dp else 0.dp),
            testTag = "login_status_banner",
        )

        TharionTextField(
            value = form.email,
            onValueChange = onEmailChanged,
            label = stringResource(R.string.label_email_address),
            placeholder = stringResource(R.string.placeholder_email_address),
            errorText = errors.email?.let { resolveEmailError(it) },
            testTag = "input_login_email",
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Email,
                imeAction = ImeAction.Next,
            ),
            keyboardActions = KeyboardActions(
                onNext = { passwordFocusRequester.requestFocus() },
            ),
        )

        Spacer(modifier = Modifier.height(20.dp))

        TharionTextField(
            value = form.password,
            onValueChange = onPasswordChanged,
            label = stringResource(R.string.label_password),
            placeholder = stringResource(R.string.placeholder_password),
            errorText = errors.password?.let { resolvePasswordError(it) },
            isPassword = true,
            isPasswordVisible = form.isPasswordVisible,
            onTogglePasswordVisibility = onTogglePasswordVisibility,
            testTag = "input_login_password",
            modifier = Modifier.focusRequester(passwordFocusRequester),
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Password,
                imeAction = ImeAction.Done,
            ),
            keyboardActions = KeyboardActions(
                onDone = { onSubmitLogin() },
            ),
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 4.dp),
            horizontalArrangement = Arrangement.End,
        ) {
            TextButton(
                onClick = onForgotPassword,
                enabled = !isLoading,
                modifier = Modifier
                    .defaultMinSize(minHeight = 48.dp)
                    .testTag("button_forgot_password"),
            ) {
                Text(
                    text = stringResource(R.string.action_forgot_password),
                    style = TharionTypeTokens.InputLabel,
                    color = TharionLavender,
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        TharionPrimaryButton(
            text = stringResource(R.string.action_sign_in),
            onClick = onSubmitLogin,
            isLoading = isLoading,
            testTag = "button_sign_in",
        )

        Spacer(modifier = Modifier.height(18.dp))

        ModeSwitchRow(
            prefix = stringResource(R.string.auth_switch_to_register_prefix),
            action = stringResource(R.string.auth_switch_to_register_action),
            enabled = !isLoading,
            onClick = onSwitchToRegister,
            testTag = "button_switch_to_register",
        )
    }
}

@Composable
private fun ResetPasswordModeContent(
    form: AuthFormState,
    errors: AuthFieldErrors,
    isLoading: Boolean,
    banner: AuthBannerMessage?,
    onEmailChanged: (String) -> Unit,
    onSubmitReset: () -> Unit,
    onBackToLogin: () -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("auth_mode_reset"),
    ) {
        Text(
            text = stringResource(R.string.auth_reset_title),
            style = MaterialTheme.typography.displayMedium,
            color = TharionTextPrimary,
        )
        Spacer(modifier = Modifier.height(10.dp))
        Text(
            text = stringResource(R.string.auth_reset_subtitle),
            style = MaterialTheme.typography.bodyLarge,
            color = TharionTextSecondary,
        )

        Spacer(modifier = Modifier.height(28.dp))

        TharionStatusBanner(
            banner = banner,
            modifier = Modifier.padding(bottom = if (banner != null) 20.dp else 0.dp),
            testTag = "reset_status_banner",
        )

        TharionTextField(
            value = form.email,
            onValueChange = onEmailChanged,
            label = stringResource(R.string.label_email_address),
            placeholder = stringResource(R.string.placeholder_email_address),
            errorText = errors.email?.let { resolveEmailError(it) },
            testTag = "input_reset_email",
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Email,
                imeAction = ImeAction.Done,
            ),
            keyboardActions = KeyboardActions(
                onDone = { onSubmitReset() },
            ),
        )

        Spacer(modifier = Modifier.height(34.dp))

        TharionPrimaryButton(
            text = stringResource(R.string.action_send_reset_link),
            onClick = onSubmitReset,
            isLoading = isLoading,
            testTag = "button_send_reset_link",
        )

        Spacer(modifier = Modifier.height(18.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center,
        ) {
            TextButton(
                onClick = onBackToLogin,
                enabled = !isLoading,
                modifier = Modifier
                    .defaultMinSize(minHeight = 48.dp)
                    .testTag("button_reset_back_to_login"),
            ) {
                Text(
                    text = stringResource(R.string.action_back_to_sign_in),
                    style = TharionTypeTokens.InputLabel,
                    color = TharionTextSecondary,
                )
            }
        }
    }
}

@Composable
private fun AuthHeader(
    onBack: (() -> Unit)?,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(48.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            TharionLogoMark(
                size = 34.dp,
                showDepthElevation = true,
            )
            Spacer(modifier = Modifier.width(12.dp))
            Text(
                text = stringResource(R.string.brand_name),
                style = TharionTypeTokens.HeaderWordmark,
                color = TharionTextBrand,
            )
        }

        if (onBack != null) {
            IconButton(
                onClick = onBack,
                modifier = Modifier.testTag("auth_back_button"),
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                    contentDescription = stringResource(R.string.cd_navigate_back),
                    tint = TharionTextPrimary,
                    modifier = Modifier.size(22.dp),
                )
            }
        }
    }
}

@Composable
private fun StepProgressTrack(
    currentStep: AuthStep,
    prefersReducedMotion: Boolean,
) {
    val step2Fill by animateFloatAsState(
        targetValue = if (currentStep == AuthStep.PASSWORD) 1f else 0f,
        animationSpec = tween(
            durationMillis = if (prefersReducedMotion) 0 else MotionTokens.STEP_INDICATOR_MS,
            easing = MotionTokens.EaseOutQuint,
        ),
        label = "step_progress_fill",
    )
    val stepDescription = stringResource(R.string.cd_step_indicator, currentStep.index + 1, 2)

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .semantics { contentDescription = stepDescription },
        horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        Box(
            modifier = Modifier
                .weight(1f)
                .height(2.dp)
                .clip(RoundedCornerShape(percent = 50))
                .background(TharionTextPrimary),
        )
        Box(
            modifier = Modifier
                .weight(1f)
                .height(2.dp)
                .clip(RoundedCornerShape(percent = 50))
                .background(TharionBorderSubtle),
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth(step2Fill)
                    .height(2.dp)
                    .clip(RoundedCornerShape(percent = 50))
                    .background(TharionLavender),
            )
        }
    }
}

@Composable
private fun IdentityStepPanel(
    form: AuthFormState,
    errors: AuthFieldErrors,
    isLoading: Boolean,
    banner: AuthBannerMessage?,
    onFullNameChanged: (String) -> Unit,
    onMobileNumberChanged: (String) -> Unit,
    onEmailChanged: (String) -> Unit,
    onContinue: () -> Unit,
    onSwitchToLogin: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val mobileFocusRequester = remember { FocusRequester() }
    val emailFocusRequester = remember { FocusRequester() }

    Column(modifier = modifier.testTag("auth_step_identity")) {
        Text(
            text = stringResource(R.string.auth_step_identity_title),
            style = MaterialTheme.typography.displayMedium,
            color = TharionTextPrimary,
        )
        Spacer(modifier = Modifier.height(10.dp))
        Text(
            text = stringResource(R.string.auth_step_identity_subtitle),
            style = MaterialTheme.typography.bodyLarge,
            color = TharionTextSecondary,
        )

        Spacer(modifier = Modifier.height(28.dp))

        TharionStatusBanner(
            banner = banner,
            modifier = Modifier.padding(bottom = if (banner != null) 20.dp else 0.dp),
            testTag = "identity_status_banner",
        )

        TharionTextField(
            value = form.fullName,
            onValueChange = onFullNameChanged,
            label = stringResource(R.string.label_full_name),
            placeholder = stringResource(R.string.placeholder_full_name),
            errorText = errors.fullName?.let { resolveFullNameError(it) },
            testTag = "input_full_name",
            keyboardOptions = KeyboardOptions(
                capitalization = KeyboardCapitalization.Words,
                keyboardType = KeyboardType.Text,
                imeAction = ImeAction.Next,
            ),
            keyboardActions = KeyboardActions(
                onNext = { mobileFocusRequester.requestFocus() },
            ),
        )

        Spacer(modifier = Modifier.height(20.dp))

        TharionTextField(
            value = form.mobileNumber,
            onValueChange = onMobileNumberChanged,
            label = stringResource(R.string.label_mobile_number),
            placeholder = stringResource(R.string.placeholder_mobile_number),
            errorText = errors.mobileNumber?.let { resolveMobileError(it) },
            testTag = "input_mobile_number",
            modifier = Modifier.focusRequester(mobileFocusRequester),
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Phone,
                imeAction = ImeAction.Next,
            ),
            keyboardActions = KeyboardActions(
                onNext = { emailFocusRequester.requestFocus() },
            ),
        )

        Spacer(modifier = Modifier.height(20.dp))

        TharionTextField(
            value = form.email,
            onValueChange = onEmailChanged,
            label = stringResource(R.string.label_email_address),
            placeholder = stringResource(R.string.placeholder_email_address),
            errorText = errors.email?.let { resolveEmailError(it) },
            testTag = "input_email_address",
            modifier = Modifier.focusRequester(emailFocusRequester),
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Email,
                imeAction = ImeAction.Done,
            ),
            keyboardActions = KeyboardActions(
                onDone = { onContinue() },
            ),
        )

        Spacer(modifier = Modifier.height(34.dp))

        TharionPrimaryButton(
            text = stringResource(R.string.action_continue),
            onClick = onContinue,
            enabled = !isLoading,
            testTag = "button_continue_identity",
        )

        Spacer(modifier = Modifier.height(18.dp))

        ModeSwitchRow(
            prefix = stringResource(R.string.auth_switch_to_login_prefix),
            action = stringResource(R.string.auth_switch_to_login_action),
            enabled = !isLoading,
            onClick = onSwitchToLogin,
            testTag = "button_switch_to_login",
        )
    }
}

@Composable
private fun PasswordStepPanel(
    form: AuthFormState,
    errors: AuthFieldErrors,
    isLoading: Boolean,
    banner: AuthBannerMessage?,
    onPasswordChanged: (String) -> Unit,
    onTogglePasswordVisibility: () -> Unit,
    onSubmit: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val rules = remember(form.password) { AuthValidator.evaluatePasswordRules(form.password) }

    Column(modifier = modifier.testTag("auth_step_password")) {
        Text(
            text = stringResource(R.string.auth_step_password_title),
            style = MaterialTheme.typography.displayMedium,
            color = TharionTextPrimary,
        )
        Spacer(modifier = Modifier.height(10.dp))
        Text(
            text = stringResource(R.string.auth_step_password_subtitle),
            style = MaterialTheme.typography.bodyLarge,
            color = TharionTextSecondary,
        )

        Spacer(modifier = Modifier.height(28.dp))

        TharionStatusBanner(
            banner = banner,
            modifier = Modifier.padding(bottom = if (banner != null) 20.dp else 0.dp),
            testTag = "register_status_banner",
        )

        TharionTextField(
            value = form.password,
            onValueChange = onPasswordChanged,
            label = stringResource(R.string.label_password),
            placeholder = stringResource(R.string.placeholder_password),
            errorText = errors.password?.let { resolvePasswordError(it) },
            isPassword = true,
            isPasswordVisible = form.isPasswordVisible,
            onTogglePasswordVisibility = onTogglePasswordVisibility,
            testTag = "input_password",
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Password,
                imeAction = ImeAction.Done,
            ),
            keyboardActions = KeyboardActions(
                onDone = { onSubmit() },
            ),
        )

        Spacer(modifier = Modifier.height(18.dp))

        PasswordRulesRow(rules = rules)

        Spacer(modifier = Modifier.height(34.dp))

        TharionPrimaryButton(
            text = stringResource(R.string.action_create_account),
            onClick = onSubmit,
            isLoading = isLoading,
            testTag = "button_enter_app",
        )
    }
}

@Composable
private fun ModeSwitchRow(
    prefix: String,
    action: String,
    enabled: Boolean,
    onClick: () -> Unit,
    testTag: String,
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(
            text = prefix,
            style = TharionTypeTokens.HelperCaption,
            color = TharionTextSecondary,
        )
        TextButton(
            onClick = onClick,
            enabled = enabled,
            modifier = Modifier
                .defaultMinSize(minHeight = 48.dp)
                .testTag(testTag),
        ) {
            Text(
                text = action,
                style = TharionTypeTokens.InputLabel,
                color = TharionTextPrimary,
            )
        }
    }
}

@Composable
private fun PasswordRulesRow(rules: PasswordRuleStatus) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        PasswordRuleItem(
            label = stringResource(R.string.rule_min_length),
            satisfied = rules.hasMinLength,
        )
        PasswordRuleItem(
            label = stringResource(R.string.rule_has_letter),
            satisfied = rules.hasLetter,
        )
        PasswordRuleItem(
            label = stringResource(R.string.rule_has_number),
            satisfied = rules.hasNumber,
        )
    }
}

@Composable
private fun PasswordRuleItem(
    label: String,
    satisfied: Boolean,
) {
    val contentColor by animateColorAsState(
        targetValue = if (satisfied) TharionSuccess else TharionTextTertiary,
        animationSpec = tween(MotionTokens.INPUT_BORDER_MS),
        label = "rule_content_color",
    )

    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        Box(
            modifier = Modifier
                .size(16.dp)
                .clip(CircleShape)
                .background(
                    if (satisfied) TharionSuccess.copy(alpha = 0.16f) else TharionBorderSubtle,
                ),
            contentAlignment = Alignment.Center,
        ) {
            if (satisfied) {
                Icon(
                    imageVector = Icons.Rounded.Check,
                    contentDescription = null,
                    tint = TharionSuccess,
                    modifier = Modifier.size(11.dp),
                )
            }
        }
        Text(
            text = label,
            style = TharionTypeTokens.HelperCaption,
            color = contentColor,
        )
    }
}

@Composable
private fun resolveFullNameError(error: FullNameError): String = when (error) {
    FullNameError.REQUIRED -> stringResource(R.string.error_full_name_required)
    FullNameError.TOO_SHORT -> stringResource(R.string.error_full_name_short)
}

@Composable
private fun resolveMobileError(error: MobileError): String = when (error) {
    MobileError.REQUIRED -> stringResource(R.string.error_mobile_required)
    MobileError.INVALID_FORMAT -> stringResource(R.string.error_mobile_invalid)
}

@Composable
private fun resolveEmailError(error: EmailError): String = when (error) {
    EmailError.REQUIRED -> stringResource(R.string.error_email_required)
    EmailError.INVALID_FORMAT -> stringResource(R.string.error_email_invalid)
}

@Composable
private fun resolvePasswordError(error: PasswordError): String = when (error) {
    PasswordError.REQUIRED -> stringResource(R.string.error_password_required)
    PasswordError.MIN_LENGTH -> stringResource(R.string.error_password_min_length)
    PasswordError.MISSING_LETTER -> stringResource(R.string.error_password_letter)
    PasswordError.MISSING_NUMBER -> stringResource(R.string.error_password_number)
}
