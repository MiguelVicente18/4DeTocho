package com.example.a4detocho;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Toast;

public class ListViewImagenes extends Fragment implements AdapterView.OnItemClickListener, View.OnClickListener {

    String deportescomenta[] = {"uno","dos","tres","cuatro","cinco","seis","siete","ocho","nueve","diez"};

    String deporteslista[]  = {"miku","asuna","marinchibi","mai","lentitos","kurumi","itachi","blanquita","bachira","momo"};

    int deporteimagenes[] = {R.drawable.miku, R.drawable.asuna, R.drawable.marinchibi, R.drawable.mai
            , R.drawable.lentitos, R.drawable.kurumi, R.drawable.itachi, R.drawable.blanquita, R.drawable.bachira,
            R.drawable.momo};

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_list_view_imagenes, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        ListView listView = view.findViewById(R.id.vistita);
        Button butoncitoR = view.findViewById(R.id.botonRV);
        butoncitoR.setOnClickListener(this);
        listView.setOnItemClickListener(this);

        Adaptatito adaptadorcito = new Adaptatito(getActivity().getApplication(), deportescomenta,deporteslista,deporteimagenes);

        listView.setAdapter(adaptadorcito);
    }

    @Override
    public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
        Toast.makeText(getContext(), String.valueOf(i + 1), Toast.LENGTH_SHORT).show();

    }

    @Override
    public void onClick(View view) {
        String cadenita = ((Button)view).getText().toString();
        if(cadenita.equalsIgnoreCase("regresar al menu principal")){
            Navigation.findNavController(view).navigate(R.id.menuPrincipal);
        }
    }
}