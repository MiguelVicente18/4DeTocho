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

public class Triple extends Fragment implements View.OnClickListener {
    EditText editatito3;
    TextView textito3;
    private ImageView ivTripleAnim;
    private ObjectAnimator animatorx;
    private long animationduration = 1000;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_triple, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        Button btnCalcuTr, btnRegresarET;

        editatito3 = view.findViewById(R.id.numeritoTriple);
        textito3 = view.findViewById(R.id.resultadoTriple);
        btnCalcuTr = view.findViewById(R.id.calcularTriple);
        btnRegresarET= view.findViewById(R.id.regresarMenuMT);
        ivTripleAnim = view.findViewById(R.id.ivTripleAnim);

        btnRegresarET.setOnClickListener(this);
        btnCalcuTr.setOnClickListener(this);
    }

    @Override
    public void onClick(View view) {
        String cadenita = ((Button)view).getText().toString();
        if(cadenita.equalsIgnoreCase("resultado")){
            String texto = editatito3.getText().toString();
            int numeritoIngresado = Integer.parseInt(texto);
            Clasesita objetito = new Clasesita();
            objetito.setNumerito(numeritoIngresado);
            textito3.setText("El Triple es: " + objetito.numTriple());
            animatorx = ObjectAnimator.ofFloat(ivTripleAnim,
                    "x", ivTripleAnim.getX(), ivTripleAnim.getX() + 150f);

            animatorx.setDuration(animationduration);
            AnimatorSet animatorSetx = new AnimatorSet();
            animatorSetx.play(animatorx);
            animatorSetx.start();
        }else if (cadenita.equalsIgnoreCase("regresar a elecciones anteriores")){
            Navigation.findNavController(view).navigate(R.id.calculadoramultiplicadora);
        }
    }
}