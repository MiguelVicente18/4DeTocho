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

public class suma extends Fragment implements View.OnClickListener {

    EditText num1, num2;
    TextView vistita1;
    private ImageView ivSumaAnim;
    private ObjectAnimator animatorx;
    private long animationduration = 1000;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_suma, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        Button btncalcuSu, btnRegresarMPS, btnSS, btnRS, btnMS, btnDS;

        num1 = view.findViewById(R.id.numeritoCal1);
        num2 = view.findViewById(R.id.numeritoCal2);
        vistita1 = view.findViewById(R.id.resultadoSuma);
        btncalcuSu = view.findViewById(R.id.calcularSuma);
        btnRegresarMPS = view.findViewById(R.id.regresarMenuS);
        btnSS = view.findViewById(R.id.sumita0);
        btnRS = view.findViewById(R.id.restita0);
        btnMS = view.findViewById(R.id.multi0);
        btnDS = view.findViewById(R.id.divi0);
        ivSumaAnim = view.findViewById(R.id.ivSumaAnim);
        btnSS.setOnClickListener(this);
        btnRS.setOnClickListener(this);
        btnMS.setOnClickListener(this);
        btnDS.setOnClickListener(this);
        btnRegresarMPS.setOnClickListener(this);
        btncalcuSu.setOnClickListener(this);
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
            vistita1.setText("La Suma es: " + objetito.sumita());
            animatorx = ObjectAnimator.ofFloat(ivSumaAnim,
                    "x", 0f, 400f);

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
                animatorx.cancel(); // Detiene la animación inmediatamente
            }Navigation.findNavController(view).navigate(R.id.menuPrincipal);
        }else if (cadenita.equalsIgnoreCase("-")){
            if (animatorx != null && animatorx.isRunning()) {
                animatorx.cancel(); // Detiene la animación inmediatamente
            }Navigation.findNavController(view).navigate(R.id.action_calcuadorasuprema_to_resta3);
        }else if (cadenita.equalsIgnoreCase("*")){
            if (animatorx != null && animatorx.isRunning()) {
                animatorx.cancel(); // Detiene la animación inmediatamente
            }Navigation.findNavController(view).navigate(R.id.action_calcuadorasuprema_to_multiplicacion3);
        }else if (cadenita.equalsIgnoreCase("/")){
            if (animatorx != null && animatorx.isRunning()) {
                animatorx.cancel(); // Detiene la animación inmediatamente
            }Navigation.findNavController(view).navigate(R.id.action_calcuadorasuprema_to_division2);
        }
    }
}