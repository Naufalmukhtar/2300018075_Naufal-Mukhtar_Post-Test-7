package com.kemas7.prak7_075

import retrofit2.Call
import retrofit2.http.GET

interface ApiService {
    @GET ("en/books")
    fun getBook(): Call<List<Book>>
}