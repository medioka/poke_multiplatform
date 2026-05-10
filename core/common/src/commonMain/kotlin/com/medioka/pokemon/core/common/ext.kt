package com.medioka.pokemon.core.common

expect fun formatString(format: String, value: Any): String

fun Int?.orZero(): Int {
    return this ?: 0
}

inline fun <reified T : Any> T?.orDefault(default: () -> T): T {
    return this ?: default()
}