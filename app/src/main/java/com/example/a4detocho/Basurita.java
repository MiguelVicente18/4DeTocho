package com.example.a4detocho;

import java.util.ArrayList;

public class Basurita {

    private ArrayList<String> actividades;

    public Basurita(){
        actividades = new ArrayList<>();
        actividades.add("Animaciones");
        actividades.add("Calculadora Multiplicadora");
        actividades.add("Calculadora Suprema");
        actividades.add("List View con Imagenes");
        actividades.add("Menu Con Botones");
    }

    public ArrayList<String> regresa() {
        return actividades;
    }
}
