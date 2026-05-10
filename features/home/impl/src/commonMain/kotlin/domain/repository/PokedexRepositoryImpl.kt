package domain.repository

import api.PokedexRepository
import com.medioka.pokemon.core.network.mapData
import data.remote.service.PokeDexService
import model.Pokemon

internal class PokedexRepositoryImpl(private val pokeDexService: PokeDexService) : PokedexRepository {
    override suspend fun getListOfPokemon(limit: Int, offset: Int): List<Pokemon> {
        val result = pokeDexService.fetchPokemonList(limit, offset)
        return result.mapData { it.pokemons?.map { it.toDomain() }.orEmpty() }
    }
}