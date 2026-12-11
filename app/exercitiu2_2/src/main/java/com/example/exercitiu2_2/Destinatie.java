package com.example.exercitiu2_2;


import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName="destinatii")
public class Destinatie {
    @PrimaryKey(autoGenerate=true) private int id;
    private String nume;
    private String link;
    private String imagineURL;
    private int nrVizitatori;
    private boolean esteDeparte;

    public Destinatie(String nume, String link, String imagineURL, int nrVizitatori, boolean esteDeparte) {
        this.nume = nume;
        this.link = link;
        this.imagineURL = imagineURL;
        this.nrVizitatori = nrVizitatori;
        this.esteDeparte = esteDeparte;
    }

    public int getId() {
        return id;
    }

    public String getNume() {
        return nume;
    }

    public String getLink() {
        return link;
    }

    public String getImagineURL() {
        return imagineURL;
    }

    public int getNrVizitatori() {
        return nrVizitatori;
    }

    public boolean isEsteDeparte() {
        return esteDeparte;
    }

    public void setNume(String nume) {
        this.nume = nume;
    }

    public void setLink(String link) {
        this.link = link;
    }

    public void setImagineURL(String imagineURL) {
        this.imagineURL = imagineURL;
    }

    public void setNrVizitatori(int nrVizitatori) {
        this.nrVizitatori = nrVizitatori;
    }

    public void setEsteDeparte(boolean esteDeparte) {
        this.esteDeparte = esteDeparte;
    }

    public void setId(int id) {
        this.id = id;
    }

    @Override
    public String toString() {
        return "Destinatie{" +
                "id=" + id +
                ", nume='" + nume + '\'' +
                ", link='" + link + '\'' +
                ", imagineURL='" + imagineURL + '\'' +
                ", nrVizitatori=" + nrVizitatori +
                ", esteDeparte=" + esteDeparte +
                '}';
    }
}
