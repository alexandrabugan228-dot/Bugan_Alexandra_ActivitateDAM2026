package com.example.laborator04_flux;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class AfisareBanci extends AppCompatActivity {

    private ArrayList<Banca> lista = new ArrayList<>();
    private int idModificat = 0;
    private BancaAdapter adapter = null;
    private BancaDAO dao;
    private TextView tvNumar;
    private EditText etFiltru;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_afisare_banci);

        dao = BancaDatabase.getInstance(getApplicationContext()).bancaDao();
        tvNumar = findViewById(R.id.tvNumar);
        etFiltru = findViewById(R.id.etFiltru);

        ListView lv = findViewById(R.id.lvBanci);
        adapter = new BancaAdapter(lista, getApplicationContext(), R.layout.rand_banca);
        lv.setAdapter(adapter);

        incarcaToate();

        lv.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                Intent intentModifica = new Intent(getApplicationContext(), AdaugaBanca.class);
                intentModifica.putExtra("banca", lista.get(i));
                idModificat = i;
                startActivityForResult(intentModifica, 209);
            }
        });

        lv.setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() {
            @Override
            public boolean onItemLongClick(AdapterView<?> adapterView, View view, int i, long l) {
                dao.delete(lista.get(i));
                lista.remove(i);
                adapter.notifyDataSetChanged();
                tvNumar.setText("Total în baza de date: " + dao.count());
                Toast.makeText(getApplicationContext(), "Bancă ștearsă", Toast.LENGTH_SHORT).show();
                return true;
            }
        });

        findViewById(R.id.btnFiltreaza).setOnClickListener(v -> {
            String culoare = etFiltru.getText().toString().trim();
            lista.clear();
            lista.addAll(dao.getByCuloare(culoare));
            adapter.notifyDataSetChanged();
            tvNumar.setText("Găsite pentru \"" + culoare + "\": " + lista.size());
        });

        findViewById(R.id.btnToate).setOnClickListener(v -> incarcaToate());

        findViewById(R.id.btnStergeTot).setOnClickListener(v -> {
            dao.deleteAll();
            incarcaToate();
        });
    }

    private void incarcaToate() {
        lista.clear();
        lista.addAll(dao.getAll());
        adapter.notifyDataSetChanged();
        tvNumar.setText("Total în baza de date: " + dao.count());
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == RESULT_OK) {
            if (requestCode == 209) {
                lista.set(idModificat, (Banca) data.getParcelableExtra("banca"));
                adapter.notifyDataSetChanged();
            }
        }
    }
}