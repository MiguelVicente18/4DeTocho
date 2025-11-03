package com.example.a4detocho;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

public class Cuadruple extends Fragment implements View.OnClickListener {
    EditText editatito4;
    TextView textito4;
    private ImageView ivCuadruAnim;
    private ObjectAnimator animatorx;
    private long animationduration = 1000;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_cuadruple, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        Button btnCalcuCu, btnRegresarEC;

        editatito4 = view.findViewById(R.id.numeritoCuadruple);
        textito4 = view.findViewById(R.id.resultadoCuadruple);
        btnCalcuCu = view.findViewById(R.id.calcularCuadruple);
        btnRegresarEC = view.findViewById(R.id.regresarMenuMC);
        ivCuadruAnim = view.findViewById(R.id.ivCuadruAnim);

        btnRegresarEC.setOnClickListener(this);
        btnCalcuCu.setOnClickListener(this);
    }

    @Override
    public void onClick(View view) {
        String cadenita = ((Button)view).getText().toString();
        if(cadenita.equalsIgnoreCase("resultado")){
            String texto = editatito4.getText().toString();
            int numeritoIngresado = Integer.parseInt(texto);
            Clasesita objetito = new Clasesita();
            objetito.setNumerito(numeritoIngresado);
            textito4.setText("El Cuadruple es: " + objetito.numCuadruple());
            animatorx = ObjectAnimator.ofFloat(ivCuadruAnim,
                    "x", ivCuadruAnim.getX(), ivCuadruAnim.getX() + 150f);

            animatorx.setDuration(animationduration);
            AnimatorSet animatorSetx = new AnimatorSet();
            animatorSetx.play(animatorx);
            animatorSetx.start();
        }else if (cadenita.equalsIgnoreCase("regresar a elecciones anteriores")){
            Navigation.findNavController(view).navigate(R.id.calculadoramultiplicadora);
        }
    }
}