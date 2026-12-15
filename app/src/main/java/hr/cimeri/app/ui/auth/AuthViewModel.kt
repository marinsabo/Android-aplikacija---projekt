package hr.cimeri.app.ui.auth

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

enum class AuthMode { Login, Register }

/** Jednokratna poruka koju UI prikaže kao snackbar, a zatim potvrdi s [AuthViewModel.onMessageShown]. */
enum class AuthMessage { LoginValid, RegisterValid, ForgotPasswordSoon }

data class AuthUiState(
    val mode: AuthMode = AuthMode.Login,
    val name: String = "",
    val email: String = "",
    val password: String = "",
    val isPasswordVisible: Boolean = false,
    /** Greške se pokazuju tek nakon prvog pokušaja slanja, a zatim se osvježavaju dok korisnik tipka. */
    val showErrors: Boolean = false,
    val errors: AuthFieldErrors = AuthFieldErrors(),
    val message: AuthMessage? = null,
)

class AuthViewModel : ViewModel() {

    private val _state = MutableStateFlow(AuthUiState())
    val state: StateFlow<AuthUiState> = _state.asStateFlow()

    fun onModeChange(mode: AuthMode) = updateAndRevalidate { it.copy(mode = mode) }

    fun onNameChange(value: String) = updateAndRevalidate { it.copy(name = value) }

    fun onEmailChange(value: String) = updateAndRevalidate { it.copy(email = value) }

    fun onPasswordChange(value: String) = updateAndRevalidate { it.copy(password = value) }

    fun onTogglePasswordVisibility() = _state.update { it.copy(isPasswordVisible = !it.isPasswordVisible) }

    fun onForgotPassword() = _state.update { it.copy(message = AuthMessage.ForgotPasswordSoon) }

    fun onSubmit() {
        _state.update { current ->
            val errors = validate(current)
            if (errors.hasAny) {
                current.copy(showErrors = true, errors = errors)
            } else {
                // Ovdje će se pozvati Firebase Authentication (signIn / createUser).
                current.copy(
                    showErrors = false,
                    errors = errors,
                    message = if (current.mode == AuthMode.Login) AuthMessage.LoginValid else AuthMessage.RegisterValid,
                )
            }
        }
    }

    fun onMessageShown() = _state.update { it.copy(message = null) }

    private fun updateAndRevalidate(change: (AuthUiState) -> AuthUiState) {
        _state.update { current ->
            val next = change(current)
            if (next.showErrors) next.copy(errors = validate(next)) else next
        }
    }

    private fun validate(s: AuthUiState) = AuthValidator.validate(s.mode, s.name, s.email, s.password)
}
