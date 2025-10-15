package org.example.Ejercicio2;

public class Cono implements Solido {
    private double altura;
    private double radio;

    public Cono(double altura, double radio) {
        this.altura = altura;
        this.radio = radio;
    }


    @Override
    public double calcularSuperficie() {
        return Math.PI * Math.pow(radio,2) + Math.PI * radio * Math.sqrt(Math.pow(altura,2) + Math.pow(radio,2));
    }

    @Override
    public String toString() {
        return "Cono{" +
                "altura=" + altura +
                ", radio=" + radio +
                ", superficie=" + this.calcularSuperficie() +
                '}';
    }
}
