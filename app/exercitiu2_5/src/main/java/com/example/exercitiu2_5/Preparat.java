package com.example.exercitiu2_5;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName="preparate")
public class Preparat {
    @PrimaryKey(autoGenerate = true)
    private int id;
    private String nume;
    private String categorie;
    private double pret;
    private boolean vegetarian;
    private String link;
    private int calorii;

    public Preparat(String nume, String categorie, double pret, boolean vegetarian, String link, int calorii) {
        this.nume = nume;
        this.categorie = categorie;
        this.pret = pret;
        this.vegetarian = vegetarian;
        this.link = link;
        this.calorii = calorii;
    }

    @Override
    public String toString() {
        return "Preparat{" +
                "id=" + id +
                ", nume='" + nume + '\'' +
                ", categorie='" + categorie + '\'' +
                ", pret=" + pret +
                ", vegetarian=" + vegetarian +
                ", link='" + link + '\'' +
                ", calorii=" + calorii +
                '}';
    }

    public void setNume(String nume) {
        this.nume = nume;
    }

    public void setCategorie(String categorie) {
        this.categorie = categorie;
    }

    public void setPret(double pret) {
        this.pret = pret;
    }

    public void setVegetarian(boolean vegetarian) {
        this.vegetarian = vegetarian;
    }

    public void setLink(String link) {
        this.link = link;
    }

    public void setCalorii(int calorii) {
        this.calorii = calorii;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public String getNume() {
        return nume;
    }

    public String getCategorie() {
        return categorie;
    }

    public double getPret() {
        return pret;
    }

    public boolean isVegetarian() {
        return vegetarian;
    }

    public String getLink() {
        return link;
    }

    public int getCalorii() {
        return calorii;
    }
}