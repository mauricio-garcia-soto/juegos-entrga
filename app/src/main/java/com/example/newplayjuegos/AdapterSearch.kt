package com.example.newplayjuegos;

import android.view.View;
import android.view.ViewGroup
import android.widget.TextView;
import android.content.Context
import android.view.LayoutInflater
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView;

public class AdapterSearch( private val datosSearch: List<String>,
                             private val context: Context) : RecyclerView.Adapter<AdapterSearch.SearchViewHolder>()   {
    class SearchViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
    val textoElemento : TextView = itemView.findViewById(R.id.textView)
}
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SearchViewHolder {
        val view= LayoutInflater.from(parent.context).inflate(R.layout.item,parent,false)
        return SearchViewHolder(view)
    }

    override fun onBindViewHolder(holder: SearchViewHolder, position: Int) {
        val elemento=datosSearch[position]
        holder.textoElemento.text=elemento
        holder.itemView.setOnClickListener {
            Toast.makeText(context,elemento, Toast.LENGTH_SHORT).show()
        }
    }

    override fun getItemCount(): Int {
        return  datosSearch.size
    }



}
