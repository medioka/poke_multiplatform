package domain.usecase

import api.PokedexRepository
import model.Pokemon

class GetPokemonsUseCase(private val pokeDexRepository: PokedexRepository) {
    suspend operator fun invoke(limit: Int, offset: Int): List<Pokemon> {
        return pokeDexRepository.getListOfPokemon(limit, offset)
    }
}