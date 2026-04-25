package com.example.ourapp.model;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "depenses")
public class Depense {
    @PrimaryKey(autoGenerate = true)
    public int id;

    public double montant;
    public long date; // Stocké en timestamp pour faciliter le tri et les calculs
    public String description;
    public int categorie_id;
}