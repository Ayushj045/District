package com.example.district.data.remote

import com.example.district.data.model.Job
import retrofit2.http.GET
import retrofit2.http.Query

interface JobApi {

    @GET("posts")
    suspend fun getJobs(
        @Query("_page") page: Int,
        @Query("_limit") limit: Int = 10
    ): List<Job>
}