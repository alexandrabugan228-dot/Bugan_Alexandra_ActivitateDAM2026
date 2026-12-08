package com.example.laborator04_flux;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.*;

import androidx.appcompat.app.AppCompatActivity;

public class AdaugaBanca extends AppCompatActivity {

    private BancaDAO dao;
    private Banca bancaModificata = null;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_adauga_banca);

        dao = BancaDatabase.getInstance(getApplicationContext()).bancaDao();

        findViewById(R.id.btnSalveaza).setOnClickListener(this::adaugaBanca);

        Intent it = getIntent();
        if (it.hasExtra("banca")) {
            bancaModificata = it.getParcelableExtra("banca");

            EditText etCuloare = findViewById(R.id.culoare_et);
            EditText etLocuri = findViewById(R.id.numarLocuri_et);
            Spinner spZona = findViewById(R.id.zona_sp);
            RadioGroup rgPicioare = findViewById(R.id.rgPicioare);
            CheckBox cbOcupata = findViewById(R.id.esteOcupata_CB);
            Switch swConfort = findViewById(R.id.confort_sw);

            etCuloare.setText(bancaModificata.getCuloare());
            etLocuri.setText(String.valueOf(bancaModificata.getLocuri()));
            cbOcupata.setChecked(bancaModificata.isEsteOcupata());
            swConfort.setChecked(bancaModificata.isEsteConfortabila());
            rgPicioare.check(bancaModificata.getNrPicioare() == 2 ? R.id.rb2 : R.id.rb4);

            for (int i = 0; i < spZona.getCount(); i++) {
                if (spZona.getItemAtPosition(i).toString().equals(bancaModificata.getZona())) {
                    spZona.setSelection(i);
                    break;
                }
            }
        }
    }

    private void adaugaBanca(View view) {
        EditText etCuloare = findViewById(R.id.culoare_et);
        EditText etLocuri = findViewById(R.id.numarLocuri_et);
        Spinner spZona = findViewById(R.id.zona_sp);
        RadioGroup rgPicioare = findViewById(R.id.rgPicioare);
        CheckBox cbOcupata = findViewById(R.id.esteOcupata_CB);
        Switch swConfort = findViewById(R.id.confort_sw);
        RatingBar rbConfort = findViewById(R.id.confort_RB);

        String culoare = etCuloare.getText().toString().trim();
        String locuriStr = etLocuri.getText().toString().trim();

        if (culoare.isEmpty() || locuriStr.isEmpty()) {
            Toast.makeText(this, "Completați toate câmpurile", Toast.LENGTH_SHORT).show();
            return;
        }

        int locuri = Integer.parseInt(locuriStr);
        String zona = spZona.getSelectedItem().toString();
        int picioare = rgPicioare.getCheckedRadioButtonId() == R.id.rb2 ? 2 : 4;
        boolean esteOcupata = cbOcupata.isChecked();
        boolean esteConfortabila = swConfort.isChecked();

        Banca b = new Banca(culoare, locuri, esteOcupata, zona, picioare, esteConfortabila);

        if (bancaModificata == null) {
            long idNou = dao.insert(b);
            b.setId((int) idNou);
            Toast.makeText(this, "Salvată în baza de date, id " + idNou, Toast.LENGTH_SHORT).show();
        } else {
            b.setId(bancaModificata.getId());
            dao.update(b);
            Toast.makeText(this, "Modificată în baza de date", Toast.LENGTH_SHORT).show();
        }

        Toast.makeText(this, "Rating confort: " + rbConfort.getRating(), Toast.LENGTH_SHORT).show();

        Intent rezultat = new Intent();
        Bundle bundle = new Bundle();
        bundle.putParcelable("banca", b);
        rezultat.putExtras(bundle);
        setResult(RESULT_OK, rezultat);
        finish();
    }
}