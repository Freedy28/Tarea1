package com.example.tarea1

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.fragment.app.Fragment

class TextFieldsFragment : Fragment(R.layout.fragment_text_field) {

    // onViewCreated es el mejor lugar para buscar vistas y asignar clicks
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // 1. Referenciar los elementos interactivos usando view.findViewById
        val inputDemo = view.findViewById<EditText>(R.id.et_interactive)
        val btnAction = view.findViewById<Button>(R.id.btn_show_text)
        val txtMirror = view.findViewById<TextView>(R.id.tv_mirror)

        // 2. Configurar la interacción
        btnAction.setOnClickListener {
            // Obtenemos el texto introducido
            val textToDisplay = inputDemo.text.toString()

            if (textToDisplay.isEmpty()) {
                txtMirror.text = "¡No escribiste nada!"
            } else {
                // Actualizamos el TextView de "espejo"
                txtMirror.text = "Escribiste: $textToDisplay"
            }
        }
    }
}