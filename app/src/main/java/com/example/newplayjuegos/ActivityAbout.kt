package com.example.newplayjuegos

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class ActivityAbout : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.about)
        val toolbar = findViewById<androidx.appcompat.widget.Toolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)
        val recyclerView= findViewById<RecyclerView>(R.id.recyclerViewAbout)
            val listaPOJO = ArrayList<POJO>()

        val pojo1 = POJO(R.drawable.image1,"Maria Mata",2014)
        listaPOJO.add(pojo1)
        val pojo2 = POJO(R.drawable.image2,"Antonio Sanz",1869)
        listaPOJO.add(pojo2)
        val pojo3 = POJO(R.drawable.image3,"Carlos",967)
        listaPOJO.add(pojo3)
        val pojo4 = POJO(R.drawable.image4,"Berta",945)
        listaPOJO.add(pojo4)
        val pojo5 = POJO(R.drawable.image5,"Hector Campos",879)
        listaPOJO.add(pojo5)
        val pojo6 = POJO(R.drawable.image6,"Ismael",678)
        listaPOJO.add(pojo6)
        val pojo7 = POJO(R.drawable.image7,"Mairio",999)
        listaPOJO.add(pojo7)

        recyclerView.layoutManager= LinearLayoutManager(this)
        val adapter = AdapterAbout(listaPOJO,this)
        recyclerView.adapter=adapter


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