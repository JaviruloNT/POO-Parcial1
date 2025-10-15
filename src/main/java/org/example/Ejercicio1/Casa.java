package org.example.Ejercicio1;

public class Casa extends Inmueble {
    private int metroCuadradoTerreno;
    public Casa(int precioMetroCuadrado, int metroCuadradoVivienda, int metroCuadradoTerreno) {
        super(precioMetroCuadrado,metroCuadradoVivienda);
    }
    @Override
    public int calcularPrecioAlquiler() {
        return super.calcularPrecioAlquiler() + (metroCuadradoTerreno * (super.getPrecioMetroCuadrado() / 2));
    }

    @Override
    public String toString() {
        return "Casa{" +
                "precioMetroCuadrado=" + super.getPrecioMetroCuadrado() +
                ", metrosCuadrados=" + super.getMetrosCuadrados() +
                ", metroCuadradoTerreno=" + metroCuadradoTerreno +
                ", precioAlquiler=" + calcularPrecioAlquiler() +
                '}';
    }
}
