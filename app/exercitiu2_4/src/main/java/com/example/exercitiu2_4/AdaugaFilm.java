package com.example.exercitiu2_4;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RatingBar;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class AdaugaFilm extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_adauga_film);

        EditText etTitlu=findViewById(R.id.etTitlu);
        EditText etRegizor=findViewById(R.id.etRegizor);
        EditText etlink=findViewById(R.id.etLink);
        RatingBar rb=findViewById(R.id.rbRating);
        Spinner sp=findViewById(R.id.spAn);
        CheckBox cb=findViewById(R.id.cbVazut);
        Button btnSalveaza=findViewById(R.id.btnSalvare);
        btnSalveaza.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String titlu=etTitlu.getText().toString().trim();
                String regizor=etRegizor.getText().toString().trim();
                String link=etlink.getText().toString().trim();
                double rating=rb.getRating();
                boolean vazut=cb.isChecked();
                int an=Integer.parseInt(sp.getSelectedItem().toString().trim());

                if(titlu.isEmpty() || regizor.isEmpty() || link.isEmpty()){
                    Toast.makeText(AdaugaFilm.this, "completeaza campurile", Toast.LENGTH_SHORT).show();
                    return;
                }

                Film f=new Film(titlu, regizor, an, rating,vazut, link);

                FilmDatabase.getInstance(AdaugaFilm.this).filmDao().insert(f);
                Toast.makeText(getApplicationContext(), f.toString(), Toast.LENGTH_SHORT).show();
                finish();

            }
        });

    }
}