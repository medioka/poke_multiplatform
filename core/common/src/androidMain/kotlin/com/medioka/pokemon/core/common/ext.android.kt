package com.medioka.pokemon.core.common

actual fun formatString(format: String, value: Any): String {
    return String.format(format, value)
}