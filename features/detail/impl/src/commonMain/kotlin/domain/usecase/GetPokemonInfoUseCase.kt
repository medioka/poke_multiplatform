package domain.usecase

import api.PokedexInfoRepository
import model.PokemonInfo

class GetPokemonInfoUseCase(private val pokeDexInfoRepository: PokedexInfoRepository) {
    suspend operator fun invoke(name: String): PokemonInfo {
        return pokeDexInfoRepository.getPokemonInfo(name)
    }
}