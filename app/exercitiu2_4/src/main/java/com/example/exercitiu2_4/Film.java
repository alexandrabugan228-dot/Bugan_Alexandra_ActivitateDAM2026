package com.example.exercitiu2_4;


import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "filme")
public class Film {
    @PrimaryKey(autoGenerate = true) private int id;
    private String titlu;
    private String regizor;
    private int an;
    private double rating;
    private boolean vazut;
    private String link;

    public Film(String titlu, String regizor, int an, double rating, boolean vazut, String link) {
        this.titlu = titlu;
        this.regizor = regizor;
        this.an = an;
        this.rating = rating;
        this.vazut = vazut;
        this.link = link;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setTitlu(String titlu) {
        this.titlu = titlu;
    }

    public void setRegizor(String regizor) {
        this.regizor = regizor;
    }

    public void setAn(int an) {
        this.an = an;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }

    public void setVazut(boolean vazut) {
        this.vazut = vazut;
    }

    public void setLink(String link) {
        this.link = link;
    }

    public int getId() {
        return id;
    }

    public String getTitlu() {
        return titlu;
    }

    public String getRegizor() {
        return regizor;
    }

    public int getAn() {
        return an;
    }

    public double getRating() {
        return rating;
    }

    public boolean isVazut() {
        return vazut;
    }

    public String getLink() {
        return link;
    }

    @Override
    public String toString() {
        return "Film{" +
                "id=" + id +
                ", titlu='" + titlu + '\'' +
                ", regizor='" + regizor + '\'' +
                ", an=" + an +
                ", rating=" + rating +
                ", vazut=" + vazut +
                ", link='" + link + '\'' +
                '}';
    }
}
