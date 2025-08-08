package beigi.v.wellconnect.domain

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import beigi.v.wellconnect.data.model.ConnectionStatus
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.util.concurrent.TimeUnit
import kotlin.random.Random

class TimerViewModel : ViewModel() {

    // زمان سپری شده به میلی‌ثانیه که می‌تواند از بیرون کلاس خوانده شود اما فقط از داخل کلاس مقداردهی می‌شود
    var elapsedTime by mutableStateOf(0L)
        private set

    // وضعیت اتصال به صورت StateFlow که فقط از داخل کلاس قابل تغییر است
    private val _connectionState = MutableStateFlow<ConnectionStatus>(ConnectionStatus.DISCONNECTED)

    // حالت عمومی وضعیت اتصال که از بیرون کلاس قابل مشاهده است
    val connectionStatus = _connectionState.asStateFlow()

    // Job برای مدیریت و لغو تایمر
    private var timerJob: Job? = null

    // توقف تایمر با لغو Job مربوطه
    private fun stopTimer() {
        timerJob?.cancel()
        timerJob = null
    }

    // شروع تایمر که هر ثانیه یک بار elapsedTime را افزایش می‌دهد
    private fun startTimer() {
        timerJob = viewModelScope.launch {
            while (true) {
                delay(1000) // تاخیر یک ثانیه‌ای
                elapsedTime += 1000 // افزایش زمان سپری شده
            }
        }
    }

    // ریست کردن تایمر به مقدار اولیه و توقف آن
    private fun resetTimer() {
        elapsedTime = 0L
        stopTimer()
    }

    // شبیه‌سازی فرآیند اتصال
    fun connectingSimulation() {
        viewModelScope.launch {
            // ایجاد یک تاخیر تصادفی بین 1 تا 5 ثانیه
            val connectionDelay = mutableStateOf(generateRandomNumberForDelay())
            // تغییر وضعیت به "در حال اتصال"
            _connectionState.emit(ConnectionStatus.PENDING)
            // انتظار برای پایان تاخیر
            delay(connectionDelay.value)
            // تغییر وضعیت به "متصل شد"
            _connectionState.emit(ConnectionStatus.CONNECTED)
            // شروع تایمر
            startTimer()
        }
    }

    // شبیه‌سازی فرآیند قطع اتصال
    fun disConnectingSimulation() {
        viewModelScope.launch {
            // تغییر وضعیت به "متصل شد" (ممکن است برای انیمیشن‌های قطع اتصال استفاده شود)
            _connectionState.emit(ConnectionStatus.CONNECTED)
            // تاخیر یک ثانیه‌ای
            delay(1000)
            // ریست کردن تایمر
            resetTimer()
            // تغییر وضعیت به "قطع اتصال"
            _connectionState.emit(ConnectionStatus.DISCONNECTED)
        }
    }

    // تولید عدد تصادفی بین 1000 تا 5000 میلی‌ثانیه (1 تا 5 ثانیه)
    private fun generateRandomNumberForDelay(): Long {
        return Random.nextLong(1000, 5000)
    }

    // فرمت کردن زمان به صورت HH:MM:SS
    fun formatTime(): String {
        val hours = TimeUnit.MILLISECONDS.toHours(elapsedTime)
        val minutes = TimeUnit.MILLISECONDS.toMinutes(elapsedTime) % 60
        val seconds = TimeUnit.MILLISECONDS.toSeconds(elapsedTime) % 60

        return String.format("%02d:%02d:%02d", hours, minutes, seconds)
    }
}