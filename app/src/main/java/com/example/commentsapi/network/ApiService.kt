package com.example.commentsapi.network

import com.example.commentsapi.model.Comments
import org.w3c.dom.Comment
import retrofit2.http.GET

interface ApiService {
    @GET("comments")
    suspend fun getComments(): List<Comments>

}

