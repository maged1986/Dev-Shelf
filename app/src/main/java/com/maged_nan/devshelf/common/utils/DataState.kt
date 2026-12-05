package com.maged_nan.devshelf.common.utils

sealed class DataState<T> {
    data class Loading<T>(val isLoading: Boolean): DataState<T>()
    data class Success<T>(val data:T): DataState<T>()
    data class Error<T>(val errorMsg:String): DataState<T>()
}

sealed class UiComponent{
    data class Toast(val toastMsg:String): UiComponent()
    data class SnackBar(val msg:String): UiComponent()
}