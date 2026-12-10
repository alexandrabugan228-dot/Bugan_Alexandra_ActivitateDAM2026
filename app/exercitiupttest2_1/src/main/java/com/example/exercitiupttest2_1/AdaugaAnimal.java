package com.example.exercitiupttest2_1;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class AdaugaAnimal extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_adauga_animal);

        EditText etNume=findViewById(R.id.etNume);
        EditText etSpecie=findViewById(R.id.etSpecie);
        EditText etVarsta=findViewById(R.id.etVarsta);
        CheckBox cvSalv=findViewById(R.id.cbSalbatic);
        Button btnSalvare=findViewById(R.id.btnSalvare);


        int idModificat;
        Intent primit=getIntent();
        if(primit.hasExtra("id")){
            idModificat=primit.getIntExtra("id", -1);
            etNume.setText(primit.getStringExtra("nume"));
            etSpecie.setText(primit.getStringExtra("specie"));
            etVarsta.setText(String.valueOf(primit.getIntExtra("varsta", 0)));
            cvSalv.setChecked(primit.getBooleanExtra("salbatic", false));
        } else {
            idModificat = -1;
        }
        btnSalvare.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String nume=etNume.getText().toString();
                String specie= etSpecie.getText().toString();
                int varsta=Integer.parseInt(etVarsta.getText().toString());
                boolean salb=cvSalv.isChecked();

                AnimalDB a=new AnimalDB(nume, specie, varsta, salb);

                if(idModificat==-1){
                    AnimalDatabase.getInstance(AdaugaAnimal.this).animalDao().insert(a);
                }else{
                    a.setId(idModificat);
                    AnimalDatabase.getInstance(AdaugaAnimal.this).animalDao().update(a);
                }
                Toast.makeText(getApplicationContext(), "animal adaugat",Toast.LENGTH_SHORT).show();
                finish();
            }
        });

    }
}