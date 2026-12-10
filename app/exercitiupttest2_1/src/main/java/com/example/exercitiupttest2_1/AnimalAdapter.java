package com.example.exercitiupttest2_1;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.List;

public class AnimalAdapter extends BaseAdapter {
    private List<Animal> lista;
    private Context ctx;
    private int resLayout;

    public AnimalAdapter(List<Animal> lista, Context ctx, int resLayout) {
        this.lista = lista;
        this.ctx = ctx;
        this.resLayout = resLayout;
    }

    @Override
    public int getCount() {
        return lista.size();
    }

    @Override
    public Object getItem(int position) {
        return lista.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        View v= LayoutInflater.from(ctx).inflate(resLayout, parent, false);
        ImageView iv=v.findViewById(R.id.imagineTV);
        TextView tv=v.findViewById(R.id.textTV);

        Animal a=(Animal)getItem(position);

        iv.setImageBitmap(a.getImagine());
        tv.setText(a.getNume());

        return v;
    }
}
