package com.example.tarea1

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView

// El Adapter recibe una lista de textos (Strings)
class SimpleListAdapter(private val items: List<String>) :
    RecyclerView.Adapter<SimpleListAdapter.ViewHolder>() {

    // Esta clase interna enlaza los elementos visuales de tu item_lista_azul.xml
    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val textView: TextView = view.findViewById(R.id.tv_item_title)
    }

    // 1. Infla (crea) el diseño visual de la fila
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.items_list, parent, false)
        return ViewHolder(view)
    }

    // 2. Le dice al RecyclerView cuántos elementos hay en total
    override fun getItemCount(): Int {
        return items.size
    }

    // 3. Pone los datos de la lista en la vista correspondiente
    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = items[position]
        holder.textView.text = item

        // Hacemos que cada fila sea clickeable
        holder.itemView.setOnClickListener {
            Toast.makeText(holder.itemView.context, "Seleccionaste: $item", Toast.LENGTH_SHORT).show()
        }
    }
}