package com.medioka.pokemon.features.pokedex.domain.model

import com.medioka.pokemon.formatString
import kotlin.random.Random

data class PokemonInfo(
    val id: Int = Int.MAX_VALUE,
    val name: String = "",
    val height: Int = 0,
    val weight: Int = 0,
    val experience: Int = 0,
    val types: List<Types> = emptyList(),
    val stats: List<Stats> = emptyList()
) {
    val hp: Int by lazy {
        stats.firstOrNull { it.stat.name == "hp" }?.baseStat ?: Random.nextInt(MAX_HP)
    }
    val attack: Int by lazy {
        stats.firstOrNull { it.stat.name == "attack" }?.baseStat ?: Random.nextInt(MAX_ATTACK)
    }
    val defense: Int by lazy {
        stats.firstOrNull { it.stat.name == "defense" }?.baseStat ?: Random.nextInt(MAX_DEFENSE)
    }
    val speed: Int by lazy {
        stats.firstOrNull { it.stat.name == "speed" }?.baseStat ?: Random.nextInt(MAX_SPEED)
    }

    data class Types(
        val slot: Int = 0,
        val type: Type = Type()
    )

    data class Stats(
        val baseStat: Int = 0,
        val effort: Int = 0,
        val stat: Stat = Stat()
    )

    data class Stat(
        val name: String = ""
    )

    data class Type(
        val name: String = ""
    )

    fun getIdString(): String = formatString("#%02d", id)
    fun getWeightString(): String = formatString("%.0f KG", weight.toFloat() / 10)
    fun getHeightString(): String = formatString("%.0f M", height.toFloat() / 10)
    fun getHpString(): String = " $hp/$MAX_HP"
    fun getAttackString(): String = " $attack/$MAX_ATTACK"
    fun getDefenseString(): String = " $defense/$MAX_DEFENSE"
    fun getSpeedString(): String = " $speed/$MAX_SPEED"
    fun getExpString(): String = " $experience/$MAX_EXP"

    companion object {
        const val MAX_HP = 300
        const val MAX_ATTACK = 300
        const val MAX_DEFENSE = 300
        const val MAX_SPEED = 300
        const val MAX_EXP = 1000
    }
}