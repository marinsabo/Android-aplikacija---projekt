package hr.cimeri.app.ui.auth

/** Greške polja na ekranu prijave. UI ih prevodi u tekst iz strings.xml. */
enum class FieldError {
    NameEmpty,
    EmailEmpty,
    EmailInvalid,
    PasswordEmpty,
    PasswordTooShort,
}

data class AuthFieldErrors(
    val name: FieldError? = null,
    val email: FieldError? = null,
    val password: FieldError? = null,
) {
    val hasAny: Boolean get() = name != null || email != null || password != null
}

/**
 * Pravila unosa za prijavu i registraciju.
 * Lozinka mora imati najmanje 6 znakova, kao što traži Firebase Authentication.
 */
object AuthValidator {
    const val MIN_PASSWORD_LENGTH = 6

    private val EMAIL_REGEX = Regex("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")

    fun validate(mode: AuthMode, name: String, email: String, password: String): AuthFieldErrors =
        AuthFieldErrors(
            name = if (mode == AuthMode.Register && name.isBlank()) FieldError.NameEmpty else null,
            email = when {
                email.isBlank() -> FieldError.EmailEmpty
                !EMAIL_REGEX.matches(email.trim()) -> FieldError.EmailInvalid
                else -> null
            },
            password = when {
                password.isEmpty() -> FieldError.PasswordEmpty
                password.length < MIN_PASSWORD_LENGTH -> FieldError.PasswordTooShort
                else -> null
            },
        )
}
