package com.example.exercitiupttest2_1;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class GalerieActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_galerie);

        ListView lv=findViewById(R.id.lvAnimale);

        ExecutorService executor = Executors.newSingleThreadExecutor();
        Handler handler=new Handler(Looper.getMainLooper());

        String[] nume={"Leu", "Hamster", "Foca"};
        String[] urlImagini={
                "https://www.zooradea.ro/images/stories/virtuemart/product/leu.jpg",
                "https://blog.omlet.us/wp-content/uploads/sites/6/2023/08/Hamster-laying-down-on-the-counter-950x652.jpg",
                "https://destepti.ro/wp-content/uploads/2012/10/Foca-comun%C4%83-Phoca-vitulina-o-specie-intens-v%C3%A2nat%C4%83.jpg"
        };
        String[] linkuri={
                "https://ro.wikipedia.org/wiki/Leu",
                "https://ro.wikipedia.org/wiki/Hamster",
                "https://ro.wikipedia.org/wiki/Foca"
        };

        executor.execute(new Runnable() {
            @Override
            public void run() {
                ArrayList<Animal> lista=new ArrayList<>();

                try{
                    for(int i=0;i<nume.length; i++){
                        URL url=new URL(urlImagini[i]);
                        HttpURLConnection conn=(HttpURLConnection) url.openConnection();
                        InputStream is=conn.getInputStream();
                        Bitmap bitmap= BitmapFactory.decodeStream(is);

                        lista.add(new Animal(nume[i], bitmap, linkuri[i]));
                    }
                }catch(IOException e){
                    e.printStackTrace();
                }

                handler.post(new Runnable() {
                    @Override
                    public void run() {
                        AnimalAdapter adapter=new AnimalAdapter(lista, GalerieActivity.this, R.layout.animal_layout);
                        lv.setAdapter(adapter);

                        lv.setOnItemClickListener(new AdapterView.OnItemClickListener() {
                            @Override
                            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                                Animal a=lista.get(position);
                                Intent it=new Intent(GalerieActivity.this, WebActivity.class);
                                it.putExtra("link", a.getLink());
                                startActivity(it);
                            }
                        });
                    }
                });
            }
        });
    }
}