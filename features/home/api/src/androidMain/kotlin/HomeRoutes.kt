import kotlinx.serialization.Serializable

@Serializable
sealed interface HomeRoutes {
    @Serializable
    data object HomeRoute
}

