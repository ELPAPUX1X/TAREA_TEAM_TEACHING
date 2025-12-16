package com.example.teamteachingpractice.service


import androidx.lifecycle.ViewModelProvider
import com.example.teamteachingpractice.data.Characters
import kotlinx.coroutines.channels.Channel
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET

interface RetrofitService{
    @GET("characters")
    suspend fun getCharacters(): List<Characters>

}

object RetrofitInstance{
    private const val BASE_URL = "https://stranger-things-api.fly.dev/api/v1/"
    private val retrofit = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    fun getRetrofitService(): RetrofitService {
        return retrofit.create(RetrofitService::class.java)
    }
}