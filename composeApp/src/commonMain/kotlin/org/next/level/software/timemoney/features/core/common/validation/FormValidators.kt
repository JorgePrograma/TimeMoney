package org.next.level.software.timemoney.features.core.common.validation

object FormValidators {
    val email = EmailValidator()
    val password = PasswordValidator()
    val name = NameValidator()
    val documentNumber = DocumentNumberValidator()
    val phone = PhoneValidator()
    val address = AddressValidator()
}