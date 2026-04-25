package com.example.ourapp.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation; // Ajout important
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.ourapp.R;
import com.example.ourapp.adapter.DepenseAdapter;
import com.example.ourapp.database.AppDatabase;
import com.example.ourapp.model.Depense;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.List;
import com.example.ourapp.repository.DepenseRepository;



public class DepenseListFragment extends Fragment {

    private RecyclerView rvDepenses;
    private TextView tvTotalDepenses;
    private DepenseAdapter adapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_depense_list, container, false);

        tvTotalDepenses = view.findViewById(R.id.tvTotalDepenses);
        rvDepenses = view.findViewById(R.id.rvDepenses);
        rvDepenses.setLayoutManager(new LinearLayoutManager(getContext()));

        FloatingActionButton fab = view.findViewById(R.id.fabAddDepense);

        // Utilisation du Navigation Component pour aller au formulaire
        fab.setOnClickListener(v -> {
            Navigation.findNavController(v).navigate(R.id.action_list_to_form);
        });

        chargerDonnees();

        return view;
    }

    private void chargerDonnees() {
        new Thread(() -> {
            // Récupération triée par date décroissante via le DAO
            DepenseRepository repo = new DepenseRepository(getContext());
            List<Depense> liste = repo.getAllDepenses();

            double total = 0;
            for (Depense d : liste) {
                total += d.montant;
            }

            final double totalFinal = total;

            if (getActivity() != null) {
                getActivity().runOnUiThread(() -> {
                    // Affichage conforme au CDC (FCFA)
                    tvTotalDepenses.setText(String.format("%.0f FCFA", totalFinal));
                    adapter = new DepenseAdapter(liste);
                    rvDepenses.setAdapter(adapter);
                });
            }
        }).start();
    }
}