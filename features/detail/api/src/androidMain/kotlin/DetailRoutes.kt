import kotlinx.serialization.Serializable

@Serializable
sealed interface DetailRoutes {
    @Serializable
    data class DetailRoute(val name: String)
}

