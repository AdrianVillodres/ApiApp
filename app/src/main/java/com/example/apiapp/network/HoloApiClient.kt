package com.example.apiapp.network

import com.example.apiapp.model.Holomem
import retrofit2.http.GET
import retrofit2.http.Query

interface HoloApiClient {
    @GET("channels")
    suspend fun getHololiveTalents(
        @Query("org") org: String = "Hololive",
        @Query("type") type: String = "vtuber"
    ): List<Holomem>

}

/*
package com.example.apiapp.network

import com.example.apiapp.model.Holomem
import okhttp3.Response
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface HoloApiClient {
    @GET("channels/{channelId}")
    suspend fun getHololiveTalents(
        @Path("channelId") channelId: String = "UC4Fh9OcvIEWK405Cvg25jDw",
        @Query("org") org: String = "Hololive",
        @Query("type") type: String = "vtuber"
    ): retrofit2.Response<Holomem>


}
 */