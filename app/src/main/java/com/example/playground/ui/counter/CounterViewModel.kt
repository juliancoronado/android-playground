package com.example.playground.ui.counter

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.playground.data.SettingsRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

class CounterViewModel(private val settingsRepository: SettingsRepository) : ViewModel() {
    // mutable private state
    private val _count = MutableStateFlow(0)

    // read-only public state
    val count: StateFlow<Int> = _count.asStateFlow()

    init {
        viewModelScope.launch {
            _count.value = settingsRepository.count.first()
        }
    }

    fun incrementCount() {
        // update the state
        _count.value++
        viewModelScope.launch {
            settingsRepository.saveCounter(_count.value)
        }
    }

    fun decrementCount() {
        if (_count.value <= 0) return
        // update the state
        _count.value--
        viewModelScope.launch {
            settingsRepository.saveCounter(_count.value)
        }
    }

    fun resetCount() {
        _count.value = 0
        viewModelScope.launch {
            settingsRepository.saveCounter(_count.value)
        }
    }
}

class CounterViewModelFactory(private val settingsRepository: SettingsRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(CounterViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return CounterViewModel(settingsRepository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
