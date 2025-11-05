package org.next.level.software.timemoney.features.core.common.validation

interface Validator<T> {
    fun validate(value: T): ValidationResult
}
