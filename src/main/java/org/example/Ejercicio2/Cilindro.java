package org.example.Ejercicio2;

public class Cilindro implements Solido {
    private double altura;
    private double radio;

    public Cilindro(double altura, double radio) {
        this.altura = altura;
        this.radio = radio;
    }

    @Override
    public double calcularSuperficie() {
        return 2 * Math.PI * radio * (altura + radio);
    }

    @Override
    public String toString() {
        return "Cilindro{" +
                "altura=" + altura +
                ", radio=" + radio +
                ", superficie=" + this.calcularSuperficie() +
                '}';
    }
}
