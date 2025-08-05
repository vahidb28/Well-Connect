package beigi.v.wellconnect.domain

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import java.util.concurrent.TimeUnit

class TimerViewModel : ViewModel() {

    var elapsedTime by mutableStateOf(0L)
        private set

    fun startTimer() {
        viewModelScope.launch {
            while (true) {
                delay(1000) // Update every second
                elapsedTime += 1000
            }
        }
    }

    fun resetTimer() {
        elapsedTime = 0L
    }

    fun formatTime(): String {
        val hours = TimeUnit.MILLISECONDS.toHours(elapsedTime)
        val minutes = TimeUnit.MILLISECONDS.toMinutes(elapsedTime) % 60
        val seconds = TimeUnit.MILLISECONDS.toSeconds(elapsedTime) % 60

        return String.format("%02d:%02d:%02d", hours, minutes, seconds)
    }
}