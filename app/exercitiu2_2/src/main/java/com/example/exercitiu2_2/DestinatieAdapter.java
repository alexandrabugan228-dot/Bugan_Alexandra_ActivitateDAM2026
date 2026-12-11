package com.example.exercitiu2_2;

import android.content.Context;
import android.media.Image;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.ArrayList;

public class DestinatieAdapter extends BaseAdapter {

    private Context context;
    private ArrayList<RandDestinatie> lista;

    public DestinatieAdapter(Context context, ArrayList<RandDestinatie> lista) {
        this.context = context;
        this.lista = lista;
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
        View v= LayoutInflater.from(context).inflate(R.layout.rand_destinatie, parent, false);
        RandDestinatie r= lista.get(position);

        ImageView iv=v.findViewById(R.id.ivPoza);
        TextView tv=v.findViewById(R.id.tvInfo);

        tv.setText(r.getDestinatie().getNume());
        iv.setImageBitmap(r.getImagine());
        return v;
    }
}
