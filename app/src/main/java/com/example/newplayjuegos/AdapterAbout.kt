package com.example.newplayjuegos
import android.content.Context
import android.view.LayoutInflater
import androidx.appcompat.view.menu.MenuView.ItemView
import androidx.recyclerview.widget.RecyclerView
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import kotlin.coroutines.CoroutineContext

public class AdapterAbout(private val pojoList: List<POJO>, private val context: Context) : RecyclerView.Adapter<AdapterAbout.aboutViewHolder>() {
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): aboutViewHolder {
        val view= LayoutInflater.from(parent.context).inflate(R.layout.itemabout,parent,false)
        return aboutViewHolder(view)
    }

    override fun onBindViewHolder(holder: aboutViewHolder, position: Int) {
        val item= pojoList[position]
        holder.textoAbout.text=item.nombre
        holder.año.text=item.año.toString()
        holder.imgAbout.setImageResource(item.imagen)
        holder.itemView.setOnClickListener {
            Toast.makeText(context,item.nombre, Toast.LENGTH_SHORT).show()
       }

    }

    override fun getItemCount(): Int {
       return pojoList.size
    }

    class aboutViewHolder(itemView : View): RecyclerView.ViewHolder(itemView){
    val textoAbout : TextView=  itemView.findViewById<TextView>(R.id.textAbout)
    val año : TextView = itemView.findViewById<TextView>(R.id.textViewAboutAño)
    val imgAbout: ImageView= itemView.findViewById<ImageView>(R.id.imageAbout)
    }

}