package org.example.Ejercicio1;

public class Local extends Inmueble {
    public Local(int precioMetroCuadrado, int metrosCuadrados) {
        super(precioMetroCuadrado,metrosCuadrados);
    }

    @Override
    public int calcularPrecioAlquiler() {
        return super.calcularPrecioAlquiler();
    }

    @Override
    public String toString() {
        return "Local{" +
                "precioMetroCuadrado=" + super.getPrecioMetroCuadrado() +
                ", metrosCuadrados=" + super.getMetrosCuadrados() +
                ", precioAlquiler=" + this.calcularPrecioAlquiler() +
                '}';
    }
}
