package com.example.exercitiu2_5;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import org.w3c.dom.Text;

import java.util.ArrayList;

public class PreparatAdapter extends BaseAdapter {

    private ArrayList<Preparat> lista;
    private Context ctx;

    public PreparatAdapter(ArrayList<Preparat> lista, Context ctx) {
        this.lista = lista;
        this.ctx = ctx;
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
        View v= LayoutInflater.from(ctx).inflate(R.layout.rand_preparat, parent, false);

        TextView tNume=v.findViewById(R.id.tvNume);
        TextView tC=v.findViewById(R.id.tbCateogorie);
        TextView tP=v.findViewById(R.id.tvPret);

        Preparat p=lista.get(position);

        tNume.setText(p.getNume());
        tC.setText(p.getCategorie());
        tP.setText(String.valueOf(p.getPret()));
        return v;
    }
}
