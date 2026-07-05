package io.github.guilhermeyeager.you.data.network.momento

import io.github.guilhermeyeager.you.data.network.NetworkMomentoApiResponse
import retrofit2.http.Body
import retrofit2.http.POST

interface RetrofitMomentoApi {

    @POST(value = "momentos")
    suspend fun inserirMomentos(@Body momentos: List<NetworkMomento>): NetworkMomentoApiResponse<Unit>
}