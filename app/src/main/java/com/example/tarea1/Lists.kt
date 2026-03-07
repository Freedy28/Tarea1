package com.example.tarea1

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class ListsFragment : Fragment(R.layout.fragment_lists) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // 1. Encontrar el RecyclerView
        val recyclerView = view.findViewById<RecyclerView>(R.id.recycler_view)

        // 2. Crear nuestros datos de prueba
        val temasDeEstudio = listOf(
            "Direccionamiento IPv4",
            "Cálculo de Subnetting",
            "Máscaras Wildcard",
            "Configuración de Routers (GNS3)",
            "Criptografía Clásica",
            "Criptografía Moderna",
            "Patrón de Diseño Composite",
            "Implementación de Transpiladores",
            "Modelado con 3ds Max",
            "Materiales y Renderizado",
            "Desarrollo Android (UI)",
            "Lenguaje C#"
        )

        // 3. Configurar el Adapter
        val adapter = SimpleListAdapter(temasDeEstudio)
        recyclerView.adapter = adapter

        // 4. Decirle al RecyclerView cómo acomodar los elementos (en una lista vertical)
        recyclerView.layoutManager = LinearLayoutManager(requireContext())
    }
}