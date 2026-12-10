package com.example.exercitiupttest2_1;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class AfisareAnimale extends AppCompatActivity {

    ArrayList<AnimalDB> lista = new ArrayList<>();
    TextView tvNr;
    ArrayAdapter<AnimalDB> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_afisare_animale);

        tvNr = findViewById(R.id.tvNumar);
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, lista);

        ListView lv = findViewById(R.id.lvBaza);
        lv.setAdapter(adapter);
        EditText EtFiltru=findViewById(R.id.etFiltru);



        Button btnFiltru=findViewById(R.id.btnFiltreaza);
        btnFiltru.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                lista.clear();
                lista.addAll(AnimalDatabase.getInstance(AfisareAnimale.this).animalDao().getBySpecie(EtFiltru.getText().toString()));
                adapter.notifyDataSetChanged();
                tvNr.setText("Total: "+lista.size());
            }
        });

        Button btnToate=findViewById(R.id.btnToate);
        btnToate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                incarcaToate();
            }
        });

        Button btnStergeTot=findViewById(R.id.btnStergetot);
        btnStergeTot.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                AnimalDatabase.getInstance(AfisareAnimale.this).animalDao().deleteAll();
                incarcaToate();
            }
        });

        lv.setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() {
            @Override
            public boolean onItemLongClick(AdapterView<?> parent, View view, int position, long id) {
                AnimalDatabase.getInstance(AfisareAnimale.this).animalDao().delete(lista.get(position));
                incarcaToate();
                return true;
            }
        });

        lv.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                AnimalDB a=lista.get(position);
                Intent it=new Intent(AfisareAnimale.this, AdaugaAnimal.class);
                it.putExtra("id", a.getId());
                it.putExtra("nume", a.getNume());
                it.putExtra("specie", a.getSpecie());
                it.putExtra("varsta", a.getVarsta());
                it.putExtra("salbatic", a.isEsteSalbatic());
                startActivity(it);
            }
        });

        tvNr.setText("total: "+AnimalDatabase.getInstance(this).animalDao().count());
    }
        private void incarcaToate () {
            lista.clear();
            lista.addAll(AnimalDatabase.getInstance(this).animalDao().getAll());
            adapter.notifyDataSetChanged();
            tvNr.setText("Total: " + lista.size());
        }

        @Override
        protected void onResume(){
            super.onResume();
            incarcaToate();
        }

}