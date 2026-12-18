package modelo;

public class Biblioteca {
    private String nombre;
    private Libro[] libros;
    private int numLibros;

    public Biblioteca(String nombre, int capacidad) {
        this.nombre = nombre;
        this.libros = new Libro[capacidad];
        this.numLibros = 0;
    }

    public String getNombre() {
        return nombre;
    }

    public Libro[] getLibros() {
        return libros;
    }

    public int getNumLibros() {
        return numLibros;
    }

    /**
     * Busca un libro en el array libros a través de isbn
     *
     * @param isbnBuscado isbn del libro que estoy buscando en el array
     * @return null si no existe el libro en el array, el objeto libro si SÍ existe el libro en el array
     */
    public Libro buscarLibro(String isbnBuscado) {
        Libro encontrado = null;
        for (int i = 0; i < libros.length && encontrado == null; i++) {
            if (this.libros[i] != null && this.libros[i].getIsbn().equals(isbnBuscado)) {
                encontrado = this.libros[i];
            }
        }
        return encontrado;
    }

    /**
     * Busca la posición que ocupa un libro en el array.
     *
     * @param isbnBuscado ISBN del libro que se busca
     * @return posición del libro, o -1 si no existe
     */
    private int buscarPosicionLibro(String isbnBuscado) {
        int posicion = -1;

        for (int i = 0; i < this.libros.length && posicion == -1; i++) {
            if (this.libros[i] != null && this.libros[i].getIsbn().equals(isbnBuscado)) {
                posicion = i;
            }
        }

        return posicion;
    }

    /**
     * Inserta un libro nuevo en la primera posición libre del array si no existe.
     *
     * @param nuevoLibro el nuevo libro que se quiere insertar
     * @return true si lo ha podido insertar, false si no
     */
    public boolean insertarLibro(Libro nuevoLibro) {
        boolean insertado = false;
        if (nuevoLibro != null && nuevoLibro.getIsbn() != null
                && this.numLibros < this.libros.length
                && this.buscarLibro(nuevoLibro.getIsbn()) == null) {
            for (int i = 0; i < this.libros.length && !insertado; i++) {
                if (this.libros[i] == null) {
                    this.libros[i] = nuevoLibro;
                    this.numLibros++;
                    insertado = true;
                }
            }
        }
        return insertado;
    }

    /**
     * Modifica los datos de un libro existente en el array.
     *
     * @param libroActualizado libro con los nuevos datos
     * @return true si lo ha podido modificar, false si no
     */
    public boolean modificarLibro(Libro libroActualizado) {
        boolean modificado = false;

        if (libroActualizado != null) {
            int posicion = buscarPosicionLibro(libroActualizado.getIsbn());

            if (posicion != -1) {
                this.libros[posicion] = libroActualizado;
                modificado = true;
            }
        }

        return modificado;
    }

    /**
     * Elimina los datos de un libro existente en el array.
     *
     * @param libroBorrado libro que se quiere borrar
     * @return true si lo ha podido borrar, false si no
     */
    public boolean borrarLibro(Libro libroBorrado) {
        boolean borrado = false;

        if (libroBorrado != null) {
            int posicion = buscarPosicionLibro(libroBorrado.getIsbn());

            if (posicion != -1) {
                this.libros[posicion] = null;
                borrado = true;
            }
        }

        return borrado;
    }

}
