package com.example.evaluationsommative02

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.ArrayAdapter
import android.widget.ListView
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.google.android.material.snackbar.Snackbar
import java.util.Collections

class FirstFragment : Fragment(R.layout.fragment_first) {

    private val etudiantsRestants = arrayListOf<String>()
    private val etudiantsAffiches = arrayListOf<String>()
    private lateinit var adaptateur: ArrayAdapter<String>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val affichesSauvegardes = savedInstanceState?.getStringArrayList(CLE_AFFICHES)
        val restantsSauvegardes = savedInstanceState?.getStringArrayList(CLE_RESTANTS)

        if (affichesSauvegardes != null && restantsSauvegardes != null) {
            etudiantsAffiches.addAll(affichesSauvegardes)
            etudiantsRestants.addAll(restantsSauvegardes)
        } else {
            remplirListeInitiale()
        }
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val liste = view.findViewById<ListView>(R.id.liste_etudiants)
        adaptateur = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_list_item_1,
            etudiantsAffiches
        )
        liste.adapter = adaptateur

        liste.setOnItemClickListener { _, _, position, _ ->
            val nom = etudiantsAffiches.removeAt(position)
            adaptateur.notifyDataSetChanged()
            Toast.makeText(
                requireContext(),
                getString(R.string.message_suppression, nom),
                Toast.LENGTH_SHORT
            ).show()
        }

        liste.setOnItemLongClickListener { _, _, position, _ ->
            val nom = etudiantsAffiches[position]
            val intention = Intent(requireContext(), DetailsActivity::class.java)
            intention.putExtra(DetailsActivity.EXTRA_NOM_ETUDIANT, nom)
            startActivity(intention)
            true
        }
    }

    fun ajouterEtudiant() {
        if (etudiantsRestants.isEmpty()) {
            Snackbar.make(requireView(), R.string.message_liste_complete, Snackbar.LENGTH_SHORT)
                .setAnchorView(R.id.fab)
                .show()
            return
        }

        val nom = etudiantsRestants.removeAt(0)
        etudiantsAffiches.add(nom)
        adaptateur.notifyDataSetChanged()

        Snackbar.make(
            requireView(),
            getString(R.string.message_ajout, nom),
            Snackbar.LENGTH_SHORT
        ).setAnchorView(R.id.fab).show()
    }

    fun reinitialiserListe() {
        etudiantsAffiches.clear()
        remplirListeInitiale()
        adaptateur.notifyDataSetChanged()
    }

    override fun onSaveInstanceState(outState: Bundle) {
        outState.putStringArrayList(CLE_AFFICHES, ArrayList(etudiantsAffiches))
        outState.putStringArrayList(CLE_RESTANTS, ArrayList(etudiantsRestants))
        super.onSaveInstanceState(outState)
    }

    private fun remplirListeInitiale() {
        etudiantsRestants.clear()
        for (numero in 1..20) {
            etudiantsRestants.add("nom$numero")
        }
        Collections.shuffle(etudiantsRestants)
    }

    companion object {
        private const val CLE_AFFICHES = "liste_affiches"
        private const val CLE_RESTANTS = "liste_restants"
    }
}
