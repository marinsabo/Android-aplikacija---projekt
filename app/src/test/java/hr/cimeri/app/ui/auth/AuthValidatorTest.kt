package hr.cimeri.app.ui.auth

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class AuthValidatorTest {

    @Test
    fun `ispravna prijava nema gresaka`() {
        val errors = AuthValidator.validate(AuthMode.Login, name = "", email = "ana@primjer.hr", password = "lozinka1")
        assertFalse(errors.hasAny)
    }

    @Test
    fun `ime se ne trazi kod prijave`() {
        val errors = AuthValidator.validate(AuthMode.Login, name = "", email = "ana@primjer.hr", password = "123456")
        assertNull(errors.name)
    }

    @Test
    fun `registracija trazi ime`() {
        val errors = AuthValidator.validate(AuthMode.Register, name = "  ", email = "ana@primjer.hr", password = "123456")
        assertEquals(FieldError.NameEmpty, errors.name)
    }

    @Test
    fun `prazan i neispravan email`() {
        assertEquals(FieldError.EmailEmpty, AuthValidator.validate(AuthMode.Login, "", "", "123456").email)
        assertEquals(FieldError.EmailInvalid, AuthValidator.validate(AuthMode.Login, "", "ana@", "123456").email)
        assertEquals(FieldError.EmailInvalid, AuthValidator.validate(AuthMode.Login, "", "ana.primjer.hr", "123456").email)
    }

    @Test
    fun `lozinka mora imati najmanje 6 znakova`() {
        assertEquals(FieldError.PasswordEmpty, AuthValidator.validate(AuthMode.Login, "", "a@b.hr", "").password)
        assertEquals(FieldError.PasswordTooShort, AuthValidator.validate(AuthMode.Login, "", "a@b.hr", "12345").password)
        assertNull(AuthValidator.validate(AuthMode.Login, "", "a@b.hr", "123456").password)
    }

    @Test
    fun `viewmodel prikazuje greske tek nakon slanja i salje poruku kad je sve ispravno`() {
        val vm = AuthViewModel()
        vm.onEmailChange("ana@")
        assertFalse(vm.state.value.showErrors)

        vm.onSubmit()
        assertTrue(vm.state.value.showErrors)
        assertEquals(FieldError.EmailInvalid, vm.state.value.errors.email)

        vm.onEmailChange("ana@primjer.hr")
        vm.onPasswordChange("lozinka1")
        assertFalse(vm.state.value.errors.hasAny)

        vm.onSubmit()
        assertEquals(AuthMessage.LoginValid, vm.state.value.message)
        vm.onMessageShown()
        assertNull(vm.state.value.message)
    }
}
