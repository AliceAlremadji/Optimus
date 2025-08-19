package com.example.optimus

import BoutiqueAdapter
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MenuActivity : AppCompatActivity() {

    private lateinit var boutiqueAdapter: BoutiqueAdapter
    private lateinit var boutiqueList: MutableList<Boutique>
    private lateinit var recyclerViewBoutiques: RecyclerView
    private lateinit var recyclerViewCategories: RecyclerView
    private lateinit var etSearch: EditText

    private val categories = listOf("Tous", "Restaurants", "Pharmacies", "Salles de gym", "Hôtels")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.menu)

        // Récupérer si l'utilisateur est admin
        val isAdmin = intent.getBooleanExtra("isAdmin", false)

        // Références aux vues
        etSearch = findViewById(R.id.etSearch)
        recyclerViewBoutiques = findViewById(R.id.recyclerViewBoutiques)
        recyclerViewCategories = findViewById(R.id.recyclerViewCategories)

        // Liste des boutiques
        boutiqueList = mutableListOf(
            // Restaurants
            Boutique("Bantu", R.drawable.bantu, true, "Restaurants", "Libreville, Quartier Louis", "+241 01 23 45 67"),
            Boutique("KFC", R.drawable.kfc, false, "Restaurants", "Libreville, Quartier Glass", "+241 06 78 90 12"),
            Boutique("L'EMIR", R.drawable.emir, true, "Restaurants", "Libreville, Quartier Sotega", "+241 05 34 56 78"),

            // Pharmacies
            Boutique("Pharmacie Centrale", R.drawable.pharmaciec, true, "Pharmacies", "Libreville, Quartier Adoul", "+241 02 34 56 78"),
            Boutique("Pharmacie Les Manguiers", R.drawable.pharmaciem, false, "Pharmacies", "Libreville, Quartier Louis", "+241 03 45 67 89"),
            Boutique("Pharmacie Sainte-Marie", R.drawable.pharmacies, true, "Pharmacies", "Libreville, Quartier Sotega", "+241 04 56 78 90"),

            // Salles de gym
            Boutique("Fitness Plus", R.drawable.gym1, false, "Salles de gym", "Libreville, Quartier Louis", "+241 05 67 89 01"),
            Boutique("Body Club Libreville", R.drawable.gym2, true, "Salles de gym", "Libreville, Quartier Glass", "+241 06 78 90 23"),
            Boutique("Gym Energy Libreville", R.drawable.gym3, true, "Salles de gym", "Libreville, Quartier Sotega", "+241 07 89 01 34"),

            // Hôtels
            Boutique("Hôtel Radisson Blu", R.drawable.hotel, true, "Hôtels", "Libreville, Quartier Louis", "+241 01 23 45 67"),
            Boutique("Hôtel Méridien", R.drawable.hotel2, true, "Hôtels", "Libreville, Quartier Glass", "+241 02 34 56 78"),
            Boutique("Hôtel Olako", R.drawable.hotel3, false, "Hôtels", "Libreville, Quartier Sotega", "+241 03 45 67 89")
        )

        // Adapter pour les boutiques avec info admin
        boutiqueAdapter = BoutiqueAdapter(boutiqueList, isAdmin)
        recyclerViewBoutiques.layoutManager = LinearLayoutManager(this)
        recyclerViewBoutiques.adapter = boutiqueAdapter

        // Adapter pour les catégories (horizontal)
        val categorieAdapter = CategorieAdapter(categories) { categorie ->
            filterByCategory(categorie, isAdmin)
        }
        recyclerViewCategories.layoutManager = LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        recyclerViewCategories.adapter = categorieAdapter

        // Recherche en temps réel
        etSearch.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                boutiqueAdapter.filter.filter(s)
            }

            override fun afterTextChanged(s: Editable?) {}
        })

        // Affiche tout au début
        filterByCategory("Tous", isAdmin)
    }

    // Fonction pour filtrer par catégorie
    private fun filterByCategory(category: String, isAdmin: Boolean) {
        val filteredList = if (category == "Tous") {
            boutiqueList
        } else {
            boutiqueList.filter { it.categorie == category }.toMutableList()
        }
        boutiqueAdapter = BoutiqueAdapter(filteredList, isAdmin)
        recyclerViewBoutiques.adapter = boutiqueAdapter
    }
}
