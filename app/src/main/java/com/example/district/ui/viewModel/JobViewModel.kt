package com.example.district.ui.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.district.data.model.Job
import com.example.district.data.repository.JobRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class JobViewModel : ViewModel() {

    private val repository = JobRepository()

    private val _jobs = MutableStateFlow<List<Job>>(emptyList())
    val jobs: StateFlow<List<Job>> = _jobs

    private var currentPage = 1
    private var isLoading = false

    init {
        loadNextPage()
    }

    fun loadNextPage() {
        if (isLoading) return

        isLoading = true
        viewModelScope.launch {
            val newJobs = repository.getJobs(currentPage)
            _jobs.value = _jobs.value + newJobs
            currentPage++
            isLoading = false
        }
    }
}