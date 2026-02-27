package com.example.rickandmortyepisodes.ui.list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.rickandmortyepisodes.domain.model.Episode
import com.example.rickandmortyepisodes.domain.repository.EpisodeRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed interface EpisodeListUiState {
    data object Loading : EpisodeListUiState
    data class Content(val episodes: List<Episode>) : EpisodeListUiState
    data class Error(val message: String) : EpisodeListUiState
}

@HiltViewModel
class EpisodeListViewModel @Inject constructor(
    private val repository: EpisodeRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<EpisodeListUiState>(EpisodeListUiState.Loading)
    val uiState: StateFlow<EpisodeListUiState> = _uiState.asStateFlow()

    init {
        loadEpisodes()
    }

    fun loadEpisodes() {
        viewModelScope.launch {
            _uiState.value = EpisodeListUiState.Loading
            try {
                val episodes = repository.getEpisodes(page = 1)
                _uiState.value = EpisodeListUiState.Content(episodes)
            } catch (e: Exception) {
                _uiState.value = EpisodeListUiState.Error(
                    e.localizedMessage ?: "Unknown error occurred"
                )
            }
        }
    }
}
