package com.example.mynave2application.retrofit

import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface ApiService {
    @GET("posts")
    suspend fun getPosts():List<PostResponseItem>
    @GET("posts/{id}")
    suspend fun getSpecificDataById(@Path("id") id:Int ):PostResponseItem

//    @GET("posts/{id}")
//    suspend fun getPostById(@Path("id") postId: Int): Post
}