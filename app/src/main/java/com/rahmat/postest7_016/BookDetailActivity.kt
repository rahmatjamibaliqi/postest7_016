package com.rahmat.postest7_016

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.bumptech.glide.Glide
import com.rahmat.postest7_016.databinding.BookDetailBinding

class BookDetailActivity : AppCompatActivity() {

    private lateinit var binding: BookDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = BookDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)


        val title = intent.getStringExtra("title")
        val originalTitle = intent.getStringExtra("originalTitle")
        val releaseDate = intent.getStringExtra("releaseDate")
        val description = intent.getStringExtra("description")
        val pages = intent.getIntExtra("pages", 0)
        val cover = intent.getStringExtra("cover")

        binding.txtTitleDetail.text = title
        binding.txtOriginalTitleDetail.text = originalTitle
        binding.txtReleaseDetail.text = releaseDate
        binding.txtDescriptionDetail.text = description
        binding.txtPagesDetail.text = "Pages: $pages"

        Glide.with(this)
            .load(cover)
            .into(binding.imgCoverDetail)
    }
}
