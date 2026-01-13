package com.example.newplayjuegos

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import android.view.Menu
import android.view.MenuItem
import android.widget.ArrayAdapter
import android.widget.Spinner
import android.widget.Toast

class NewPlayer: AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_newplayer)
        val toolbar= findViewById<androidx.appcompat.widget.Toolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)
        val spinner=findViewById<Spinner>(R.id.spinner)
        val telefonos= ArrayList<String>()
        telefonos.add("telefono 1")
        telefonos.add("telefono 2")
        telefonos.add("telefono 3")
        telefonos.add("telefono 4")
        val adaptar= ArrayAdapter(this,android.R.layout.simple_list_item_1,telefonos)
        spinner.adapter=adaptar
    }
    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        val menu2 =R.menu.menu_main
        menuInflater.inflate(menu2, menu)
        return true
    }
    public override fun onOptionsItemSelected(item:MenuItem): Boolean{
        val id = item.getItemId()
        if (id==R.id.action_buscar){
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