package com.yxyn.myfinalproject.data.network

import com.yxyn.myfinalproject.data.network.ApiService
import com.yxyn.myfinalproject.data.network.QuoteDto
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit

object NetworkDataSource {

    private const val BASE_URL = "https://api.quotable.io/"

    private val okHttpClient: OkHttpClient by lazy {
        OkHttpClient.Builder()
            .connectTimeout(15, TimeUnit.SECONDS)
            .readTimeout(15, TimeUnit.SECONDS)
            .writeTimeout(15, TimeUnit.SECONDS)
            .addInterceptor(
                HttpLoggingInterceptor().apply {
                    level = HttpLoggingInterceptor.Level.BODY
                }
            )
            .build()
    }

    private val retrofit: Retrofit by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(okHttpClient)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    val apiService: ApiService by lazy {
        retrofit.create(ApiService::class.java)
    }

    suspend fun fetchMotivationalQuote(): Result<QuoteDto> {
        return try {
            val quotes = apiService.getMotivationalQuote()
            if (quotes.isNotEmpty()) {
                Result.success(quotes.first())
            } else {
                // Fallback to random quote
                val randomQuotes = apiService.getRandomQuote()
                if (randomQuotes.isNotEmpty()) {
                    Result.success(randomQuotes.first())
                } else {
                    Result.failure(Exception("未获取到格言"))
                }
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
