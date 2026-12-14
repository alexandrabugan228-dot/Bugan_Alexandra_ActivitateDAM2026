package com.example.exercitiu2_4;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class AfisareFilm extends AppCompatActivity {
    TextView tvnr;
    private FilmAdapter adapter;
    private ArrayList<Film> lista=new ArrayList<>();
    private ExecutorService executor = Executors.newSingleThreadExecutor();
    private Handler handler=new Handler(Looper.getMainLooper());

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_afisare_film);

        CheckBox cb = findViewById(R.id.cvfiltru);
        Button btnFiltru = findViewById(R.id.btnFiltru);
        Button btnToate = findViewById(R.id.btnToate);
        Button btnStergeTit = findViewById(R.id.btnStergeTot);
        Button btnImporta = findViewById(R.id.btnImporta);


        adapter = new FilmAdapter(lista, AfisareFilm.this);
        ListView lv = findViewById(R.id.lvFilme);
        lv.setAdapter(adapter);
        tvnr = findViewById(R.id.tvNumar);

        btnFiltru.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                lista.clear();
                lista.addAll(FilmDatabase.getInstance(AfisareFilm.this).filmDao().getByVazut(cb.isChecked()));

                adapter.notifyDataSetChanged();
                tvnr.setText(getString(R.string.tv, FilmDatabase.getInstance(AfisareFilm.this).filmDao().getCount()));
            }
        });

        btnToate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                lista.clear();
                lista.addAll(FilmDatabase.getInstance(AfisareFilm.this).filmDao().getAll());

                adapter.notifyDataSetChanged();
                tvnr.setText(getString(R.string.tv, FilmDatabase.getInstance(AfisareFilm.this).filmDao().getCount()));
            }
        });

        btnStergeTit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                FilmDatabase.getInstance(AfisareFilm.this).filmDao().deleteAll();
                lista.clear();
                adapter.notifyDataSetChanged();
                tvnr.setText(getString(R.string.tv, FilmDatabase.getInstance(AfisareFilm.this).filmDao().getCount()));
            }
        });

        lv.setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() {
            @Override
            public boolean onItemLongClick(AdapterView<?> parent, View view, int position, long id) {

                Film f = lista.get(position);
                Intent it = new Intent(getApplicationContext(), WebActivity.class);
                it.putExtra("link", f.getLink());
                startActivity(it);
                return true;
            }
        });

        btnImporta.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                executor.execute(new Runnable() {
                    @Override
                    public void run() {
                        String json=citesteFisier();
                        List<Film> filmeNoi=parseaza(json);
                        FilmDAO dao=FilmDatabase.getInstance(AfisareFilm.this).filmDao();
                        for(Film f:filmeNoi){
                            dao.insert(f);
                        }
                        handler.post(new Runnable() {
                            @Override
                            public void run() {
                                lista.clear();
                                lista.addAll(dao.getAll());
                                adapter.notifyDataSetChanged();
                                tvnr.setText(getString(R.string.tv, dao.getCount()));
                                Toast.makeText(AfisareFilm.this, "import reusit", Toast.LENGTH_SHORT).show();
                            }
                        });
                    }
                });
            }
        });

    }

    @Override
    public void onResume(){
        super.onResume();
        lista.clear();
        lista.addAll(FilmDatabase.getInstance(AfisareFilm.this).filmDao().getAll());

        adapter.notifyDataSetChanged();
        tvnr.setText(getString(R.string.tv, FilmDatabase.getInstance(AfisareFilm.this).filmDao().getCount()));
    }

    private String citesteFisier(){
        StringBuilder sb=new StringBuilder();
        try{
            InputStream is=getResources().openRawResource(R.raw.filme);
            BufferedReader br=new BufferedReader(new InputStreamReader(is));
            String linie;
            while((linie=br.readLine())!=null){
                sb.append(linie);
            }
            br.close();
        }catch (IOException e){
            e.printStackTrace();
        }
        return sb.toString();
    }

    private List<Film> parseaza(String json){
        List<Film> rezultat=new ArrayList<>();
        try{
            JSONObject radacina=new JSONObject(json);
            JSONArray filme=radacina.getJSONArray("filme");
            for(int i=0;i<filme.length();i++){
                JSONObject o=filme.getJSONObject(i);
                String titlu=o.getString("titlu");
                int an=o.getInt("an");
                double rating=o.getDouble("rating");
                boolean vazut=o.getBoolean("vazut");
                String link=o.getString("link");
                JSONObject reg=o.getJSONObject("regizor");
                String regizor=reg.getString("nume");
                rezultat.add(new Film(titlu, regizor, an, rating, vazut, link));
            }
        }catch(JSONException e){
            e.printStackTrace();
        }
        return rezultat;
    }



}