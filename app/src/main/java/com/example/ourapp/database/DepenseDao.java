package com.example.ourapp.database;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.example.ourapp.model.Depense;

import java.util.List;

@Dao
public interface DepenseDao {

    // Ajouter une nouvelle dépense
    @Insert
    void insertDepense(Depense depense);

    // Mettre à jour une dépense existante
    @Update
    void updateDepense(Depense depense);

    // Supprimer une dépense
    @Delete
    void deleteDepense(Depense depense);

    // Récupérer toutes les dépenses triées par date (la plus récente en premier)
    @Query("SELECT * FROM depenses ORDER BY date DESC")
    List<Depense> getAllDepenses();

    // Calculer le montant total de toutes les dépenses enregistrées
    @Query("SELECT SUM(montant) FROM depenses")
    double getTotalGlobalDepenses();

    // Récupérer les dépenses d'un mois spécifique (utile pour le Dashboard)
    @Query("SELECT * FROM depenses WHERE date BETWEEN :debut AND :fin ORDER BY date DESC")
    double getTotalDepensesParMois(long debut, long fin);

    // Calculer le total par catégorie (pour les graphiques ou plafonds)
    @Query("SELECT SUM(montant) FROM depenses WHERE categorie_id = :catId AND date BETWEEN :debut AND :fin")
    double getTotalParCategorie(int catId, long debut, long fin);
}