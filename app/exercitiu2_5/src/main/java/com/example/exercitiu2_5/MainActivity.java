package com.example.exercitiu2_5;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.Adapter;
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
import org.json.JSONException;
import org.json.JSONObject;

import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class MainActivity extends AppCompatActivity {

    private static final String URL_MENIU="https://exemplu-meniu.ro/meniu.json";
    private ArrayList<Preparat> lista=new ArrayList<>();
    private ExecutorService executor= Executors.newSingleThreadExecutor();
    private Handler handler=new Handler(Looper.getMainLooper());
    private PreparatAdapter adapter;
    private ArrayList<Preparat> toate=new ArrayList<>();
    private Spinner sp;
    private TextView tvInfo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ListView lv=findViewById(R.id.lvPreparate);
        Button btnSalveaza=findViewById(R.id.btnSalveaza);

        btnSalveaza.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                PreparatDao dao=PreparatDatabase.getInstance(MainActivity.this).preparatDao();
                for(Preparat p:lista){
                    dao.insert(p);
                }
                Toast.makeText(MainActivity.this,
                        getString(R.string.salvat_format, dao.getCount()), Toast.LENGTH_SHORT).show();
            }
        });
        sp=findViewById(R.id.spCategorii);
        tvInfo=findViewById(R.id.tvInfo);
        sp.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                aplicaFiltru();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });
        adapter=new PreparatAdapter(lista, MainActivity.this);
        lv.setAdapter(adapter);

        executor.execute(new Runnable() {
            @Override
            public void run() {
                String json;
                try{
                    json=citesteDeLaURL(URL_MENIU);
                }catch (Exception e){
                    json=citesteFisier();
                }
                List<Preparat> preparate=parseaza(json);

                handler.post(new Runnable() {
                    @Override
                    public void run() {
                        toate.clear();
                        toate.addAll(preparate);
                        aplicaFiltru();
                    }
                });
            }
        });


    }

    private void aplicaFiltru(){
        String categorie= sp.getSelectedItem().toString();
        lista.clear();
        if(sp.getSelectedItemPosition()==0){
            lista.addAll(toate);
        }else{
            for(Preparat p:toate){
                if(p.getCategorie().equals(categorie)){
                    lista.add(p);
                }
            }
        }
        adapter.notifyDataSetChanged();

        double suma=0;
        for(Preparat p:lista){
            suma+=p.getPret();
        }
        double medie=lista.isEmpty()?0:suma/lista.size();
        tvInfo.setText(getString(R.string.info_format, lista.size(), medie));

    }


    private String citesteDeLaURL(String adresa) throws IOException{
        URL url=new URL(adresa);
        HttpURLConnection con=(HttpURLConnection) url.openConnection();
        con.setRequestMethod("GET");
        con.setConnectTimeout(3000);
        con.setReadTimeout(3000);

        BufferedReader br=new BufferedReader(new InputStreamReader(con.getInputStream()));
        StringBuilder sb=new StringBuilder();
        String linie;
        while((linie=br.readLine())!=null){
            sb.append(linie);
        }
        br.close();
        con.disconnect();
        return sb.toString();

    }
    private String citesteFisier(){
        StringBuilder sb=new StringBuilder();
        try{
             InputStream is=getResources().openRawResource(R.raw.meniu);
             BufferedReader br=new BufferedReader(new InputStreamReader(is));
             String linie;
             while((linie=br.readLine())!=null){
                 sb.append(linie);
             }
             br.close();
        }catch(Exception e){
            e.printStackTrace();
        }
        return sb.toString();
    }

    private List<Preparat> parseaza(String json){
        List<Preparat> rezultat=new ArrayList<>();
        try{
            JSONArray vector=new JSONArray(json);
            for(int i=0;i<vector.length();i++){
                JSONObject o=vector.getJSONObject(i);
                String nume=o.getString("nume");
                String categorie=o.getString("categorie");
                double pret=o.getDouble("pret");
                boolean vegetarian=o.getBoolean("vegetarian");
                String link=o.getString("link");
                JSONObject nutritie=o.getJSONObject("nutritie");
                int calorii=nutritie.getInt("calorii");
                rezultat.add(new Preparat(nume, categorie, pret, vegetarian, link, calorii));
            }

        }catch(JSONException e){
            e.printStackTrace();
        }
        return rezultat;
    }



}