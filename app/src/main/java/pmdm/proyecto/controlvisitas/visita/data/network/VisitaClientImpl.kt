package pmdm.proyecto.controlvisitas.visita.data.network


import pmdm.proyecto.controlvisitas.visita.ui.model.Visita
import retrofit2.Response
import retrofit2.Retrofit
import javax.inject.Inject

class VisitaClientImpl @Inject constructor(private val retrofit: Retrofit) : VisitaClient {

    private val api = retrofit.create(VisitaClient::class.java)

    override suspend fun getVisitaByFecha(fecha: String): Response<List<VisitaResponse>> {
        return api.getVisitaByFecha(fecha)
    }

    override suspend fun updateVisita(
        id: Long,
        visita: Visita
    ): Response<Unit> {
        return api.updateVisita(id, visita)
    }
}