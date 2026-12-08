package vn.edu.vlsc.lab6.repository

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import vn.edu.vlsc.lab6.api.RetrofitClient
import vn.edu.vlsc.lab6.model.Product

/**
 * Repository coordinating FakeStoreAPI requests safely on [Dispatchers.IO].
 */
class ProductRepository {
    // Chạy mạng trên luồng IO an toàn
    suspend fun fetchProducts(): List<Product> {
        return withContext(Dispatchers.IO) {
            RetrofitClient.instance.getProducts()
        }
    }

    suspend fun fetchProductDetail(productId: Int): Product {
        return withContext(Dispatchers.IO) {
            RetrofitClient.instance.getProductDetail(productId)
        }
    }
}
