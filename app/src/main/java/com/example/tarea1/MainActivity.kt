package com.example.tarea1

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.material3.TextField
import androidx.fragment.app.Fragment
import com.google.android.material.bottomnavigation.BottomNavigationView

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Buscamos la barra de navegación en nuestro diseño (XML)
        val bottomNavigation = findViewById<BottomNavigationView>(R.id.bottom_navigation)

        // 1. Cargar el primer fragmento por defecto al abrir la app
        if (savedInstanceState == null) {
            replaceFragment(TextFieldsFragment())
        }

        // 2. Configurar qué pasa cuando tocamos un botón del menú
        bottomNavigation.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_textfields -> {
                    replaceFragment(TextFieldsFragment())
                    true
                }
                R.id.nav_buttons -> {
                    replaceFragment(ButtonsFragment())
                    true
                }
                R.id.nav_selection -> {
                    replaceFragment(SelectionFragment())
                    true
                }
                R.id.nav_lists -> {
                    replaceFragment(ListsFragment())
                    true
                }
                R.id.nav_info -> {
                    replaceFragment(InfoFragment())
                    true
                }
                else -> false
            }
        }
    }

    // 3. Función auxiliar para hacer el cambio de pantalla (Fragment)
    private fun replaceFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, fragment)
            .commit()
    }
}