package com.example.evaluationsommative02

import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.appbar.MaterialToolbar

class DetailsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_details)

        val racine = findViewById<View>(R.id.racine_details)
        ViewCompat.setOnApplyWindowInsetsListener(racine) { view, insets ->
            val barresSysteme = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            view.setPadding(
                barresSysteme.left,
                barresSysteme.top,
                barresSysteme.right,
                barresSysteme.bottom
            )
            insets
        }

        val barre = findViewById<MaterialToolbar>(R.id.toolbar_details)
        setSupportActionBar(barre)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        val nom = intent.getStringExtra(EXTRA_NOM_ETUDIANT)
            ?: getString(R.string.nom_indisponible)
        findViewById<TextView>(R.id.nom_selectionne).text = nom
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }

    companion object {
        const val EXTRA_NOM_ETUDIANT = "nom_etudiant_selectionne"
    }
}
