package com.example.exercitiu2_2;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class AfisareDestianatii extends AppCompatActivity {

    private ListView lv;
    private Spinner spFiltru;
    private TextView tvNumar;
    private ArrayList<RandDestinatie> lista=new ArrayList<>();
    private DestinatieAdapter adapter;
    private DestinatieDAO dao;
    private ExecutorService executor= Executors.newFixedThreadPool(3);
    private Handler handler=new Handler(Looper.getMainLooper());

    private static final String API_KEY="cheia ta";
    private Destinatie selectata;
    private TextView tvVreme;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_afisare_destianatii);

        lv=findViewById(R.id.lvDestinatii);
        spFiltru=findViewById(R.id.spFiltru);
        tvNumar=findViewById(R.id.tvNumar);
        tvVreme=findViewById(R.id.tvVreme);
        dao=DestinatieDatabase.getInstance(AfisareDestianatii.this).destinatieDAO();
        adapter= new DestinatieAdapter(AfisareDestianatii.this, lista);
        lv.setAdapter(adapter);

        lv.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Destinatie d=lista.get(position).getDestinatie();
                selectata=d;
                Toast.makeText(AfisareDestianatii.this, d.toString(), Toast.LENGTH_SHORT).show();

            }
        });

        lv.setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() {
            @Override
            public boolean onItemLongClick(AdapterView<?> parent, View view, int position, long id) {
                Intent it=new Intent(AfisareDestianatii.this, WebActivity.class);
                it.putExtra("link", lista.get(position).getDestinatie().getLink());
                startActivity(it);
                return true;
            }
        });
        ((Button) findViewById(R.id.btnFiltru)).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                boolean departe = spFiltru.getSelectedItemPosition() == 1;
                incarca(dao.getByDeparte(departe));
            }
        });
        ((Button) findViewById(R.id.btnToate)).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) { incarca(dao.getAll()); }
        });

        ((Button) findViewById(R.id.btnSterge)).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dao.deleteAll();
                incarca(dao.getAll());
            }
        });

        Button btnVreme=findViewById(R.id.btnVreme);
        btnVreme.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(selectata==null){
                    Toast.makeText(AfisareDestianatii.this, R.string.alege_destinatie, Toast.LENGTH_SHORT).show();
                    return;
                }
                cautaVreme(selectata.getNume());
            }
        });
    }
    @Override
    protected void onResume() {

        super.onResume();
        incarca(dao.getAll());
    }

    private void incarca(List<Destinatie> destinatii) {
        lista.clear();
        for(Destinatie d:destinatii){
            lista.add(new RandDestinatie(d, null));
        }
        adapter.notifyDataSetChanged();
        tvNumar.setText(getString(R.string.numar_destinatii, dao.count()));

        for(RandDestinatie r:lista){
            executor.execute(new Runnable() {
                @Override
                public void run() {
                    final Bitmap b=descarca(r.getDestinatie().getImagineURL());
                    handler.post(new Runnable() {
                        @Override
                        public void run() {
                            r.setImagine(b);
                            adapter.notifyDataSetChanged();
                        }
                    });
                }
            });
        }
    }

    private Bitmap descarca(String adresa){
        try{
            HttpURLConnection con=(HttpURLConnection) new URL(adresa).openConnection();
            con.setRequestProperty("User-Agent", "Mozilla/5.0");
            con.setConnectTimeout(8000);
            con.setReadTimeout(8000);
            InputStream is=con.getInputStream();
            Bitmap b= BitmapFactory.decodeStream(is);
            is.close();
            con.disconnect();
            return b;
        }catch(Exception e){
            return null;
        }

    }

    private void cautaVreme(final String oras) {
        executor.execute(new Runnable() {
            @Override
            public void run() {
                String rezultat;
                try {
                    String r1 = citeste("https://dataservice.accuweather.com/locations/v1/cities/search?apikey="
                            + API_KEY + "&q=" + URLEncoder.encode(oras, "UTF-8"));
                    String key = new JSONArray(r1).getJSONObject(0).getString("Key");

                    String r2 = citeste("https://dataservice.accuweather.com/forecasts/v1/daily/1day/"
                            + key + "?apikey=" + API_KEY + "&metric=true");
                    JSONObject zi = new JSONObject(r2).getJSONArray("DailyForecasts").getJSONObject(0);
                    JSONObject t = zi.getJSONObject("Temperature");
                    double min = t.getJSONObject("Minimum").getDouble("Value");
                    double max = t.getJSONObject("Maximum").getDouble("Value");
                    rezultat = getString(R.string.vreme_rezultat, oras, min, max);
                } catch (Exception e) {
                    rezultat = getString(R.string.eroare_vreme);
                }
                final String afisare = rezultat;
                handler.post(new Runnable() {
                    @Override
                    public void run() { tvVreme.setText(afisare); }
                });
            }
        });
    }

    private String citeste(String link) throws Exception {
        HttpURLConnection con = (HttpURLConnection) new URL(link).openConnection();
        con.setConnectTimeout(8000);
        con.setReadTimeout(8000);
        if (con.getResponseCode() != 200) throw new Exception("HTTP " + con.getResponseCode());
        BufferedReader br = new BufferedReader(new InputStreamReader(con.getInputStream()));
        StringBuilder sb = new StringBuilder();
        String linie;
        while ((linie = br.readLine()) != null) sb.append(linie);
        br.close();
        con.disconnect();
        return sb.toString();
    }

}