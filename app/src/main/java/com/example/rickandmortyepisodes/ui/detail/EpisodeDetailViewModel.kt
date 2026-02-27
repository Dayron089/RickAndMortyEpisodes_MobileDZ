package com.example.rickandmortyepisodes.ui.detail

import androidx.lifecycle.SavedStateHandle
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

sealed interface EpisodeDetailUiState {
    data object Loading : EpisodeDetailUiState
    data class Content(
        val episode: Episode,
        val hasPrevious: Boolean,
        val hasNext: Boolean,
        val positionText: String
    ) : EpisodeDetailUiState
    data class Error(val message: String) : EpisodeDetailUiState
}

@HiltViewModel
class EpisodeDetailViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val repository: EpisodeRepository
) : ViewModel() {

    private val episodeIdsList: List<Int> = savedStateHandle
        .get<String>("episodeIds")
        ?.split(",")
        ?.mapNotNull { it.toIntOrNull() }
        ?: emptyList()

    private var currentIndex: Int = run {
        val initialId = savedStateHandle.get<Int>("episodeId") ?: 0
        val index = episodeIdsList.indexOf(initialId)
        if (index >= 0) index else 0
    }

    private val _uiState = MutableStateFlow<EpisodeDetailUiState>(EpisodeDetailUiState.Loading)
    val uiState: StateFlow<EpisodeDetailUiState> = _uiState.asStateFlow()

    init {
        loadCurrentEpisode()
    }

    fun loadCurrentEpisode() {
        val episodeId = episodeIdsList.getOrNull(currentIndex) ?: return
        viewModelScope.launch {
            _uiState.value = EpisodeDetailUiState.Loading
            try {
                val episode = repository.getEpisodeById(episodeId)
                _uiState.value = EpisodeDetailUiState.Content(
                    episode = episode,
                    hasPrevious = currentIndex > 0,
                    hasNext = currentIndex < episodeIdsList.size - 1,
                    positionText = "${currentIndex + 1} / ${episodeIdsList.size}"
                )
            } catch (e: Exception) {
                _uiState.value = EpisodeDetailUiState.Error(
                    e.localizedMessage ?: "Failed to load episode"
                )
            }
        }
    }

    fun onNextClick() {
        if (currentIndex < episodeIdsList.size - 1) {
            currentIndex++
            loadCurrentEpisode()
        }
    }

    fun onPreviousClick() {
        if (currentIndex > 0) {
            currentIndex--
            loadCurrentEpisode()
        }
    }
}
