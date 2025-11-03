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

public class resta extends Fragment implements View.OnClickListener {
    EditText num1, num2;
    TextView vistita1;
    private ImageView ivRestaAnim;
    private ObjectAnimator animatorx;
    private long animationduration = 1000;
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_resta, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        Button btncalcuRe, btnRegresarMPR, btnSR, btnRR, btnMR, btnDR;

        num1 = view.findViewById(R.id.numeritoCal3);
        num2 = view.findViewById(R.id.numeritoCal4);
        vistita1 = view.findViewById(R.id.resultadoResta);
        btncalcuRe = view.findViewById(R.id.calcularResta);
        btnRegresarMPR = view.findViewById(R.id.regresarMenuR);
        btnSR = view.findViewById(R.id.sumita1);
        btnRR = view.findViewById(R.id.restita1);
        btnMR = view.findViewById(R.id.multi1);
        btnDR = view.findViewById(R.id.divi1);
        ivRestaAnim = view.findViewById(R.id.ivRestaAnim);

        btnSR.setOnClickListener(this);
        btnRR.setOnClickListener(this);
        btnMR.setOnClickListener(this);
        btnDR.setOnClickListener(this);
        btnRegresarMPR.setOnClickListener(this);
        btncalcuRe.setOnClickListener(this);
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
            vistita1.setText("La Resta es: " + objetito.restita());
            animatorx = ObjectAnimator.ofFloat(ivRestaAnim,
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
            }Navigation.findNavController(view).navigate(R.id.action_resta_to_calcuadorasuprema2);
        }else if (cadenita.equalsIgnoreCase("*")){
            if (animatorx != null && animatorx.isRunning()) {
                animatorx.cancel();
            }Navigation.findNavController(view).navigate(R.id.action_resta_to_multiplicacion2);
        }else if (cadenita.equalsIgnoreCase("/")){
            if (animatorx != null && animatorx.isRunning()) {
                animatorx.cancel();
            }Navigation.findNavController(view).navigate(R.id.action_resta_to_division2);
        }
    }
}