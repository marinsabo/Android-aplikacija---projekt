package hr.cimeri.app.ui.auth

import androidx.annotation.StringRes
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.focus.FocusDirection
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import hr.cimeri.app.R
import hr.cimeri.app.ui.theme.CimeriTheme

@Composable
fun AuthRoute(viewModel: AuthViewModel = viewModel()) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    AuthScreen(
        state = state,
        onModeChange = viewModel::onModeChange,
        onNameChange = viewModel::onNameChange,
        onEmailChange = viewModel::onEmailChange,
        onPasswordChange = viewModel::onPasswordChange,
        onTogglePasswordVisibility = viewModel::onTogglePasswordVisibility,
        onForgotPassword = viewModel::onForgotPassword,
        onSubmit = viewModel::onSubmit,
        onMessageShown = viewModel::onMessageShown,
    )
}

@Composable
fun AuthScreen(
    state: AuthUiState,
    onModeChange: (AuthMode) -> Unit,
    onNameChange: (String) -> Unit,
    onEmailChange: (String) -> Unit,
    onPasswordChange: (String) -> Unit,
    onTogglePasswordVisibility: () -> Unit,
    onForgotPassword: () -> Unit,
    onSubmit: () -> Unit,
    onMessageShown: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val snackbarHostState = remember { SnackbarHostState() }
    val context = LocalContext.current
    val focusManager = LocalFocusManager.current

    LaunchedEffect(state.message) {
        val message = state.message ?: return@LaunchedEffect
        val text = when (message) {
            AuthMessage.LoginValid -> R.string.auth_submitted_login
            AuthMessage.RegisterValid -> R.string.auth_submitted_register
            AuthMessage.ForgotPasswordSoon -> R.string.auth_forgot_soon
        }
        snackbarHostState.showSnackbar(context.getString(text))
        onMessageShown()
    }

    val submit = {
        focusManager.clearFocus()
        onSubmit()
    }

    Scaffold(
        modifier = modifier,
        containerColor = MaterialTheme.colorScheme.background,
        snackbarHost = { SnackbarHost(snackbarHostState) },
    ) { innerPadding ->
        BoxWithConstraints(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .imePadding(),
        ) {
            Column(
                modifier = Modifier
                    .verticalScroll(rememberScrollState())
                    .heightIn(min = maxHeight)
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp, vertical = 32.dp),
            ) {
                Header()
                Spacer(Modifier.height(32.dp))

                ModeSwitch(mode = state.mode, onModeChange = onModeChange)
                Spacer(Modifier.height(24.dp))

                AnimatedVisibility(
                    visible = state.mode == AuthMode.Register,
                    enter = expandVertically(tween(250)) + fadeIn(tween(250)),
                    exit = shrinkVertically(tween(200)) + fadeOut(tween(150)),
                ) {
                    LabeledField(
                        label = R.string.auth_label_name,
                        value = state.name,
                        onValueChange = onNameChange,
                        placeholder = R.string.auth_placeholder_name,
                        error = state.errors.name.takeIf { state.showErrors },
                        keyboardOptions = KeyboardOptions(
                            capitalization = KeyboardCapitalization.Words,
                            imeAction = ImeAction.Next,
                        ),
                        keyboardActions = KeyboardActions(onNext = { focusManager.moveFocus(FocusDirection.Down) }),
                        modifier = Modifier.padding(bottom = 16.dp),
                    )
                }

                LabeledField(
                    label = R.string.auth_label_email,
                    value = state.email,
                    onValueChange = onEmailChange,
                    placeholder = R.string.auth_placeholder_email,
                    error = state.errors.email.takeIf { state.showErrors },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email, imeAction = ImeAction.Next),
                    keyboardActions = KeyboardActions(onNext = { focusManager.moveFocus(FocusDirection.Down) }),
                )
                Spacer(Modifier.height(16.dp))

                LabeledField(
                    label = R.string.auth_label_password,
                    value = state.password,
                    onValueChange = onPasswordChange,
                    placeholder = R.string.auth_placeholder_password,
                    error = state.errors.password.takeIf { state.showErrors },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password, imeAction = ImeAction.Done),
                    keyboardActions = KeyboardActions(onDone = { submit() }),
                    visualTransformation = if (state.isPasswordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                    trailingIcon = {
                        IconButton(onClick = onTogglePasswordVisibility) {
                            Icon(
                                painter = painterResource(
                                    if (state.isPasswordVisible) R.drawable.ic_visibility_off else R.drawable.ic_visibility
                                ),
                                contentDescription = stringResource(
                                    if (state.isPasswordVisible) R.string.auth_hide_password else R.string.auth_show_password
                                ),
                                modifier = Modifier.size(22.dp),
                            )
                        }
                    },
                )

                AnimatedVisibility(
                    visible = state.mode == AuthMode.Login,
                    enter = fadeIn(tween(200)),
                    exit = fadeOut(tween(150)),
                    modifier = Modifier.align(Alignment.End),
                ) {
                    TextButton(onClick = onForgotPassword) {
                        Text(
                            text = stringResource(R.string.auth_forgot_password),
                            style = MaterialTheme.typography.labelMedium,
                            color = CimeriTheme.extraColors.link,
                        )
                    }
                }

                Spacer(Modifier.weight(1f).heightIn(min = 32.dp))

                PrimaryButton(
                    text = stringResource(if (state.mode == AuthMode.Login) R.string.auth_cta_login else R.string.auth_cta_register),
                    onClick = submit,
                )
                Spacer(Modifier.height(14.dp))
                Text(
                    text = stringResource(R.string.auth_sync_note),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth(),
                )
            }
        }
    }
}

@Composable
private fun Header() {
    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        Box(
            modifier = Modifier
                .size(56.dp)
                .clip(MaterialTheme.shapes.large)
                .background(MaterialTheme.colorScheme.primary),
            contentAlignment = Alignment.Center,
        ) {
            Icon(
                painter = painterResource(R.drawable.ic_home),
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onPrimary,
                modifier = Modifier.size(28.dp),
            )
        }
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(
                text = stringResource(R.string.app_name),
                style = MaterialTheme.typography.displayMedium,
                color = MaterialTheme.colorScheme.onBackground,
            )
            Text(
                text = stringResource(R.string.auth_tagline),
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}

/** Segmentirani prekidač Prijava / Registracija s indikatorom koji klizi. */
@Composable
private fun ModeSwitch(mode: AuthMode, onModeChange: (AuthMode) -> Unit) {
    BoxWithConstraints(
        modifier = Modifier
            .fillMaxWidth()
            .height(52.dp)
            .clip(MaterialTheme.shapes.medium)
            .background(MaterialTheme.colorScheme.surfaceVariant)
            .padding(4.dp),
    ) {
        val segmentWidth = maxWidth / 2
        val indicatorOffset by animateDpAsState(
            targetValue = if (mode == AuthMode.Login) 0.dp else segmentWidth,
            animationSpec = tween(250),
            label = "indicatorOffset",
        )
        Box(
            modifier = Modifier
                .offset { IntOffset(indicatorOffset.roundToPx(), 0) }
                .width(segmentWidth)
                .fillMaxHeight()
                .clip(MaterialTheme.shapes.small)
                .background(MaterialTheme.colorScheme.surface),
        )
        Row(modifier = Modifier.fillMaxSize().selectableGroup()) {
            AuthMode.entries.forEach { option ->
                val selected = option == mode
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight()
                        .clip(MaterialTheme.shapes.small)
                        .selectable(selected = selected, role = Role.Tab, onClick = { onModeChange(option) }),
                    contentAlignment = Alignment.Center,
                ) {
                    Text(
                        text = stringResource(if (option == AuthMode.Login) R.string.auth_tab_login else R.string.auth_tab_register),
                        style = MaterialTheme.typography.labelLarge.copy(fontSize = MaterialTheme.typography.bodyMedium.fontSize),
                        color = MaterialTheme.colorScheme.onSurface,
                    )
                }
            }
        }
    }
}

@Composable
private fun LabeledField(
    @StringRes label: Int,
    value: String,
    onValueChange: (String) -> Unit,
    @StringRes placeholder: Int,
    error: FieldError?,
    keyboardOptions: KeyboardOptions,
    keyboardActions: KeyboardActions,
    modifier: Modifier = Modifier,
    visualTransformation: VisualTransformation = VisualTransformation.None,
    trailingIcon: (@Composable () -> Unit)? = null,
) {
    val colors = MaterialTheme.colorScheme
    Column(modifier = modifier, verticalArrangement = Arrangement.spacedBy(6.dp)) {
        Text(
            text = stringResource(label),
            style = MaterialTheme.typography.labelMedium,
            color = colors.onSurfaceVariant,
        )
        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            modifier = Modifier.fillMaxWidth(),
            placeholder = { Text(stringResource(placeholder)) },
            singleLine = true,
            isError = error != null,
            supportingText = error?.let { { Text(stringResource(it.messageRes())) } },
            keyboardOptions = keyboardOptions,
            keyboardActions = keyboardActions,
            visualTransformation = visualTransformation,
            trailingIcon = trailingIcon,
            textStyle = MaterialTheme.typography.bodyLarge,
            shape = MaterialTheme.shapes.medium,
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = colors.surface,
                unfocusedContainerColor = colors.surface,
                errorContainerColor = colors.surface,
                focusedBorderColor = colors.primary,
                unfocusedBorderColor = colors.outline,
                focusedPlaceholderColor = colors.onSurfaceVariant,
                unfocusedPlaceholderColor = colors.onSurfaceVariant,
                focusedTrailingIconColor = colors.onSurfaceVariant,
                unfocusedTrailingIconColor = colors.onSurfaceVariant,
                cursorColor = colors.primary,
            ),
        )
    }
}

/** Glavni gumb (marelica) koji se pri pritisku lagano smanji. */
@Composable
private fun PrimaryButton(text: String, onClick: () -> Unit) {
    val interaction = remember { MutableInteractionSource() }
    val pressed by interaction.collectIsPressedAsState()
    val scale by animateFloatAsState(if (pressed) 0.97f else 1f, tween(150), label = "pressScale")
    val extra = CimeriTheme.extraColors
    val container by animateColorAsState(extra.accent, label = "ctaColor")
    Button(
        onClick = onClick,
        interactionSource = interaction,
        modifier = Modifier
            .fillMaxWidth()
            .height(56.dp)
            .scale(scale),
        shape = MaterialTheme.shapes.medium,
        colors = ButtonDefaults.buttonColors(containerColor = container, contentColor = extra.onAccent),
        elevation = null,
    ) {
        Text(text = text, style = MaterialTheme.typography.labelLarge)
    }
}

@StringRes
private fun FieldError.messageRes(): Int = when (this) {
    FieldError.NameEmpty -> R.string.auth_error_name_empty
    FieldError.EmailEmpty -> R.string.auth_error_email_empty
    FieldError.EmailInvalid -> R.string.auth_error_email_invalid
    FieldError.PasswordEmpty -> R.string.auth_error_password_empty
    FieldError.PasswordTooShort -> R.string.auth_error_password_short
}

@Preview(name = "Prijava · svijetla", showBackground = true, widthDp = 390, heightDp = 844)
@Composable
private fun AuthScreenLightPreview() {
    CimeriTheme(darkTheme = false) {
        AuthScreen(
            state = AuthUiState(email = "ana@primjer.hr"),
            onModeChange = {}, onNameChange = {}, onEmailChange = {}, onPasswordChange = {},
            onTogglePasswordVisibility = {}, onForgotPassword = {}, onSubmit = {}, onMessageShown = {},
        )
    }
}

@Preview(name = "Registracija · tamna", showBackground = true, widthDp = 390, heightDp = 844)
@Composable
private fun AuthScreenDarkPreview() {
    CimeriTheme(darkTheme = true) {
        AuthScreen(
            state = AuthUiState(
                mode = AuthMode.Register,
                email = "ana@",
                showErrors = true,
                errors = AuthFieldErrors(name = FieldError.NameEmpty, email = FieldError.EmailInvalid, password = FieldError.PasswordEmpty),
            ),
            onModeChange = {}, onNameChange = {}, onEmailChange = {}, onPasswordChange = {},
            onTogglePasswordVisibility = {}, onForgotPassword = {}, onSubmit = {}, onMessageShown = {},
        )
    }
}
