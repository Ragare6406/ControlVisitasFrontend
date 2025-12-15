package pmdm.proyecto.controlvisitas.visita.ui.model

import pmdm.proyecto.controlvisitas.visita.data.network.VisitaResponse

data class Visita(
    val fecha: String,
    val hora_llegada: String,
    val hora_salida: String,
    val observaciones: String?,
    val cliente: VisitaResponse.ClienteId
)


