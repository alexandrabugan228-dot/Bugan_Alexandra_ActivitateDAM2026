package com.example.exercitiupttest2_1;

import android.graphics.Bitmap;

public class Animal {
    private String nume;
    private Bitmap imagine;
    String link;

    public Animal(String nume, Bitmap imagine, String link) {
        this.nume = nume;
        this.imagine = imagine;
        this.link = link;
    }

    public String getNume() {
        return nume;
    }

    public Bitmap getImagine() {
        return imagine;
    }

    public String getLink() {
        return link;
    }

    @Override
    public String toString() {
        return "Animal{" +
                "nume='" + nume + '\'' +
                ", imagine=" + imagine +
                ", link='" + link + '\'' +
                '}';
    }
}
