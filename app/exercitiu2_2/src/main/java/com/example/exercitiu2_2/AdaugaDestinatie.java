package com.example.exercitiu2_2;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class AdaugaDestinatie extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_adauga_activitate);

        EditText etNume=findViewById(R.id.etNume);
        Spinner spViz=findViewById(R.id.spVizitatori);
        CheckBox cb=findViewById(R.id.cbDeparte);
        EditText link=findViewById(R.id.etLink);
        EditText URLPoza=findViewById(R.id.etURLpoza);

        Button btnSal=findViewById(R.id.btnSalveaza);
        btnSal.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String nume=etNume.getText().toString().trim();
                int nrViz=Integer.parseInt(spViz.getSelectedItem().toString());
                boolean departe=cb.isChecked();
                String lin=link.getText().toString().trim();
                String url=URLPoza.getText().toString().trim();

                Destinatie d=new Destinatie(nume,lin, url, nrViz, departe);
                DestinatieDatabase.getInstance(AdaugaDestinatie.this).destinatieDAO().insert(d);
                Toast.makeText(AdaugaDestinatie.this, R.string.destinatie_adaugata, Toast.LENGTH_SHORT).show();
                finish();
            }
        });
    }
}