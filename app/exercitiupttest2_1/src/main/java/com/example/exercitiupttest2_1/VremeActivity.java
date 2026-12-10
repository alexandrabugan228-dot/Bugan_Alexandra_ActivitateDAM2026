package com.example.exercitiupttest2_1;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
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
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

public class VremeActivity extends AppCompatActivity {
    private static final String API_KEY="cheieee";
    private Executor executor=Executors.newSingleThreadExecutor();
    private Handler handler=new Handler(Looper.getMainLooper());
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_vreme);

        Spinner spPerioada=findViewById(R.id.spPerioada);
        ArrayAdapter<CharSequence> adapter=ArrayAdapter.createFromResource(this, R.array.perioade, android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spPerioada.setAdapter(adapter);

        EditText etOras=findViewById(R.id.etOras);
        Button btnCauta=findViewById(R.id.btnCauta);
        TextView tvVreme=findViewById(R.id.tvVreme);

        btnCauta.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String oras=etOras.getText().toString().trim();
                String metoda = spPerioada.getSelectedItemPosition() == 0 ? "1day" : "5day";
                if(oras.isEmpty()){
                    Toast.makeText(VremeActivity.this,"introdu un oras", Toast.LENGTH_SHORT).show();
                    return;
                }
                cautaOras(oras,metoda, tvVreme);
            }
        });


    }

    private String citeste(String link)throws Exception{
        URL url=new URL(link);
        HttpURLConnection conn=(HttpURLConnection) url.openConnection();
        conn.setRequestMethod("GET");

        int cod=conn.getResponseCode();
        if(cod!=200){
            conn.disconnect();
            throw new Exception("Eroare server: "+cod);
        }
        BufferedReader reader=new BufferedReader(new InputStreamReader(conn.getInputStream()));
        StringBuilder builder=new StringBuilder();
        String linie;
        while((linie=reader.readLine())!=null){
            builder.append(linie);
        }
        reader.close();
        conn.disconnect();
        return builder.toString();
    }

    private void cautaOras(String oras, String metoda, TextView tvVreme) {
        executor.execute(new Runnable() {
            @Override
            public void run() {
                String rezultat;
                try {
                    String link = "https://dataservice.accuweather.com/locations/v1/cities/search?"
                            + "apikey="+API_KEY
                            + "&q="+URLEncoder.encode(oras, "UTF-8");

                    JSONArray vector = new JSONArray(citeste(link));
                    if (vector.length() == 0) {
                        rezultat = "Orasul nu a fost gasit";
                    } else {
                        JSONObject obiect = vector.getJSONObject(0);
                        String cheie = obiect.getString("Key");
                        String nume = obiect.getString("EnglishName");
                        Log.d("VREME", "Cheie oras: " + cheie);

                        String linkVreme = "https://dataservice.accuweather.com/forecasts/v1/daily/"
                                + metoda + "/" + cheie
                                + "?apikey=" + API_KEY
                                + "&metric=true";

                        JSONObject radacina = new JSONObject(citeste(linkVreme));
                        JSONArray zile = radacina.getJSONArray("DailyForecasts");

                        StringBuilder text = new StringBuilder();
                        text.append(nume).append(" (cheie ").append(cheie).append(")\n");

                        for (int i = 0; i < zile.length(); i++) {
                            JSONObject zi = zile.getJSONObject(i);
                            String data = zi.getString("Date").substring(0, 10);
                            JSONObject temperatura = zi.getJSONObject("Temperature");
                            double min = temperatura.getJSONObject("Minimum").getDouble("Value");
                            double max = temperatura.getJSONObject("Maximum").getDouble("Value");

                            text.append("\n").append(data)
                                    .append("\nMin: ").append(min)
                                    .append(" C, Max: ").append(max).append(" C\n");
                        }
                        rezultat = text.toString();
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    rezultat = "Eroare: " + e.getMessage();
                }

                final String afisare = rezultat;
                handler.post(new Runnable() {
                    @Override
                    public void run() {
                        tvVreme.setText(afisare);
                    }
                });
            }
        });
    }
}