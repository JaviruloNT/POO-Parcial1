package org.example.Ejercicio1;

public class Departamento extends Inmueble {
    private int valorExpensas;

    public Departamento(int precioMetroCuadrado, int metrosCuadrados, int valorExpensas) {
        super(precioMetroCuadrado,metrosCuadrados);
        this.valorExpensas = valorExpensas;
    }

    @Override
    public int calcularPrecioAlquiler() {
        return super.calcularPrecioAlquiler() + valorExpensas;
    }

    @Override
    public String toString() {
        return "Departamento{" +
                "precioMetroCuadrado=" + super.getPrecioMetroCuadrado() +
                ", metrosCuadrados=" + super.getMetrosCuadrados() +
                ", valorExpensas=" + valorExpensas +
                ", precioAlquiler=" + this.calcularPrecioAlquiler() +
                '}';
    }
}
