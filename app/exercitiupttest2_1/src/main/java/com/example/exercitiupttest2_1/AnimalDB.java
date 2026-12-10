package com.example.exercitiupttest2_1;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName="animale")
public class AnimalDB {
    @PrimaryKey(autoGenerate = true) private int id;
    private String nume;
    private String specie;
    private int varsta;
    private boolean esteSalbatic;

    public AnimalDB(String nume, String specie, int varsta, boolean esteSalbatic) {
        this.nume = nume;
        this.specie = specie;
        this.varsta = varsta;
        this.esteSalbatic = esteSalbatic;
    }

    public String getNume() {
        return nume;
    }

    public int getId() {
        return id;
    }

    public String getSpecie() {
        return specie;
    }

    public int getVarsta() {
        return varsta;
    }

    public boolean isEsteSalbatic() {
        return esteSalbatic;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setNume(String nume) {
        this.nume = nume;
    }

    public void setSpecie(String specie) {
        this.specie = specie;
    }

    public void setVarsta(int varsta) {
        this.varsta = varsta;
    }

    public void setEsteSalbatic(boolean esteSalbatic) {
        this.esteSalbatic = esteSalbatic;
    }

    @Override
    public String toString() {
        return "AnimalDB{" +
                "id=" + id +
                ", nume='" + nume + '\'' +
                ", specie='" + specie + '\'' +
                ", varsta=" + varsta +
                ", esteSalbatic=" + esteSalbatic +
                '}';
    }
}
