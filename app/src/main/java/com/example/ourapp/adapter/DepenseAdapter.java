package com.example.ourapp.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.ourapp.R;
import com.example.ourapp.model.Depense;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class DepenseAdapter extends RecyclerView.Adapter<DepenseAdapter.DepenseViewHolder> {

    private List<Depense> depenseList;
    // Les catégories doivent être dans le même ordre que dans le formulaire
    private String[] categories = {"Alimentation", "Transport", "Logement", "Sante", "Education", "Loisirs", "Habillement", "Autre"};

    public DepenseAdapter(List<Depense> depenseList) {
        this.depenseList = depenseList;
    }

    @NonNull
    @Override
    public DepenseViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_depense, parent, false);
        return new DepenseViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull DepenseViewHolder holder, int position) {
        Depense depense = depenseList.get(position);

        // Affichage du montant en FCFA
        holder.tvMontant.setText(String.format("%.0f FCFA", depense.montant));

        // Récupération du nom de la catégorie via l'ID
        if (depense.categorie_id >= 0 && depense.categorie_id < categories.length) {
            holder.tvCategorie.setText(categories[depense.categorie_id]);
        } else {
            holder.tvCategorie.setText("Inconnue");
        }

        // Formatage de la date (long -> String)
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault());
        holder.tvDate.setText(sdf.format(new Date(depense.date)));
    }

    @Override
    public int getItemCount() {
        return depenseList.size();
    }

    public static class DepenseViewHolder extends RecyclerView.ViewHolder {
        TextView tvCategorie, tvDate, tvMontant;

        public DepenseViewHolder(@NonNull View itemView) {
            super(itemView);
            tvCategorie = itemView.findViewById(R.id.tvCategorie);
            tvDate = itemView.findViewById(R.id.tvDate);
            tvMontant = itemView.findViewById(R.id.tvMontant);
        }
    }
}