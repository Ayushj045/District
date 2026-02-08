package com.example.district.data.repository

import com.example.district.data.remote.RetrofitInstance


class JobRepository {

    suspend fun getJobs(page: Int) =
        RetrofitInstance.api.getJobs(page)
}