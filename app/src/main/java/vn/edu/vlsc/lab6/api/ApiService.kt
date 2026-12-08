package vn.edu.vlsc.lab6.api

import retrofit2.http.GET
import retrofit2.http.Path
import vn.edu.vlsc.lab6.model.Product

/**
 * Retrofit endpoint definitions for FakeStoreAPI.
 */
interface ApiService {
    @GET("products")
    suspend fun getProducts(): List<Product>

    @GET("products/{id}")
    suspend fun getProductDetail(@Path("id") id: Int): Product
}
