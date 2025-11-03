package com.example.a4detocho;

import android.animation.AnimatorListenerAdapter;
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

public class division extends Fragment implements View.OnClickListener {

    EditText num1, num2;
    TextView vistita1;
    private ImageView ivDiviAnim;
    private ObjectAnimator animatorx;
    private long animationduration = 1000;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_division, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        Button btncalcuDi, btnRegresarMPD, btnSD, btnRD, btnMD, btnDD;

        num1 = view.findViewById(R.id.numeritoCal7);
        num2 = view.findViewById(R.id.numeritoCal8);
        vistita1 = view.findViewById(R.id.resultadoDivi);
        btncalcuDi = view.findViewById(R.id.calcularDivi);
        btnRegresarMPD = view.findViewById(R.id.regresarMenuD);
        btnSD = view.findViewById(R.id.sumita3);
        btnRD = view.findViewById(R.id.restita3);
        btnMD = view.findViewById(R.id.multi3);
        btnDD = view.findViewById(R.id.divi3);
        ivDiviAnim = view.findViewById(R.id.ivDiviAnim);
        btnSD.setOnClickListener(this);
        btnRD.setOnClickListener(this);
        btnMD.setOnClickListener(this);
        btnDD.setOnClickListener(this);
        btnRegresarMPD.setOnClickListener(this);
        btncalcuDi.setOnClickListener(this);
    }

    @Override
    public void onClick(View view) {
        String cadenita = ((Button)view).getText().toString();
        if(cadenita.equalsIgnoreCase("resultado")){
            String texto = num1.getText().toString();
            int numeritoIngresado = Integer.parseInt(texto);
            String texto2 = num2.getText().toString();
            int numeritoIngresado2 = Integer.parseInt(texto2);
            Clasesita objetito = new Clasesita();
            objetito.setNumerito(numeritoIngresado);
            objetito.setNumerito2(numeritoIngresado2);
            vistita1.setText("La División es: " + objetito.divi());
            animatorx = ObjectAnimator.ofFloat(ivDiviAnim,
                    "x", 0f, 600f);

            animatorx.setDuration(animationduration);

            animatorx.setRepeatCount(ObjectAnimator.INFINITE);
            animatorx.setRepeatMode(ObjectAnimator.REVERSE);

            AnimatorSet animatorSetbucle = new AnimatorSet();
            animatorSetbucle.play(animatorx);
            animatorSetbucle.addListener(new AnimatorListenerAdapter() {
            });
            animatorSetbucle.start();
        }else if (cadenita.equalsIgnoreCase("regresar al menu principal")){
            if (animatorx != null && animatorx.isRunning()) {
                animatorx.cancel();
            }Navigation.findNavController(view).navigate(R.id.menuPrincipal);
        }else if (cadenita.equalsIgnoreCase("+")){
            if (animatorx != null && animatorx.isRunning()) {
                animatorx.cancel();
            }Navigation.findNavController(view).navigate(R.id.action_division_to_calcuadorasuprema);
        }else if (cadenita.equalsIgnoreCase("-")){
            if (animatorx != null && animatorx.isRunning()) {
                animatorx.cancel();
            } Navigation.findNavController(view).navigate(R.id.action_division_to_resta);
        }else if (cadenita.equalsIgnoreCase("*")){
            if (animatorx != null && animatorx.isRunning()) {
                animatorx.cancel();
            }Navigation.findNavController(view).navigate(R.id.action_division_to_multiplicacion);
        }
}}