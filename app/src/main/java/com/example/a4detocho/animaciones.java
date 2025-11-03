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
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.ImageView;

public class animaciones extends Fragment implements View.OnClickListener {

    ImageView ivejexx, ivejeyy, ivalphaa, ivrotationn;
    ImageView ivtodoo, ivbuclee, ivscalee;

    Button btejexx, btejeyy, btalphaa, btrotationn, btnregresarMenuA;
    Button bttodoo, btbuclee, btscalee;

    ObjectAnimator animatorx, animatory, animatoralpha, animatorrotation;

    long animationduration = 1000;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_animaciones, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        ivejexx = view.findViewById(R.id.ivejex);
        ivejeyy = view.findViewById(R.id.ivejey);
        ivalphaa = view.findViewById(R.id.ivalpha);
        ivrotationn = view.findViewById(R.id.ivrotation);
        ivtodoo = view.findViewById(R.id.ivtodo);
        ivbuclee = view.findViewById(R.id.ivbucle);
        ivscalee = view.findViewById(R.id.ivscale);


        btejexx = view.findViewById(R.id.btejex);
        btejexx.setOnClickListener(this);

        btejeyy = view.findViewById(R.id.btejey);
        btejeyy.setOnClickListener(this);

        btalphaa = view.findViewById(R.id.btalpha);
        btalphaa.setOnClickListener(this);

        btrotationn = view.findViewById(R.id.btrotation);
        btrotationn.setOnClickListener(this);

        bttodoo = view.findViewById(R.id.bttodo);
        bttodoo.setOnClickListener(this);

        btbuclee = view.findViewById(R.id.btbucle);
        btbuclee.setOnClickListener(this);

        btscalee = view.findViewById(R.id.btscale);
        btscalee.setOnClickListener(this);

        btnregresarMenuA = view.findViewById(R.id.regresarMenuA);
        btnregresarMenuA.setOnClickListener(this);
    }

    @Override
    public void onClick(View view) {
        String cadenita = ((Button)view).getText().toString();
        if (cadenita.equals("ejex")) {
            animatorx = ObjectAnimator.ofFloat(ivejexx,
                    "x", 0f, 400f);
            animatorx.setDuration(animationduration);
            AnimatorSet animatorSetX = new AnimatorSet();
            animatorSetX.play(animatorx);
            animatorSetX.start();
        } else

        if (cadenita.equals("ejey")) {
            animatory = ObjectAnimator.ofFloat(ivejeyy,
                    "y", 0f, 400f);

            animatory.setDuration(animationduration);
            AnimatorSet animatorSety = new AnimatorSet();
            animatorSety.play(animatory);
            animatorSety.start();
        } else

        if (cadenita.equals("alpha")) {
            animatoralpha = ObjectAnimator.ofFloat(ivalphaa,
                    View.ALPHA, 1.0f, 0.0f);

            animatoralpha.setDuration(animationduration);
            AnimatorSet animatorsetalpha = new AnimatorSet();
            animatorsetalpha.play(animatoralpha);
            animatorsetalpha.start();
        } else

        if (cadenita.equals("rotation")) {
            animatorrotation = ObjectAnimator.ofFloat(ivrotationn,
                    "rotation", 0f, 360f);

            animatorrotation.setDuration(animationduration);
            AnimatorSet animatorSetrotation = new AnimatorSet();
            animatorSetrotation.play(animatorrotation);
            animatorSetrotation.start();
        } else

        if (cadenita.equals("todo")) {
            ObjectAnimator alphaAnim = ObjectAnimator.ofFloat(ivtodoo,
                    View.ALPHA, 1.0f, 0.0f);
            alphaAnim.setDuration(animationduration);

            ObjectAnimator xAnim = ObjectAnimator.ofFloat(ivtodoo,
                    "x", 0f, 500f); // Asumiendo 0f inicial
            xAnim.setDuration(animationduration);

            ObjectAnimator rotAnim = ObjectAnimator.ofFloat(ivtodoo,
                    "rotation", 0f, 360f);
            rotAnim.setDuration(animationduration);

            AnimatorSet animatorSettodo = new AnimatorSet();
            animatorSettodo.playTogether(alphaAnim, xAnim, rotAnim);
            animatorSettodo.start();
        } else

        if (cadenita.equals("buclecito")) {
            animatorx = ObjectAnimator.ofFloat(ivbuclee,
                    "x", 0f, 500f); // Asumiendo 0f inicial

            animatorx.setDuration(animationduration);

            animatorx.setRepeatCount(ObjectAnimator.INFINITE);
            animatorx.setRepeatMode(ObjectAnimator.REVERSE);

            AnimatorSet animatorSetbucle = new AnimatorSet();
            animatorSetbucle.play(animatorx);
            animatorSetbucle.addListener(new AnimatorListenerAdapter() {
            });
            animatorSetbucle.start();
        } else

        if (cadenita.equals("escala")) {
            Animation animationScale;
            animationScale = AnimationUtils.loadAnimation(requireContext(), R.anim.escaladito);
            ivscalee.startAnimation(animationScale);
        } else if (cadenita.equalsIgnoreCase("Regresar al Menu")) {
            Navigation.findNavController(view).navigate(R.id.menuPrincipal);
        }
    }
}