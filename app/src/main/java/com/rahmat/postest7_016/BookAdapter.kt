package com.rahmat.postest7_016

import android.content.Intent
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.rahmat.postest7_016.databinding.ItemBookBinding

class BookAdapter(private var list: List<Book>)
    : RecyclerView.Adapter<BookAdapter.ViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemBookBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(list[position])
    }

    override fun getItemCount(): Int = list.size

    inner class ViewHolder(private val binding: ItemBookBinding)
        : RecyclerView.ViewHolder(binding.root) {

        fun bind(book: Book) {

            // Set Text
            binding.txtTitle.text = book.title
            binding.txtRelease.text = book.releaseDate

            // Load Image
            Glide.with(binding.imgCover.context)
                .load(book.cover)
                .into(binding.imgCover)

            // Kirim ke Detail
            binding.root.setOnClickListener {
                val intent = Intent(binding.root.context, BookDetailActivity::class.java)

                intent.putExtra("title", book.title)
                intent.putExtra("originalTitle", book.originalTitle)
                intent.putExtra("releaseDate", book.releaseDate)
                intent.putExtra("description", book.description)
                intent.putExtra("pages", book.pages)
                intent.putExtra("cover", book.cover)

                binding.root.context.startActivity(intent)
            }
        }
    }
}
