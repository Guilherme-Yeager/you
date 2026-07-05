package io.github.guilhermeyeager.you.data.network.momento

import io.github.guilhermeyeager.you.data.network.NetworkMomentoApiResponse

interface MomentoNetworkDataSource {

    suspend fun inserirMomentos(momentos: List<NetworkMomento>): NetworkMomentoApiResponse<Unit>
}