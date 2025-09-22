package com.alejandrorivas.popcornfactory_riivasmoreno

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import com.alejandrorivas.popcornfactory_riivasmoreno.databinding.ActivityDetallePeliculaBinding

class DetallePelicula : AppCompatActivity() {

    private lateinit var binding: ActivityDetallePeliculaBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetallePeliculaBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val bundle = intent.extras
        val btnIniciar: Button = findViewById(R.id.btnRegresarMenu)

        btnIniciar.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
        }
        if (bundle != null){
            binding.ivPeliculaImagen.setImageResource(bundle.getInt("header"))
            binding.tvNombrePelicula.text = bundle.getString("titulo")
            binding.tvPeliculaDesc.text = bundle.getString("sinopsis")
        }


    }
}