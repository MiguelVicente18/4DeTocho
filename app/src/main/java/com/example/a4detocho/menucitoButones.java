package com.example.a4detocho;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;

import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.Toast;

public class menucitoButones extends Fragment implements View.OnClickListener {


    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setHasOptionsMenu(true);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_menucito_butones, container, false);
    }

    @Override
    public void onCreateOptionsMenu(@NonNull Menu menu, @NonNull MenuInflater inflater) {
        getActivity().getMenuInflater().inflate(R.menu.menucito,menu);
        super.onCreateOptionsMenu(menu,inflater);
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if(item.getItemId() == R.id.sumitaMenucito){
            Toast.makeText(getContext(), "Click en al Sumita :)", Toast.LENGTH_SHORT).show();
        } else if (item.getItemId() == R.id.restitaMenucito) {
            Toast.makeText(getContext(), "Click en la Restita :)", Toast.LENGTH_SHORT).show();
        } else if (item.getItemId() == R.id.listito) {
            Toast.makeText(getContext(), "Click en Estoy Listo :)", Toast.LENGTH_SHORT).show();
        } else if (item.getItemId() == R.id.tachecito) {
            Toast.makeText(getContext(), "Click en No estoy Listo", Toast.LENGTH_SHORT).show();
        }
        return super.onOptionsItemSelected(item);
    }


    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        Button butoncitoMenu;

        butoncitoMenu = view.findViewById(R.id.regreMenuBut);
        butoncitoMenu.setOnClickListener(this);
    }

    @Override
    public void onClick(View view) {
        String cadenita = ((Button)view).getText().toString();

        if(cadenita.equalsIgnoreCase("Regresar al menu")){
            Navigation.findNavController(view).navigate(R.id.menuPrincipal);
        }
    }
}