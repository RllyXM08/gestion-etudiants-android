package com.example.evaluationsommative02

import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.evaluationsommative02.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setSupportActionBar(binding.toolbar)

        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { view, insets ->
            val barresSysteme = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            view.setPadding(
                barresSysteme.left,
                barresSysteme.top,
                barresSysteme.right,
                barresSysteme.bottom
            )
            insets
        }

        binding.fab.setOnClickListener {
            obtenirFragment()?.ajouterEtudiant()
        }
    }

    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menuInflater.inflate(R.menu.menu_main, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.action_reinitialiser -> {
                obtenirFragment()?.reinitialiserListe()
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }

    private fun obtenirFragment(): FirstFragment? {
        return supportFragmentManager.findFragmentById(R.id.fragment_container) as? FirstFragment
    }
}
