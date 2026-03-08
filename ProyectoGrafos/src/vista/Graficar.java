package vista;

import logica.LGrafo;

public class Graficar {

    public static void graficar(LGrafo grafo) {
        System.out.println("\n===== GRAFO =====");
        grafo.mostrarGrafo();
        System.out.println("=================\n");
    }
}