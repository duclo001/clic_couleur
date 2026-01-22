package com.example.projetgroupe5pourexamen

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import com.example.projetgroupe5pourexamen.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var squares: List<View>

    // On utilise une Map pour lier un carré à son état (activé ou non).
    private val squareStates = mutableMapOf<Int, Boolean>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // On initialise la liste des carrés en utilisant View Binding.
        squares = listOf(
            binding.square1,
            binding.square2,
            binding.square3,
            binding.square4
        )

        // On restaure l'état précédent s'il existe (ex: après une rotation).
        if (savedInstanceState != null) {
            val restoredStates = savedInstanceState.getBooleanArray("squareStates")
            restoredStates?.forEachIndexed { index, state ->
                squareStates[squares[index].id] = state
            }
        } else {
            // Au premier lancement, on initialise tous les carrés comme désactivés.
            squares.forEach { squareStates[it.id] = false }
        }

        updateSquareColors()

        // On crée un seul écouteur de clic (listener) pour être plus efficace.
        val clickListener = View.OnClickListener { view ->
            // On utilise 'when' pour trouver quel carré correspond au bouton cliqué.
            val squareToToggle = when (view.id) {
                R.id.button1 -> binding.square1
                R.id.button2 -> binding.square2
                R.id.button3 -> binding.square3
                R.id.button4 -> binding.square4
                else -> null
            }

            // Si un carré correspondant est trouvé, on inverse son état.
            squareToToggle?.let {
                val currentState = squareStates[it.id] ?: false
                squareStates[it.id] = !currentState
                updateSquareColors()
            }
        }

        // On assigne le même écouteur à chaque bouton.
        binding.button1.setOnClickListener(clickListener)
        binding.button2.setOnClickListener(clickListener)
        binding.button3.setOnClickListener(clickListener)
        binding.button4.setOnClickListener(clickListener)

        binding.toSecondActivityButton.setOnClickListener {
            val intent = Intent(this, SecondActivity::class.java)
            startActivity(intent)
        }
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        // On convertit notre Map en un simple tableau de booléens pour la sauvegarde.
        val statesToSave = squares.map { squareStates[it.id] ?: false }.toBooleanArray()
        outState.putBooleanArray("squareStates", statesToSave)
    }

    private fun updateSquareColors() {
        // On parcourt chaque carré pour mettre à jour sa couleur selon son état.
        squares.forEach { square ->
            val isActivated = squareStates[square.id] ?: false
            val color = if (isActivated) Color.BLUE else Color.GRAY
            square.setBackgroundColor(color)
        }
    }
}
