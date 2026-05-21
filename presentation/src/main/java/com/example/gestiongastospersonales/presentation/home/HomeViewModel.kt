package com.example.gestiongastospersonales.presentation.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.gestiongastospersonales.domain.model.MonthlySummary
import com.example.gestiongastospersonales.domain.repository.AuthRepository
import com.example.gestiongastospersonales.domain.repository.StatisticsRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class HomeUiState(
    val summary: MonthlySummary? = null,
    val userName: String = "",
    val isLoading: Boolean = true,
)

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val statisticsRepository: StatisticsRepository,
    private val authRepository: AuthRepository,
) : ViewModel() {

    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState = _uiState.asStateFlow()

    init {
        loadData()
    }

    fun loadData() {
        viewModelScope.launch {
            _uiState.value = HomeUiState(isLoading = true)

            val profile = authRepository.getProfile()
            val summary = statisticsRepository.getMonthlySummary()

            _uiState.value = HomeUiState(
                summary = summary.getOrNull(),
                userName = profile.getOrNull()?.name ?: "",
                isLoading = false,
            )
        }
    }
}
