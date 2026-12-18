import controlador.ControladorBiblioteca;
import modelo.Biblioteca;
import modelo.Libro;
import vista.VistaConsola;

import java.util.Scanner;

public class Main {

    private Biblioteca biblioteca = new Biblioteca("Municipal", 50);
    private VistaConsola vista = new VistaConsola();
    private ControladorBiblioteca controlador = new ControladorBiblioteca(biblioteca,vista);

    public void main() {
       int opcion;
        do {
            opcion = vista.mostrarMenu();

            switch (opcion) {
                case 1:
                    controlador.insertarLibro();
                    break;
                case 2:
                    controlador.buscarLibro();
                    break;
                case 3:
                    controlador.listarLibros();
                    break;
                case 4:
                    controlador.modificarLibro();
                    break;
                case 0:
                    System.out.println("Hasta pronto");
                    break;
                default:
                    System.out.println("Opción no válida");
                    break;
            }
        } while (opcion!=0);
    }


}