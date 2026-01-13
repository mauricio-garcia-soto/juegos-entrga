package com.example.newplayjuegos


import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.Button
import android.content.Intent
import android.view.Menu
import android.content.ClipData.Item
import android.view.MenuItem
import android.widget.Toast
import com.example.newplayjuegos.Games


class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        val toolbar = findViewById<androidx.appcompat.widget.Toolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)
        val juego = findViewById(R.id.button1) as Button
        juego.setOnClickListener{lanzarGames()}
        val jugador = findViewById(R.id.button2) as Button
        jugador.setOnClickListener{lanzarNewPlayer()}
        val preferencias = findViewById(R.id.button3) as Button
        preferencias.setOnClickListener{lanzarPreferencias()}
        val Generos = findViewById(R.id.button4) as Button
       Generos.setOnClickListener { lanzarAbout() }


    }
    private fun lanzarNewPlayer() {
        val i = Intent(this, NewPlayer::class.java)
        startActivity(i)
    }
    private fun lanzarPreferencias() {
        val i = Intent(this, Preferencias::class.java)
        startActivity(i)
    }
    private fun lanzarGames() {
        val i = Intent(this, Games::class.java)
        startActivity(i)
    }
    private fun lanzarSerach() {
        val i = Intent(this, Search::class.java)
        startActivity(i)
    }
    private fun lanzarAbout() {
        val i = Intent(this, ActivityAbout::class.java)
        startActivity(i)
    }
    public override fun onCreateOptionsMenu(menu:Menu): Boolean{
        getMenuInflater().inflate(R.menu.menu_main,menu)
        return true
    }
    public override fun onOptionsItemSelected(item:MenuItem): Boolean{
     val id = item.getItemId()
        if (id==R.id.action_buscar){
           lanzarSerach()
        }
        return super.onOptionsItemSelected(item)
    }

}
