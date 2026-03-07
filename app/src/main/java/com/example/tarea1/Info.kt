package com.example.tarea1
import android.widget.ProgressBar
import android.os.Bundle
import android.view.View
import android.widget.SeekBar
import android.widget.TextView
import androidx.fragment.app.Fragment

class InfoFragment : Fragment(R.layout.fragment_info) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // 1. Enlazar las vistas
        val progressBar = view.findViewById<ProgressBar>(R.id.progress_horizontal)
        val seekBar = view.findViewById<SeekBar>(R.id.seek_bar_control)
        val tvProgressText = view.findViewById<TextView>(R.id.tv_progress_text)

        // 2. Escuchar los cambios en la barra deslizable (SeekBar)
        seekBar.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {

            override fun onProgressChanged(seekBar: SeekBar?, progress: Int, fromUser: Boolean) {
                // Actualizar la barra de progreso
                progressBar.progress = progress

                // Actualizar el texto con el porcentaje
                tvProgressText.text = "Progreso de la tarea: $progress%"
            }

            // Estos métodos son obligatorios por la interfaz, pero los dejamos vacíos
            override fun onStartTrackingTouch(seekBar: SeekBar?) {}
            override fun onStopTrackingTouch(seekBar: SeekBar?) {}
        })
    }
}