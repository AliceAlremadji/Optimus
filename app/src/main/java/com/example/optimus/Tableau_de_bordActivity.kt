package com.example.optimus

import BoutiqueAdapter
import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import android.widget.Button

class Tableau_de_bordActivity : AppCompatActivity() {

    private lateinit var boutiqueAdapter: BoutiqueAdapter
    private lateinit var recyclerView: RecyclerView
    private lateinit var profileName: TextView
    private lateinit var profileIcon: ImageView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_tableau_de_bord)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Récupérer le nom de l'utilisateur connecté (exemple)
        val userName = intent.getStringExtra("userName") ?: "Utilisateur"
        profileName = findViewById(R.id.profileName)
        profileIcon = findViewById(R.id.profileIcon)
        profileName.text = userName
        profileIcon.setImageResource(R.drawable.user) // icône utilisateur

        // RecyclerView boutiques
        recyclerView = findViewById(R.id.recyclerViewBoutiques)

        val boutiqueList = mutableListOf(
            // Restaurants
            Boutique("Bantu", R.drawable.bantu, true, "Restaurants", "Quartier Louis", "+241 01 23 45 67"),
            Boutique("KFC", R.drawable.kfc, false, "Restaurants", "Quartier Glass", "+241 06 78 90 12"),
            Boutique("L'EMIR", R.drawable.emir, true, "Restaurants", "Quartier Sotega", "+241 05 34 56 78"),

            // Pharmacies
            Boutique("Pharmacie Centrale", R.drawable.pharmaciec, true, "Pharmacies", "Quartier Adoul", "+241 02 34 56 78"),
            Boutique("Pharmacie Les Manguiers", R.drawable.pharmaciem, false, "Pharmacies", "Quartier Louis", "+241 03 45 67 89"),
            Boutique("Pharmacie Sainte-Marie", R.drawable.pharmacies, true, "Pharmacies", "Quartier Sotega", "+241 04 56 78 90"),

            // Salles de gym
            Boutique("Fitness Plus", R.drawable.gym1, false, "Salles de gym", "Quartier Louis", "+241 05 67 89 01"),
            Boutique("Body Club Libreville", R.drawable.gym2, true, "Salles de gym", "Quartier Glass", "+241 06 78 90 23"),
            Boutique("Gym Energy Libreville", R.drawable.gym3, true, "Salles de gym", "Quartier Sotega", "+241 07 89 01 34"),

            // Hôtels
            Boutique("Hôtel Radisson Blu", R.drawable.hotel, true, "Hôtels", "Quartier Louis", "+241 01 23 45 67"),
            Boutique("Hôtel Méridien", R.drawable.hotel2, true, "Hôtels", "Quartier Glass", "+241 02 34 56 78"),
            Boutique("Hôtel Olako", R.drawable.hotel3, false, "Hôtels", "Quartier Sotega", "+241 03 45 67 89")
        )
        val isAdmin = intent.getBooleanExtra("isAdmin", false)

        // Initialiser l'adapter
        boutiqueAdapter = BoutiqueAdapter(boutiqueList, isAdmin)
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = boutiqueAdapter



        // Bouton ajouter
        val btnAjouter: Button = findViewById(R.id.btnAjouter)
        btnAjouter.setOnClickListener {
            val intent = Intent(this, DetailsActivity::class.java)
            startActivity(intent)
        }
    }
}
