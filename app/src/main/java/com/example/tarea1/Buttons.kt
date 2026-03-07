package com.example.tarea1

import android.os.Bundle
import android.view.View
import android.widget.ImageButton
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.google.android.material.button.MaterialButton
import com.google.android.material.floatingactionbutton.FloatingActionButton

class ButtonsFragment : Fragment(R.layout.fragment_buttons) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // 1. Enlazar las vistas del XML con variables en Kotlin
        val btnPrimary = view.findViewById<MaterialButton>(R.id.btn_primary)
        val btnOutlined = view.findViewById<MaterialButton>(R.id.btn_outlined)
        val btnIcon = view.findViewById<ImageButton>(R.id.btn_icon)
        val fabDemo = view.findViewById<FloatingActionButton>(R.id.fab_demo)

        val tvResult = view.findViewById<TextView>(R.id.tv_action_result)

        // 2. Asignar los eventos de clic a cada botón
        btnPrimary.setOnClickListener {
            tvResult.text = "Acción Principal"
        }

        btnOutlined.setOnClickListener {
            tvResult.text = "Acción Secundaria (Borde)"
        }

        btnIcon.setOnClickListener {
            tvResult.text = "Botón de Icono"
        }

        fabDemo.setOnClickListener {
            tvResult.text = "Botón Flotante (FAB)"
            // También mostramos un Toast como pediste en las instrucciones iniciales
            Toast.makeText(requireContext(), "¡Has tocado el FAB!", Toast.LENGTH_SHORT).show()
        }
    }
}