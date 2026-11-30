package ca.gbc.comp3074.fahim.mina.labex9.network

import ca.gbc.comp3074.fahim.mina.labex9.model.User
import retrofit2.http.GET
import retrofit2.http.Path

interface JsonPlaceholderApi {

    // Get all contacts
    @GET("users")
    suspend fun getUsers(): List<User>

    // Get one contact by ID
    @GET("users/{id}")
    suspend fun getUser(
        @Path("id") id: Int
    ): User
}