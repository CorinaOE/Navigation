package com.example.navigation

import android.os.Bundle
import android.util.Log
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.setupWithNavController
import com.example.navigation.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private val TAG = "MainActivity"
    private var _binding: ActivityMainBinding? = null
    private val binding get() = _binding!!

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Inflar binding de forma segura
        _binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        try {
            val fragment = supportFragmentManager.findFragmentById(R.id.nav_host_fragment)
            if (fragment == null) {
                Log.e(TAG, "NavHostFragment no encontrado: revisa que activity_main.xml tenga fragment con id @id/nav_host_fragment")
                return
            }

            val navHostFragment = fragment as? NavHostFragment
            if (navHostFragment == null) {
                Log.e(TAG, "El fragment encontrado no es NavHostFragment (cast falló). Clase: ${fragment::class.java.name}")
                return
            }

            val navController = navHostFragment.navController
            binding.bottomNav.setupWithNavController(navController)
        } catch (e: Exception) {
            Log.e(TAG, "Error inicializando NavController: ${e.message}", e)
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        _binding = null
    }
}

