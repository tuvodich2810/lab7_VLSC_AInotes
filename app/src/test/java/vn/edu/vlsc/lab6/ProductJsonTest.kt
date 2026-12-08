package vn.edu.vlsc.lab6

import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Test
import vn.edu.vlsc.lab6.model.Product

class ProductJsonTest {

    private val gson = Gson()

    @Test
    fun parseProductDetail_mapsAllFieldsAndRating() {
        val json = """
            {
              "id": 1,
              "title": "Fjallraven - Foldsack No. 1 Backpack, Fits 15 Laptops",
              "price": 109.95,
              "description": "Your perfect pack for everyday use.",
              "category": "men's clothing",
              "image": "https://fakestoreapi.com/img/81fPKd-2AYL._AC_SL1500_t.png",
              "rating": {"rate": 3.9, "count": 120}
            }
        """.trimIndent()

        val product = gson.fromJson(json, Product::class.java)

        assertEquals(1, product.id)
        assertEquals("Fjallraven - Foldsack No. 1 Backpack, Fits 15 Laptops", product.title)
        assertEquals(109.95, product.price, 0.001)
        assertEquals("https://fakestoreapi.com/img/81fPKd-2AYL._AC_SL1500_t.png", product.imageUrl)
        assertEquals("men's clothing", product.category)
        assertEquals("Your perfect pack for everyday use.", product.description)
        assertNotNull(product.rating)
        assertEquals(3.9, product.rating!!.rate, 0.001)
        assertEquals(120, product.rating!!.count)
    }

    @Test
    fun parseProductList_mapsArrayCorrectly() {
        val json = """
            [
              {"id": 1, "title": "Item A", "price": 12.5, "image": "https://example.com/a.png"},
              {"id": 2, "title": "Item B", "price": 99.0, "image": "https://example.com/b.png"}
            ]
        """.trimIndent()

        val listType = object : TypeToken<List<Product>>() {}.type
        val products: List<Product> = gson.fromJson(json, listType)

        assertEquals(2, products.size)
        assertEquals("Item B", products[1].title)
        assertEquals("https://example.com/b.png", products[1].imageUrl)
    }
}
