package com.example.newplayjuegos

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton

class Search : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.generos)
        val fab= findViewById<FloatingActionButton>(R.id.botonMostrar)

        val recyclerView = findViewById<RecyclerView>(R.id.recyclerView)

        val listaGeneros = listOf(
            "Acción", "Aventura", "Deportes", "Disparos", "Lucha","Musical","Rol","Simulación"
        )

        recyclerView.layoutManager = LinearLayoutManager(this)
        val adapter = AdapterSearch(listaGeneros, this)
        recyclerView.adapter = adapter

        fab.setOnClickListener {
            com.google.android.material.snackbar.Snackbar.make(it, "botón + pulsado", com.google.android.material.snackbar.Snackbar.LENGTH_SHORT).show()
        }
    }
}
