package com.example.commentsapi.repo

import com.example.commentsapi.model.Comments
import com.example.commentsapi.network.LibraryInstance

class commentsRepo {
    suspend fun getComments() : List<Comments> {
        return LibraryInstance.api.getComments()
    }
}