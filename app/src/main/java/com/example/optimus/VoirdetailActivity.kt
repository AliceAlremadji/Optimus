package com.example.monapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.optimus.DetailsActivity
import com.example.optimus.R

class VoirDetailActivity : AppCompatActivity() {

    private lateinit var textNom: TextView
    private lateinit var textEtat: TextView
    private lateinit var textEmail: TextView
    private lateinit var textQuartier: TextView
    private lateinit var textVille: TextView
    private lateinit var btnRetour: Button
    private lateinit var btnModifier: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_voirdetail)

        // Liaison des vues
        textNom = findViewById(R.id.textNom)
        textEtat = findViewById(R.id.textEtat)

        textQuartier = findViewById(R.id.textQuartier)
        textVille = findViewById(R.id.textVille)
        btnRetour = findViewById(R.id.btnRetour)
        btnModifier = findViewById(R.id.btnModifier)

        // Récupération des données envoyées depuis DetailsActivity
        val intent = intent
        textNom.text = intent.getStringExtra("nom")
        textEtat.text = intent.getStringExtra("etat")
        textEmail.text = intent.getStringExtra("email")
        textQuartier.text = intent.getStringExtra("quartier")
        textVille.text = intent.getStringExtra("ville")

        // Bouton Retour → revient à DetailsActivity
        btnRetour.setOnClickListener {
            finish()
        }

        // Bouton Modifier → retourne vers DetailsActivity avec les infos actuelles
        btnModifier.setOnClickListener {
            val i = Intent(this, DetailsActivity::class.java)
            i.putExtra("nom", textNom.text.toString())
            i.putExtra("etat", textEtat.text.toString())
            i.putExtra("email", textEmail.text.toString())
            i.putExtra("quartier", textQuartier.text.toString())
            i.putExtra("ville", textVille.text.toString())
            startActivity(i)
        }
    }
}
