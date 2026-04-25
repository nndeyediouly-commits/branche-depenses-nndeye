package com.example.ourapp.ui;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.example.ourapp.R;
import com.example.ourapp.database.AppDatabase;
import com.example.ourapp.model.Depense;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.google.android.material.snackbar.Snackbar;
import java.util.Calendar;

public class DepenseFormFragment extends Fragment {

    private TextInputEditText etMontant;
    private TextInputLayout layoutMontant;
    private Spinner spinnerCategorie;
    private Button btnDate, btnEnregistrer;
    private Calendar calendar = Calendar.getInstance();

    // Catégories par défaut du CDC [cite: 52, 53]
    private String[] categories = {"Alimentation", "Transport", "Logement", "Sante", "Education", "Loisirs", "Habillement", "Autre"};

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_depense_form, container, false);

        // Initialisation
        etMontant = view.findViewById(R.id.etMontant);
        layoutMontant = view.findViewById(R.id.layoutMontant);
        spinnerCategorie = view.findViewById(R.id.spinnerCategorie);
        btnDate = view.findViewById(R.id.btnDate);
        btnEnregistrer = view.findViewById(R.id.btnEnregistrer);

        // Configurer le Spinner [cite: 101, 135]
        ArrayAdapter<String> adapter = new ArrayAdapter<>(getContext(), android.R.layout.simple_spinner_item, categories);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerCategorie.setAdapter(adapter);

        // Gestion de la date [cite: 100, 132]
        btnDate.setOnClickListener(v -> new DatePickerDialog(getContext(), (view1, year, month, day) -> {
            calendar.set(year, month, day);
            btnDate.setText(day + "/" + (month + 1) + "/" + year);
        }, calendar.get(Calendar.YEAR), calendar.get(Calendar.MONTH), calendar.get(Calendar.DAY_OF_MONTH)).show());

        btnEnregistrer.setOnClickListener(v -> enregistrerDepense());

        return view;
    }

    public void enregistrerDepense() {
        String montantStr = etMontant.getText().toString();

        // Règle 5.3.1 : Montant > 0 [cite: 123]
        if (montantStr.isEmpty() || Double.parseDouble(montantStr) <= 0) {
            layoutMontant.setError("Le montant doit être supérieur à 0");
            return;
        }

        // Règle 5.3.2 : Date non future [cite: 124]
        if (calendar.getTimeInMillis() > System.currentTimeMillis()) {
            Toast.makeText(getContext(), "La date ne peut pas être dans le futur", Toast.LENGTH_SHORT).show();
            return;
        }

        // Sauvegarde Room [cite: 109, 148]
        Depense depense = new Depense();
        depense.montant = Double.parseDouble(montantStr);
        depense.date = calendar.getTimeInMillis();
        depense.categorie_id = spinnerCategorie.getSelectedItemPosition();

        AppDatabase.getDatabase(getContext()).depenseDao().insertDepense(depense);

        // Confirmation [cite: 135]
        Snackbar.make(getView(), "Dépense enregistrée en FCFA", Snackbar.LENGTH_SHORT).show();
        etMontant.setText("");
        // ... après le Snackbar.show() ...

// Revenir à la liste des dépenses automatiquement
        getParentFragmentManager().beginTransaction()
                .replace(R.id.nav_host_fragment, new DepenseListFragment())
                .commit();
    }

}