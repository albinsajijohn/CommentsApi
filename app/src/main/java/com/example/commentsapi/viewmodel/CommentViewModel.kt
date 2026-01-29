package com.example.commentsapi.viewmodel

import com.example.commentsapi.model.Comments
import com.example.commentsapi.repo.commentsRepo
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope

import kotlinx.coroutines.launch



class CommentViewModel: ViewModel() {
    private val commentsRepo = commentsRepo()

    private val _comments= MutableStateFlow<List<Comments>>(emptyList())
    val comments: StateFlow<List<Comments>> = _comments


    private val _isloading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isloading

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    init {
        fetchComments()
    }

    private fun fetchComments() {
        viewModelScope.launch {
            _isloading.value = true
            try {
                val response = commentsRepo.getComments()
                _comments.value = response
                _error.value = null

            } catch (e: Exception) {
                _error.value = e.localizedMessage ?: "Unknown Error"
            } finally {
                _isloading.value=false
            }
        }
    }
    }