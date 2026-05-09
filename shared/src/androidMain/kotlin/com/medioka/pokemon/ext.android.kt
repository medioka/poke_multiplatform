package com.medioka.pokemon

actual fun formatString(format: String, value: Any): String {
    return String.format(format, value)
}