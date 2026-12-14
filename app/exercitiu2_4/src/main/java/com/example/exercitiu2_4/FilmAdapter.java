package com.example.exercitiu2_4;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import java.util.ArrayList;

public class FilmAdapter extends BaseAdapter {


    private ArrayList<Film> filme=new ArrayList<>();
    private Context ctx;

    public FilmAdapter(ArrayList<Film> filme, Context ctx) {
        this.filme = filme;
        this.ctx = ctx;
    }

    @Override
    public int getCount() {
        return filme.size();
    }

    @Override
    public Object getItem(int position) {
        return filme.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        View v= LayoutInflater.from(ctx).inflate(R.layout.rand_film, parent, false);
        TextView tvTit=v.findViewById(R.id.tvTitlu);
        TextView tvReg=v.findViewById(R.id.tvRegizor);
        TextView tvRat=v.findViewById(R.id.tvRating);

        Film f=(Film)filme.get(position);
        tvTit.setText(f.getTitlu());
        tvReg.setText(f.getRegizor());
        tvRat.setText(String.valueOf(f.getRating()));

        return v;
    }
}
