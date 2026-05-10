package domain.repository

import api.PokedexInfoRepository
import com.medioka.pokemon.core.network.mapData
import data.service.PokedexInfoService
import model.PokemonInfo

internal class PokedexInfoRepositoryImpl(private val pokedexInfoService: PokedexInfoService) :
    PokedexInfoRepository {
    override suspend fun getPokemonInfo(name: String): PokemonInfo {
        val result = pokedexInfoService.fetchPokemonInfo(name)
        return result.mapData { it.toDomain() }
    }
}