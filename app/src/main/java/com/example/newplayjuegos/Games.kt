package com.example.newplayjuegos

import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.widget.CheckBox
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.floatingactionbutton.FloatingActionButton

class Games: AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_games)
        val toolbar= findViewById<androidx.appcompat.widget.Toolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)
        val fab = findViewById<FloatingActionButton>(R.id.fabConfirm)


        val cbAngry = findViewById<CheckBox>(R.id.cbAngry)
        val cbDragon = findViewById<CheckBox>(R.id.cbDragon)
        val cbHill = findViewById<CheckBox>(R.id.cbHill)
        val cbRadiant = findViewById<CheckBox>(R.id.cbRadiant)
        val cbPocket = findViewById<CheckBox>(R.id.cbPocket)
        val cbNinja = findViewById<CheckBox>(R.id.cbNinja)
        val cbAir = findViewById<CheckBox>(R.id.cbAir)

        fab.setOnClickListener {

            val seleccionados = mutableListOf<String>()

            if (cbAngry.isChecked) seleccionados.add("Angry Birds")
            if (cbDragon.isChecked) seleccionados.add("Dragon Fly")
            if (cbHill.isChecked) seleccionados.add("Hill Climbing Racing")
            if (cbRadiant.isChecked) seleccionados.add("Radiant Defense")
            if (cbPocket.isChecked) seleccionados.add("Pocket Soccer")
            if (cbNinja.isChecked) seleccionados.add("Ninja Jump")
            if (cbAir.isChecked) seleccionados.add("Air Control")

            if (seleccionados.isEmpty()) {
                Toast.makeText(
                    this, "No has seleccionado ningún juego", Toast.LENGTH_SHORT).show()
            } else {
                var mensaje = ""

                for (juego in seleccionados) {
                    mensaje += "\n"+juego
                }

                Toast.makeText(
                    this, "Seleccionados: $mensaje", Toast.LENGTH_LONG).show()
            }
        }
    }

    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menuInflater.inflate(R.menu.menu_main, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        val id = item.getItemId()
        if (id == R.id.action_buscar) {
            Toast.makeText(this, "busqueda", Toast.LENGTH_LONG).show()
            return true
        }
        return super.onOptionsItemSelected(item)
    }

}