package logica;

import bean.BGrafo;
import bean.Nodo;

public class LGrafo extends BGrafo {

    public LGrafo(int tamaño) {
        List = new Nodo[tamaño + 1];
    }

    public void agregarArista(int origen, int destino, String simbolo) {
        Nodo nuevo = new Nodo(String.valueOf(destino), 0, simbolo);

        if (List[origen] == null) {
            List[origen] = nuevo;
        } else {
            Nodo aux = List[origen];
            while (aux.getLiga() != null) {
                aux = aux.getLiga();
            }
            aux.setLi(nuevo);
        }
    }

    public void mostrarGrafo() {
        for (int i = 1; i < List.length; i++) {

            System.out.print("Nodo " + i + " -> ");
            Nodo aux = List[i];
            while (aux != null) {
                System.out.print("(" + aux.getArista() + " -> " + aux.getDato() + ") ");
                aux = aux.getLiga();
            }
            System.out.println();
        }
    }

    public boolean validarCadena(String cadena) {

        String[] simbolos = cadena.split(",");
        int actual = 1;
        for (String simbolo : simbolos) {
            simbolo = simbolo.trim();
            Nodo aux = List[actual];
            boolean encontrado = false;

            while (aux != null) {
                if (aux.getArista().equalsIgnoreCase(simbolo)) {
                    actual = Integer.parseInt(aux.getDato());
                    encontrado = true;
                    break;
                }
                aux = aux.getLiga();
            }
            if (!encontrado) {
                return false;
            }
        }
        return actual == 2;
    }
}