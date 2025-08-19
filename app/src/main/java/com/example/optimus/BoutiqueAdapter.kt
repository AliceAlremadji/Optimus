import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.Filter
import android.widget.Filterable
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.optimus.Boutique
import com.example.optimus.BoutiqueDetailsActivity
import com.example.optimus.R

class BoutiqueAdapter(
    private var boutiqueList: MutableList<Boutique>,
    private val isAdmin: Boolean // permet de savoir si l'utilisateur est admin
) : RecyclerView.Adapter<BoutiqueAdapter.BoutiqueViewHolder>(), Filterable {

    private var boutiqueListFull: List<Boutique> = ArrayList(boutiqueList)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BoutiqueViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_boutique, parent, false)
        return BoutiqueViewHolder(view)
    }

    override fun onBindViewHolder(holder: BoutiqueViewHolder, position: Int) {
        val boutique = boutiqueList[position] // val est correct car on ne réassigne pas la variable

        holder.nom.text = boutique.nom
        holder.image.setImageResource(boutique.imageResId)
        holder.etat.setImageResource(if (boutique.ouvert) R.drawable.green_dot else R.drawable.red_dot)

        // Affiche le bouton uniquement pour les admins
        holder.toggleButton.visibility = if (isAdmin) View.VISIBLE else View.GONE
        holder.toggleButton.text = if (boutique.ouvert) "Fermer" else "Ouvrir"
        holder.toggleButton.setOnClickListener {
            boutique.ouvert = !boutique.ouvert
            notifyItemChanged(position) // Met à jour la vue
        }

        // Clic sur un item pour ouvrir les détails
        holder.itemView.setOnClickListener {
            val context = holder.itemView.context
            val intent = Intent(context, BoutiqueDetailsActivity::class.java)
            intent.putExtra("nom", boutique.nom)
            intent.putExtra("imageResId", boutique.imageResId)
            intent.putExtra("ouvert", boutique.ouvert)
            intent.putExtra("localisation", boutique.localisation)
            intent.putExtra("telephone", boutique.telephone)
            context.startActivity(intent)
        }
    }

    override fun getItemCount(): Int = boutiqueList.size

    class BoutiqueViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val image: ImageView = itemView.findViewById(R.id.imgBoutique)
        val etat: ImageView = itemView.findViewById(R.id.imgEtat)
        val nom: TextView = itemView.findViewById(R.id.tvNomBoutique)
        val toggleButton: Button = itemView.findViewById(R.id.btnToggleEtat) // bouton ajouter dans le layout
    }

    override fun getFilter(): Filter {
        return object : Filter() {
            override fun performFiltering(constraint: CharSequence?): FilterResults {
                val filteredList = mutableListOf<Boutique>()

                if (constraint.isNullOrEmpty()) {
                    filteredList.addAll(boutiqueListFull)
                } else {
                    val filterPattern = constraint.toString().lowercase().trim()
                    for (item in boutiqueListFull) {
                        if (item.nom.lowercase().contains(filterPattern)) {
                            filteredList.add(item)
                        }
                    }
                }

                return FilterResults().apply { values = filteredList }
            }

            @Suppress("UNCHECKED_CAST")
            override fun publishResults(constraint: CharSequence?, results: FilterResults?) {
                boutiqueList.clear()
                boutiqueList.addAll(results?.values as List<Boutique>)
                notifyDataSetChanged()
            }
        }
    }
}
