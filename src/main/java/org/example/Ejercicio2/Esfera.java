package org.example.Ejercicio2;

public class Esfera implements Solido {
    private double radio;
    public Esfera(double radio) {
        this.radio = radio;
    }

    @Override
    public double calcularSuperficie() {
        return 4 * Math.PI * Math.pow(radio,2);
    }

    @Override
    public String toString() {
        return "Esfera{" +
                "radio=" + radio +
                ", superficie=" + this.calcularSuperficie() +
                '}';
    }
}
