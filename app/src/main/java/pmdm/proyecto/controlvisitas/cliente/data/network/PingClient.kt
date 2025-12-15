package pmdm.proyecto.controlvisitas.cliente.data.network

import retrofit2.Response
import retrofit2.http.GET

interface PingClient {
    @GET("ping")
    suspend fun ping(): Response<Void>
}
