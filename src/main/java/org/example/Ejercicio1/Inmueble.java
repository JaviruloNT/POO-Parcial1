package org.example.Ejercicio1;

public abstract class Inmueble {
    private int precioMetroCuadrado;
    private int metrosCuadrados;

    public Inmueble(int precioMetroCuadrado, int metrosCuadrados) {
        this.precioMetroCuadrado = precioMetroCuadrado;
        this.metrosCuadrados = metrosCuadrados;
    }

    public int getMetrosCuadrados() {
        return metrosCuadrados;
    }

    public int getPrecioMetroCuadrado() {
        return precioMetroCuadrado;
    }

    public void setMetrosCuadrados(int metrosCuadrados) {
        this.metrosCuadrados = metrosCuadrados;
    }

    public void setPrecioMetroCuadrado(int precioMetroCuadrado) {
        this.precioMetroCuadrado = precioMetroCuadrado;
    }

    public int calcularPrecioAlquiler() {
        return precioMetroCuadrado * metrosCuadrados;
    }

    @Override
    public String toString() {
        return "Inmueble{" +
                "precioMetroCuadrado=" + precioMetroCuadrado +
                ", metrosCuadrados=" + metrosCuadrados +
                ", precioAlquiler=" + this.calcularPrecioAlquiler() +
                '}';
    }
}
