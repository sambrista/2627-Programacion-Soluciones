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

    public void insertarLibro() {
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

    public void buscarLibro() {
        String isbn = vista.pedirCadena("Introduce ISBN a buscar: ");
        Libro libro = biblioteca.buscarLibro(isbn);
        if (libro != null) {
            this.vista.mostrarCadena(libro.toString());
        } else {
            this.vista.mostrarCadena("Libro no encontrado");
        }

    }

    public void listarLibros() {
        Libro[] libros = this.biblioteca.getLibros();

        //if(this.biblioteca.getNumLibros()==0){
        if (libros.length == 0) {
            this.vista.mostrarCadena("La biblioteca no tiene libros registrados. ");
        } else {
            for (int i = 0; i < libros.length; i++) {
                if (libros[i] != null)
                    this.vista.mostrarCadena(libros[i].toString());
            }
        }
    }

    public void modificarLibro() {
        String isbn = this.vista.pedirCadena("ISBN del libro que quieres modificar: ");
        Libro libro = this.biblioteca.buscarLibro(isbn);

        if(libro == null){
            this.vista.mostrarCadena("Libro no encontrado en la biblioteca");
        }else{
            String tituloNuevo = this.vista.pedirCadena("Titulo actual: "+libro.getTitulo()+" Nuevo titulo: ");
            String autorNuevo = this.vista.pedirCadena("Autor actual: "+libro.getAutor()+" Nuevo autor: ");
            Libro libroActualizado = new Libro (libro.getIsbn(),tituloNuevo,autorNuevo);

            if(biblioteca.modificarLibro(libroActualizado)){
                this.vista.mostrarCadena("Libro actualizado correctamente.");
            }else{
                this.vista.mostrarCadena("El libro no se ha podido actualizar");
            }
        }



        
    }
}
