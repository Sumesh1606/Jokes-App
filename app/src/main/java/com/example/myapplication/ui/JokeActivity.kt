package com.example.myapplication.ui

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.ViewModelProvider
import com.bumptech.glide.Glide
import com.example.myapplication.R
import com.example.myapplication.viewmodel.JokesViewModel

class JokeActivity : AppCompatActivity() {

    private lateinit var txtJokeHeading: TextView
    private lateinit var txtJoke: TextView
    private lateinit var imgIcon: ImageView
    private lateinit var viewModel: JokesViewModel
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_joke)

        txtJokeHeading = findViewById(R.id.txtJokeHeading)
        txtJoke = findViewById(R.id.txtJoke)
        imgIcon = findViewById(R.id.imgIcon)

        val category = intent.getStringExtra("category") ?: ""

        txtJokeHeading.text = "${category.uppercase()} Joke"

        viewModel = ViewModelProvider(this)[JokesViewModel::class.java]
        viewModel.loadJoke(category)

        viewModel.jokesLiveData.observe(this) { joke ->
            txtJoke.text = joke.value

            Glide.with(this)
                .load(joke.icon_url)
                .into(imgIcon)
        }

    }
}