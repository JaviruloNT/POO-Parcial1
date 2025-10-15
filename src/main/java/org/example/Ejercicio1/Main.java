package org.example.Ejercicio1;

import java.util.ArrayList;
import java.util.List;

public class Main {
    static void main() {
        List<Inmueble> inmuebles = new ArrayList<>();
        inmuebles.add(new Casa(1500,50,100));
        inmuebles.add(new Departamento(1000,40,5000));
        inmuebles.add(new Local(2500,100));

        for (Inmueble i : inmuebles) {
            // Imprimir inmueble con precio de alquiler
            System.out.println(i);
        }
    }
}
