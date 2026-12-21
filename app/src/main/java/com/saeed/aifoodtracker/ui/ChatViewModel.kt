package com.saeed.aifoodtracker.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.saeed.aifoodtracker.repository.FoodRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ChatViewModel @Inject constructor(
    private val foodRepository: FoodRepository
) : ViewModel() {
    private val _messages = MutableStateFlow<List<ChatMessage>>(emptyList())
    val messages: StateFlow<List<ChatMessage>> = _messages

    fun sendMessage(userMessage: String) {
        val request = ChatMessage(Sender.USER, userMessage.trim())
        _messages.value += request
        viewModelScope.launch {
            val reply = if (request.content.equals("makrot", ignoreCase = true)) {
                dailySummary(foodRepository.getEntriesByDate(request.timestamp).first())
            } else {
                "Tunnistan vain komennon ”makrot”. Viestiä ei tallennettu ruokapäiväkirjaan."
            }
            _messages.value += ChatMessage(Sender.APP, reply)
        }
    }
}
