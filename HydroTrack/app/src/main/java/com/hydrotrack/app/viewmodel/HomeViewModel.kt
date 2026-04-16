package com.hydrotrack.app.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.time.LocalDate
import java.time.format.DateTimeFormatter

data class HomeUiState(
    val userName: String = "Alex",
    val dateString: String = "",
    val drankMl: Int = 0,
    val goalMl: Int = 2000,
    val progress: Float = 0f,
    val glasses: Int = 0,
    val remainingMl: Int = 2000,
    val nextReminderMin: Int = 60,
    val streak: Int = 7
)

class HomeViewModel : ViewModel() {

    private val _state = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _state.asStateFlow()

    init {
        _state.update {
            it.copy(dateString = LocalDate.now()
                .format(DateTimeFormatter.ofPattern("EEEE, MMMM d")))
        }
        startCountdown()
    }

    fun addWater(ml: Int) {
        viewModelScope.launch {
            val s = _state.value
            val newDrank = (s.drankMl + ml).coerceAtMost(s.goalMl + 500)
            _state.update {
                it.copy(
                    drankMl      = newDrank,
                    progress     = (newDrank.toFloat() / s.goalMl).coerceIn(0f, 1f),
                    glasses      = newDrank / 250,
                    remainingMl  = (s.goalMl - newDrank).coerceAtLeast(0)
                )
            }
        }
    }

    private fun startCountdown() {
        viewModelScope.launch {
            var secs = 60 * 60
            while (true) {
                kotlinx.coroutines.delay(1000)
                secs = (secs - 1).coerceAtLeast(0)
                _state.update { it.copy(nextReminderMin = secs / 60) }
                if (secs == 0) secs = 60 * 60
            }
        }
    }
}
