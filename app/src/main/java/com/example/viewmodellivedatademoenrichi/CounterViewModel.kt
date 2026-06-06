package com.example.viewmodellivedatademoenrichi

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel

class CounterViewModel(private val state: SavedStateHandle) : ViewModel() {

    // Constant for SavedStateHandle key
    companion object {
        private const val COUNT_KEY = "count_key"
    }

    // Using SavedStateHandle to persist data even after process death
    private val _count = state.getLiveData<Int>(COUNT_KEY, 0)
    val count: LiveData<Int> = _count

    // For the "manual input" requirement
    private val _manualText = MutableLiveData<String>("Bienvenue !")
    val manualText: LiveData<String> = _manualText

    fun increment() {
        _count.value = (_count.value ?: 0) + 1
    }

    fun decrement() {
        _count.value = (_count.value ?: 0) - 1
    }

    fun reset() {
        _count.value = 0
    }

    fun updateManualText(newText: String) {
        if (newText.isNotBlank()) {
            _manualText.value = newText
        }
    }
}
