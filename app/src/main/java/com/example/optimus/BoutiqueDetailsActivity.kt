package com.example.optimus

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class BoutiqueDetailsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_boutique_details)

        // Récupération des données de la boutique
        val nom = intent.getStringExtra("nom")
        val imageResId = intent.getIntExtra("imageResId", R.drawable.ic_launcher_foreground)
        val ouvert = intent.getBooleanExtra("ouvert", true)
        val localisation = intent.getStringExtra("localisation")
        val telephone = intent.getStringExtra("telephone")

        // Références aux vues
        val tvNom = findViewById<TextView>(R.id.tvNom)
        val tvOuvert = findViewById<TextView>(R.id.tvOuvert)
        val tvLocalisation = findViewById<TextView>(R.id.tvLocalisation)
        val tvTelephone = findViewById<TextView>(R.id.tvTelephone)
        val ivImage = findViewById<ImageView>(R.id.ivImage)

        // Affichage des informations
        tvNom.text = nom
        tvOuvert.text = if (ouvert) "Ouvert" else "Fermé"
        tvLocalisation.text = "Adresse: $localisation"
        tvTelephone.text = "Téléphone: $telephone"
        ivImage.setImageResource(imageResId)
    }
}
