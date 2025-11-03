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
import android.widget.ArrayAdapter;
import android.widget.ListView;

import java.util.ArrayList;

public class MenuPrincipal extends Fragment implements AdapterView.OnItemClickListener {

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_menu_principal, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        ListView listita;
        ArrayList<String> retornaditos = new ArrayList<>();
        Basurita actividaditas;

        listita = view.findViewById(R.id.menuPrincipal);
        actividaditas = new Basurita();
        retornaditos = actividaditas.regresa();

        listita.setOnItemClickListener(this);
        ArrayAdapter<String> adaptatito = new ArrayAdapter<>(requireContext(), android.R.layout.simple_spinner_dropdown_item, retornaditos);
        listita.setAdapter(adaptatito);
    }


    @Override
    public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
        if(position == 0){
            Navigation.findNavController(view).navigate(R.id.animaciones);
        }else if(position == 1){
            Navigation.findNavController(view).navigate(R.id.calculadoramultiplicadora);
        } else if (position == 2) {
            Navigation.findNavController(view).navigate(R.id.calcuadorasuprema);
        } else if (position == 3) {
            Navigation.findNavController(view).navigate(R.id.listViewImagenes);
        } else if (position == 4) {
            Navigation.findNavController(view).navigate(R.id.menucitoButones);
        }
    }
}