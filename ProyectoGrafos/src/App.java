
import logica.LGrafo;
import vista.Menu;

public class App {

    public static void main(String[] args) {

        LGrafo grafo = new LGrafo(4);

        grafo.agregarArista(1, 2, "A");
        grafo.agregarArista(1, 3, "B");
        
        grafo.agregarArista(2, 1, "B");
        grafo.agregarArista(2, 4, "A");

        grafo.agregarArista(3, 1, "B");
        grafo.agregarArista(3, 4, "A");

        grafo.agregarArista(4, 2, "A");
        grafo.agregarArista(4, 3, "B");

        Menu menu = new Menu(grafo);
        menu.iniciar();
    }
}