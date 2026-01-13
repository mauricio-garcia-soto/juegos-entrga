package com.example.newplayjuegos
import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.view.Menu
import android.view.MenuItem
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.RatingBar
import android.widget.SeekBar
import android.widget.Toast

class Preferencias:AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_preferencias)
        val toolbar= findViewById<androidx.appcompat.widget.Toolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)
        val toast= findViewById<com.google.android.material.floatingactionbutton.FloatingActionButton>(R.id.botonEnviar)
        val radioGroup= findViewById<RadioGroup>(R.id.radioGroup)
        val ratingBar = findViewById<RatingBar>(R.id.ratingBar)
        val seekBar = findViewById<SeekBar>(R.id.seekBar)
        toast.setOnClickListener {
            if (radioGroup.checkedRadioButtonId !=-1){
                val seleccion= findViewById<RadioButton>(radioGroup.checkedRadioButtonId)
                Toast.makeText(this,"ha seleccionado "+ seleccion.text+ " y la puntiaicon es de " +findViewById<RatingBar>(R.id.ratingBar).rating,
                    Toast.LENGTH_SHORT).show()
            }else{
                Toast.makeText(this,"No has seleccionado niguna opcion", Toast.LENGTH_SHORT).show()
            }

        }
        seekBar.setOnSeekBarChangeListener(object: SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(seekBar: SeekBar, progress: Int, fromUser: Boolean) {
                ratingBar.rating = progress.toFloat()
            }
            override fun onStartTrackingTouch(seekBar: SeekBar) {}
            override fun onStopTrackingTouch(seekBar: SeekBar) {}
        })

        ratingBar.setOnRatingBarChangeListener { ratingBar, rating, fromUser ->
            seekBar.progress = rating.toInt()
        }

    }

    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menuInflater.inflate(R.menu.menu_main, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        val id = item.getItemId()
        if (id == R.id.action_buscar) {
            lanzarSerach()
            return true
        }
        return super.onOptionsItemSelected(item)
    }
    private fun lanzarSerach() {
        val i = Intent(this, Search::class.java)
        startActivity(i)
    }



}