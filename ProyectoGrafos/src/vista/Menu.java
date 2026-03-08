package vista;

import java.util.Scanner;
import logica.LGrafo;

public class Menu {

    Scanner sc = new Scanner(System.in);
    LGrafo grafo;

    public Menu(LGrafo grafo) {
        this.grafo = grafo;
    }

    public void iniciar() {

        int op;

        do {

            System.out.println("1. Mostrar Grafo");
            System.out.println("2. Validar Cadena");
            System.out.println("0. Salir");

            op = sc.nextInt();
            sc.nextLine();

            switch (op) {

                case 1:
                    Graficar.graficar(grafo);
                    break;

                case 2:

                    System.out.println("Ingrese cadena (Ej: A,B,A)");
                    String cadena = sc.nextLine();

                    boolean resultado = grafo.validarCadena(cadena);

                    if (resultado) {
                        System.out.println("Cadena Valida");
                    } else {
                        System.out.println("Cadena Invalida");
                    }

                    break;

            }

        } while (op != 0);
    }
}