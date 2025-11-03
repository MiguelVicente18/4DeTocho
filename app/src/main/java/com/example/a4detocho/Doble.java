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

public class Doble extends Fragment implements View.OnClickListener {
    EditText editatito2;
    TextView textito2;
    private ImageView ivDobleAnim;
    private ObjectAnimator animatorx;
    private long animationduration = 1000;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_doble, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        Button btnCalcuDo, btnRegresarED;

        editatito2 = view.findViewById(R.id.numeritoDoble);
        textito2 = view.findViewById(R.id.resultadoDoble);
        btnCalcuDo = view.findViewById(R.id.calcularDoble);
        btnRegresarED = view.findViewById(R.id.regresarMenuM);
        ivDobleAnim = view.findViewById(R.id.ivDobleAnim);

        btnRegresarED.setOnClickListener(this);
        btnCalcuDo.setOnClickListener(this);
    }

    @Override
    public void onClick(View view) {
        String cadenita = ((Button)view).getText().toString();
        if(cadenita.equalsIgnoreCase("resultado")){
            String texto = editatito2.getText().toString();
            int numeritoIngresado = Integer.parseInt(texto);
            Clasesita objetito = new Clasesita();
            objetito.setNumerito(numeritoIngresado);
            textito2.setText("El Doble es: " + objetito.numDoble());

            animatorx = ObjectAnimator.ofFloat(ivDobleAnim,
                    "x", ivDobleAnim.getX(), ivDobleAnim.getX() + 200f);

            animatorx.setDuration(animationduration);
            AnimatorSet animatorSetx = new AnimatorSet();
            animatorSetx.play(animatorx);
            animatorSetx.start();

        }else if (cadenita.equalsIgnoreCase("regresar a elecciones anteriores")){
            Navigation.findNavController(view).navigate(R.id.calculadoramultiplicadora);
        }
    }
}