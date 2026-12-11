package com.example.exercitiu2_2;

import android.graphics.Bitmap;

public class RandDestinatie {
    private Destinatie destinatie;
    private Bitmap imagine;

    public RandDestinatie(Destinatie destinatie, Bitmap imagine) {
        this.destinatie = destinatie;
        this.imagine = imagine;
    }

    public Destinatie getDestinatie() {
        return destinatie;
    }

    public Bitmap getImagine() {
        return imagine;
    }

    public void setImagine(Bitmap imagine) {
        this.imagine = imagine;
    }
}
