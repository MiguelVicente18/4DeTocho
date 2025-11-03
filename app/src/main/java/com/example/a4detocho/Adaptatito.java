package com.example.a4detocho;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

public class Adaptatito extends BaseAdapter {

    Context contexto;
    String listaDeportes [];
    String listaComentar [];
    int listaimagenes[];
    LayoutInflater inflater;


    public Adaptatito(Context contexto, String[] listaDeportes, String[] listaComentar, int[] listaimagenes) {
        this.contexto = contexto;
        this.listaDeportes = listaDeportes;
        this.listaComentar = listaComentar;
        this.listaimagenes = listaimagenes;
        this.inflater = LayoutInflater.from(contexto);
    }

    @Override
    public int getCount() {
        return listaComentar.length;
    }

    @Override
    public Object getItem(int i) {
        return null;
    }

    @Override
    public long getItemId(int i) {
        return 0;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        convertView = inflater.inflate(R.layout.basurita,null);

        TextView textView = convertView.findViewById(R.id.textview);
        TextView textView2 = convertView.findViewById(R.id.textview2);
        ImageView deporteImg = convertView.findViewById(R.id.imageicon);

        textView.setText(listaDeportes[position]);
        textView2.setText(listaComentar[position]);
        deporteImg.setImageResource(listaimagenes[position]);

        return convertView;
    }
}
