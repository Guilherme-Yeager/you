package io.github.guilhermeyeager.you.data.network.momento

import io.github.guilhermeyeager.you.data.network.NetworkMomentoApiResponse

class MomentoNetworkDataSourceImpl(
    private val networkApi: RetrofitMomentoApi
) : MomentoNetworkDataSource {

    override suspend fun inserirMomentos(momentos: List<NetworkMomento>): NetworkMomentoApiResponse<Unit> {
        return networkApi.inserirMomentos(momentos)
    }
}