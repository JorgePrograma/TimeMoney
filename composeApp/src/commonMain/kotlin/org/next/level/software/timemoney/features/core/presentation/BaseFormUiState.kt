package org.next.level.software.timemoney.features.core.presentation

interface BaseFormUiState<T> {
    val formState: UiState<T>
    val isLoading: Boolean get() = formState is UiState.Loading
    val isError: Boolean get() = formState is UiState.Error
    val errorMessage: String? get() = (formState as? UiState.Error)?.message
    val isSuccess: Boolean get() = formState is UiState.Success
}