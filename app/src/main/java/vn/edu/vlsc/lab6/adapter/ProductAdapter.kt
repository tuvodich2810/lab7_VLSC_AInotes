package vn.edu.vlsc.lab6.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import coil.load
import vn.edu.vlsc.lab6.R
import vn.edu.vlsc.lab6.databinding.ItemProductBinding
import vn.edu.vlsc.lab6.model.Product

/**
 * RecyclerView adapter binding [Product] items with Coil image loading and [DiffUtil] updates.
 */
class ProductAdapter(
    private val onItemClick: (Product) -> Unit = {}
) : ListAdapter<Product, ProductAdapter.ProductViewHolder>(ProductDiffCallback) {

    inner class ProductViewHolder(private val binding: ItemProductBinding) :
        RecyclerView.ViewHolder(binding.root) {

        init {
            binding.root.setOnClickListener {
                val position = bindingAdapterPosition
                if (position != RecyclerView.NO_POSITION) {
                    onItemClick(getItem(position))
                }
            }
        }

        fun bind(product: Product) {
            val context = binding.root.context
            binding.apply {
                tvTitle.text = product.title
                tvCategory.text = product.category
                tvPrice.text = context.getString(R.string.product_price, product.price)
                imgProduct.contentDescription =
                    context.getString(R.string.product_image_desc, product.title)

                imgProduct.load(product.imageUrl) {
                    crossfade(true)
                }
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProductViewHolder {
        val binding = ItemProductBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return ProductViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ProductViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    object ProductDiffCallback : DiffUtil.ItemCallback<Product>() {
        override fun areItemsTheSame(oldItem: Product, newItem: Product): Boolean =
            oldItem.id == newItem.id

        override fun areContentsTheSame(oldItem: Product, newItem: Product): Boolean =
            oldItem == newItem
    }
}
