/**
 * Representa un grupo de estudiantes con un nombre y una capacidad limitada.
 */
public class Grupo {
    private String nombre;
    private int capacidad;
    private Estudiante[] estudiantes;

    /**
     * Crea un grupo vacío con el nombre y la capacidad indicados.
     *
     * @param nombre nombre del grupo
     * @param capacidad número máximo de estudiantes
     * @throws NegativeArraySizeException si la capacidad es negativa
     */
    public Grupo(String nombre, int capacidad) {
        this.nombre = nombre;
        this.capacidad = capacidad;
        this.estudiantes = new Estudiante[capacidad];
    }

    /**
     * Metodo que busca un estudiante en el array de estudiantes a través de su
     * dni, si lo encuentra devuelve el objeto estudiante correspondiente, sino
     * devuelve null
     *
     * @param dni dni del estudiante que quiero buscar
     * @return el estudiante si lo ha encontrado o null si no lo ha encontado
     */
    public Estudiante buscarPorDni(String dni) {
        Estudiante encontrado = null;
        for (int i = 0; i < this.estudiantes.length && encontrado == null; i++) {
            //  if(this.estudiantes[i].getDni().equals(dni)){
            if (this.estudiantes[i] != null && dni.equals(this.estudiantes[i].getDni())) {
                encontrado = this.estudiantes[i];
            }
        }
        return encontrado;
    }

    /**
     * Metodo para guardar un estudiante en el array de Estudiantes
     *
     * @param nuevo Estudiante que quiero guardar
     * @return true si se ha podido guardar bien,
     * false si no se ha podido guardar (porque esté repetido o cualquier otro motivo)
     */
    public boolean insertar(Estudiante nuevo) {
        boolean resultado = false;
        //primero, compruebo si el nuevo estudiante trae datos (nuevo!=null)
        //segundo, compruebo si el nuevo estudiante exite ya en el array, usando
        // el metodo de buscarPorDNI
        if (nuevo != null && buscarPorDni(nuevo.getDni()) == null) {

            for (int i = 0; i < this.estudiantes.length && !resultado; i++) {
                if (this.estudiantes[i] == null) {
                    this.estudiantes[i] = nuevo;
                    resultado = true;
                }
            }
        }
        return resultado;
    }

    /**
     * Sustituye un estudiante del grupo por la versión del estudiante recibida.
     *
     * @param estudianteActualizado estudiante con los datos actualizados
     * @return {@code true} si se ha sustituido; {@code false} si no se ha encontrado
     */
    public boolean actualizarEstudiante(Estudiante estudianteActualizado) {
        boolean actualizado = false;
        int posicion = buscarPosicionEstudiante(estudianteActualizado);
        if (posicion != -1) {
            estudiantes[posicion] = estudianteActualizado;
            actualizado = true;
        }
        return actualizado;
    }

    /**
     * Devuelve la representación textual del grupo.
     *
     * @return representación textual del grupo
     */
    public String toString() {
        String cadena = "Grupo " + this.nombre + " (capacidad: " + this.capacidad + ")\n";
        for (int i = 0; i < this.estudiantes.length; i++) {
            if (estudiantes[i] != null) {
                cadena += "- " + estudiantes[i] + "\n";
            }
        }
        return cadena;
    }

    /**
     * Elimina del grupo el estudiante recibido.
     *
     * @param estudianteABorrar estudiante que se desea eliminar
     * @return {@code true} si se ha eliminado; {@code false} si no se ha encontrado
     */
    public boolean borrarEstudiante(Estudiante estudianteABorrar) {
        boolean borrado = false;
        int posicion = buscarPosicionEstudiante(estudianteABorrar);
        if (posicion != -1) {
            this.estudiantes[posicion] = null;
            borrado = true;
        }
        return borrado;
    }

    /**
     * Busca la posición del estudiante recibido.
     *
     * @param estudianteABuscar estudiante que se desea buscar
     * @return posición encontrada o {@code -1} si no existe
     */
    private int buscarPosicionEstudiante(Estudiante estudianteABuscar) {
        int posicion = -1; // Posición inválida
        for (int i = 0; i < this.estudiantes.length && posicion == -1; i++) {
            if (this.estudiantes[i] != null && this.estudiantes[i].equals(estudianteABuscar)) {
                posicion = i;
            }
        }
        return posicion;
    }

}
