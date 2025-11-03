package com.example.a4detocho;

public class Clasesita {
    private int numerito;
    private int numerito2;

    public void setNumerito(int numerito) {
        this.numerito = numerito;
    }

    public void setNumerito2(int numerito2) {
        this.numerito2 = numerito2;
    }

    public int numDoble(){
        return numerito * 2;
    }

    public int numTriple(){
        return numerito * 3;
    }

    public int numCuadruple(){
        return numerito * 4;
    }

    public int sumita(){
        return numerito + numerito2;
    }
    public int restita(){
        return numerito - numerito2;
    }
    public int multi(){
        return numerito * numerito2;
    }
    public int divi(){
        return numerito / numerito2;
    }
}
