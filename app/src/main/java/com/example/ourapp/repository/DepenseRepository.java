 package com.example.ourapp.repository;

import android.content.Context;
import com.example.ourapp.database.AppDatabase;
import com.example.ourapp.database.DepenseDao;
import com.example.ourapp.model.Depense;
import java.util.List;

    public class DepenseRepository {

        private final DepenseDao depenseDao;

        public DepenseRepository(Context context) {
            AppDatabase db = AppDatabase.getDatabase(context);
            this.depenseDao = db.depenseDao();
        }

        // Centralise l'insertion
        public void insert(Depense depense) {
            depenseDao.insertDepense(depense);
        }

        // Centralise la récupération de la liste triée
        public List<Depense> getAllDepenses() {
            return depenseDao.getAllDepenses();
        }

        // Centralise le calcul du total pour le dashboard
        public double getTotalDepensesParMois(long debut, long fin) {
            return depenseDao.getTotalDepensesParMois(debut, fin);
        }
    }

