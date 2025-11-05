package com.example.playground

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class CounterViewModel : ViewModel() {
    // mutable private state
    private val _count = MutableStateFlow(0)

    // read-only public state
    val count: StateFlow<Int> = _count.asStateFlow()

    fun incrementCount() {
        // update the state
        _count.value++
    }
}