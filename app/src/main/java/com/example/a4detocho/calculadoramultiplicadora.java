package com.example.a4detocho;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

public class calculadoramultiplicadora extends Fragment implements View.OnClickListener {

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_calculadoramultiplicadora, container, false);

    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        Button btnDoble, btnTriple, btnCuadruple, btnRegresarM;

        btnDoble = view.findViewById(R.id.doble);
        btnTriple = view.findViewById(R.id.triple);
        btnCuadruple = view.findViewById(R.id.cuadruple);
        btnRegresarM = view.findViewById(R.id.regresarMenuM);

        btnDoble.setOnClickListener(this);
        btnTriple.setOnClickListener(this);
        btnCuadruple.setOnClickListener(this);
        btnRegresarM.setOnClickListener(this);
    }

    @Override
    public void onClick(View view) {
        String cadenita = ((Button)view).getText().toString();
        if(cadenita.equalsIgnoreCase("doble")){
            Navigation.findNavController(view).navigate(R.id.action_calculadoramultiplicadora_to_doble);
        }else if(cadenita.equalsIgnoreCase("triple")){
            Navigation.findNavController(view).navigate(R.id.action_calculadoramultiplicadora_to_triple);
        }else if(cadenita.equalsIgnoreCase("cuadruple")){
            Navigation.findNavController(view).navigate(R.id.action_calculadoramultiplicadora_to_cuadruple);
        }else if(cadenita.equalsIgnoreCase("regresar al menu")){
            Navigation.findNavController(view).navigate(R.id.menuPrincipal);
        }
    }
}