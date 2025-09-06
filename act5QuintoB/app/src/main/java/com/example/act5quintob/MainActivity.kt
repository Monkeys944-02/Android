package com.example.act5quintob

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.act5quintob.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        val view = binding.root
        setContentView(view)

        binding.lblTitulo.text="App pasar parametros"

        val TxtValor = binding.TxtValor
        val BtnEnviar = binding.BtnEnviar

        BtnEnviar.setOnClickListener  {
            val intento1 = Intent(this, MainActivity2::class.java)
            intento1.putExtra("intento1", TxtValor.text.toString())
            startActivity(intento1)
        }
    }
}