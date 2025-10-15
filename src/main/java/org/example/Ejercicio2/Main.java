package org.example.Ejercicio2;

import java.util.ArrayList;
import java.util.List;

public class Main {
    static void main() {
        List<Solido> solidos = new ArrayList<>();
        //
        solidos.add(new Esfera(5));
        solidos.add(new Cilindro(3,5));
        solidos.add(new Cono(3,5));
        //
        for (Solido s : solidos) {
            // Imprimir solido con su superficie
            System.out.println(s);
        }
    }
}
