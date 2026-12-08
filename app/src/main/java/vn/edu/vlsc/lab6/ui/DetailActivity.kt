package vn.edu.vlsc.lab6.ui

import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import coil.load
import vn.edu.vlsc.lab6.R
import vn.edu.vlsc.lab6.databinding.ActivityDetailBinding
import vn.edu.vlsc.lab6.viewmodel.ProductDetailViewModel

/**
 * Detail screen fetching and displaying full product information for a given product ID.
 */
class DetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailBinding
    private val viewModel: ProductDetailViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        applyWindowInsets()

        val productId = intent.getIntExtra(EXTRA_PRODUCT_ID, -1)
        binding.btnBack.setOnClickListener { finish() }
        binding.btnDetailRetry.setOnClickListener {
            if (productId > 0) viewModel.loadProductDetail(productId)
        }

        observeViewModel()

        if (savedInstanceState == null && productId > 0) {
            viewModel.loadProductDetail(productId)
        } else if (productId <= 0) {
            binding.tvDetailError.text = getString(R.string.error_network_prefix, "Invalid product ID")
            binding.layoutDetailError.visibility = View.VISIBLE
        }
    }

    private fun applyWindowInsets() {
        ViewCompat.setOnApplyWindowInsetsListener(binding.detailMain) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    private fun observeViewModel() {
        viewModel.product.observe(this) { product ->
            binding.scrollContent.visibility = View.VISIBLE
            binding.layoutDetailError.visibility = View.GONE
            binding.tvDetailCategory.text = product.category.uppercase()
            binding.tvDetailTitle.text = product.title
            binding.tvDetailPrice.text = getString(R.string.product_price, product.price)
            binding.tvDetailDescription.text = product.description

            val rating = product.rating
            binding.tvDetailRating.text = getString(
                R.string.detail_rating_format,
                rating?.rate ?: 0.0,
                rating?.count ?: 0
            )
            binding.imgDetailProduct.contentDescription =
                getString(R.string.product_image_desc, product.title)
            binding.imgDetailProduct.load(product.imageUrl) {
                crossfade(true)
            }
        }

        viewModel.isLoading.observe(this) { isLoading ->
            binding.detailProgressBar.visibility = if (isLoading) View.VISIBLE else View.GONE
            if (isLoading) {
                binding.layoutDetailError.visibility = View.GONE
                binding.scrollContent.visibility = View.GONE
            }
        }

        viewModel.errorMessage.observe(this) { errorMsg ->
            if (errorMsg != null) {
                binding.tvDetailError.text = getString(R.string.error_network_prefix, errorMsg)
                binding.layoutDetailError.visibility = View.VISIBLE
                binding.scrollContent.visibility = View.GONE
            }
        }
    }

    companion object {
        const val EXTRA_PRODUCT_ID = "extra_product_id"
    }
}
