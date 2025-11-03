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

public class multiplicacion extends Fragment implements View.OnClickListener {
    EditText num1, num2;
    TextView vistita1;
    private ImageView ivMultiAnim;
    private ObjectAnimator animatorx;
    private long animationduration = 1000;


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_multiplicacion, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        Button btncalcuMu, btnRegresarMPM, btnSM, btnRM, btnMM, btnDM;

        num1 = view.findViewById(R.id.numeritoCal5);
        num2 = view.findViewById(R.id.numeritoCal6);
        vistita1 = view.findViewById(R.id.resultadoMulti);
        btncalcuMu = view.findViewById(R.id.calcularMulti);
        btnRegresarMPM = view.findViewById(R.id.regresarMenuMM);
        btnSM = view.findViewById(R.id.sumita2);
        btnRM = view.findViewById(R.id.restita2);
        btnMM = view.findViewById(R.id.multi2);
        btnDM = view.findViewById(R.id.divi2);
        ivMultiAnim = view.findViewById(R.id.ivMultiAnim);
        btnSM.setOnClickListener(this);
        btnRM.setOnClickListener(this);
        btnMM.setOnClickListener(this);
        btnDM.setOnClickListener(this);
        btnRegresarMPM.setOnClickListener(this);
        btncalcuMu.setOnClickListener(this);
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
            vistita1.setText("La Multiplicación es: " + objetito.multi());
            animatorx = ObjectAnimator.ofFloat(ivMultiAnim,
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
            }Navigation.findNavController(view).navigate(R.id.action_multiplicacion_to_calcuadorasuprema);
        }else if (cadenita.equalsIgnoreCase("-")){
            if (animatorx != null && animatorx.isRunning()) {
                animatorx.cancel();
            }Navigation.findNavController(view).navigate(R.id.action_multiplicacion_to_resta2);
        }else if (cadenita.equalsIgnoreCase("/")){
            if (animatorx != null && animatorx.isRunning()) {
                animatorx.cancel();
            } Navigation.findNavController(view).navigate(R.id.action_multiplicacion_to_division);
        }
    }
}