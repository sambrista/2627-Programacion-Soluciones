package controlador;

import modelo.Biblioteca;
import modelo.Libro;
import vista.VistaConsola;

public class ControladorBiblioteca {
    private Biblioteca biblioteca;
    private VistaConsola vista;

    public ControladorBiblioteca(Biblioteca biblioteca, VistaConsola vista) {
        this.biblioteca = biblioteca;
        this.vista = vista;
    }

    public void insertarLibro(){
        String isbn = this.vista.pedirCadena("ISBN: ");
        String titulo = this.vista.pedirCadena("Título: ");
        String autor = this.vista.pedirCadena("Autor: ");

        Libro libro = new Libro(isbn, titulo, autor);
        boolean registrado = this.biblioteca.insertarLibro(libro);

        if (registrado) {
            vista.mostrarCadena("Libro registrado correctamente");
        } else {
            vista.mostrarCadena("No se ha podido registrar el libro");
        }
    }
}
