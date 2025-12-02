package com.ahim.postest7

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.ahim.postest7.databinding.ActivityDetaillBinding
import com.bumptech.glide.Glide

class DetailActivity : AppCompatActivity() {
    private lateinit var binding: ActivityDetaillBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetaillBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Ambil data dari Intent
        val title = intent.getStringExtra("title")
        val releaseDate = intent.getStringExtra("releaseDate")
        val description = intent.getStringExtra("description")
        val cover = intent.getStringExtra("cover")
        val pages = intent.getIntExtra("pages", 0)

        // Isi ke UI
        binding.txtDetailTitle.text = title
        binding.txtDetailTitle2.text = title
        binding.txtDetailRelease.text = releaseDate
        binding.txtDetailDesc.text = description
        binding.txtDetailPages.text = "Pages: $pages"

        Glide.with(this)
            .load(cover)
            .into(binding.imgDetailCover)
    }
}