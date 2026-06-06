package com.example.viewmodellivedatademoenrichi

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.widget.addTextChangedListener
import com.example.viewmodellivedatademoenrichi.databinding.ActivityMainBinding

/**
 * MainActivity implémentant le pattern MVVM de manière moderne.
 * Elle démontre la survie des données à la rotation via ViewModel
 * et la réactivité de l'UI via LiveData.
 */
class MainActivity : AppCompatActivity() {

    // Utilisation de ViewBinding pour éviter les findViewById
    private lateinit var binding: ActivityMainBinding

    // Injection du ViewModel avec le délégué 'by viewModels()'
    // Ce ViewModel survit aux changements de configuration (rotation).
    private val viewModel: CounterViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // Initialisation du ViewBinding
        binding = ActivityMainBinding.inflate(layoutInflater)
        enableEdgeToEdge()
        setContentView(binding.root)

        // Gestion des bordures (Edge-to-Edge) pour un design moderne
        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        setupObservers()
        setupListeners()
    }

    /**
     * S'abonne aux flux de données (LiveData) du ViewModel.
     * L'UI se met à jour automatiquement quand la donnée change.
     */
    private fun setupObservers() {
        // 1. Observation du compteur
        viewModel.count.observe(this) { count ->
            binding.tvCount.text = count.toString()
        }

        // 2. Observation du texte manuel (Remplace le Hello World statique)
        viewModel.manualText.observe(this) { text ->
            binding.tvManualMessage.text = text
        }
    }

    /**
     * Configure les interactions utilisateur.
     */
    private fun setupListeners() {
        // Actions sur le compteur
        binding.btnIncrement.setOnClickListener { viewModel.increment() }
        binding.btnDecrement.setOnClickListener { viewModel.decrement() }
        binding.btnReset.setOnClickListener { viewModel.reset() }

        // Saisie manuelle : on met à jour le ViewModel à chaque frappe
        binding.etManualInput.addTextChangedListener { text ->
            viewModel.updateManualText(text.toString())
        }
    }
}
