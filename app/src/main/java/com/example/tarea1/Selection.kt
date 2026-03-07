package com.example.tarea1

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.CheckBox
import android.widget.RadioGroup
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.google.android.material.switchmaterial.SwitchMaterial

class SelectionFragment : Fragment(R.layout.fragment_selection) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // 1. Enlazar las vistas
        val cbEcology = view.findViewById<CheckBox>(R.id.cb_ecology)
        val cbAxolotls = view.findViewById<CheckBox>(R.id.cb_axolotls)
        val rgAxolotlType = view.findViewById<RadioGroup>(R.id.rg_axolotl_type)
        val swNotifications = view.findViewById<SwitchMaterial>(R.id.sw_notifications)

        val btnConfirm = view.findViewById<Button>(R.id.btn_confirm_selection)
        val tvResult = view.findViewById<TextView>(R.id.tv_selection_result)

        // 2. Lógica al presionar el botón
        btnConfirm.setOnClickListener {
            // Leer CheckBoxes
            val wantsEcology = if (cbEcology.isChecked) "Ecología " else ""
            val wantsAxolotls = if (cbAxolotls.isChecked) "Ajolotes" else ""
            val topics = "$wantsEcology $wantsAxolotls".trim()
            val finalTopics = if (topics.isNotEmpty()) topics else "Ninguno"

            // Leer RadioGroup
            val selectedAxolotl = when (rgAxolotlType.checkedRadioButtonId) {
                R.id.rb_leucistic -> "Leucístico"
                R.id.rb_wild -> "Silvestre"
                else -> "No seleccionado"
            }

            // Leer Switch
            val notifications = if (swNotifications.isChecked) "Activadas" else "Desactivadas"

            // Construir el texto final
            val resultText = """
                Temas: $finalTopics
                Favorito: $selectedAxolotl
                Notificaciones: $notifications
            """.trimIndent()

            // Mostrar en el TextView y en un Toast
            tvResult.text = resultText
            Toast.makeText(requireContext(), "Preferencias guardadas", Toast.LENGTH_SHORT).show()
        }
    }
}