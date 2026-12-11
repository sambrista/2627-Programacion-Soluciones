/**
 * Representa a un estudiante con sus datos personales y un número secreto aleatorio.
 */
public class Estudiante {
    //Atributos de la clase Estudiante
    private String dni;
    private String nombre;
    private String telefono;
    private String email;
    private int edad;
    private int numSecreto;

    //Comportamiento de la clase Estudiante

    /**
     * Constructor por defecto, inicializa el número secreto a un valor aleatorio entre 0 y 10
     */
    public Estudiante() {
        this.numSecreto = (int) (Math.random() * (10 + 1));
    }

    /**
     * Constructor con dos parámetros
     *
     * @param dni    : Identificador único del estudiante
     * @param nombre : Nombre del estudiante
     */
    public Estudiante(String dni, String nombre) {
        this.dni = dni;
        this.nombre = nombre;
        this.numSecreto = (int) (Math.random() * (10 + 1));
    }

    /**
     * Constructor con cinco parámetros (con todo el equipo)
     *
     * @param dni      : Identificador único del estudiante
     * @param nombre   : Nombre del estudiante
     * @param telefono : Teléfono del estudiante
     * @param email    : Email del estudiante
     * @param edad     : Edad del estudiante
     */
    public Estudiante(String dni, String nombre, String telefono, String email, int edad) {
        this.dni = dni;
        this.nombre = nombre;
        this.telefono = telefono;
        this.email = email;
        this.edad = edad;
        this.numSecreto = (int) (Math.random() * (10 + 1));
    }

    /**
     * Actualiza el DNI del estudiante
     *
     * @param dni identificador único del estudiante para actualizar
     */
    public void setDni(String dni) {
        this.dni = dni;
    }

    /**
     * Actualiza el nombre del estudiante.
     *
     * @param nombre nuevo nombre
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Actualiza el teléfono si no es nulo ni está vacío.
     *
     * @param telefono nuevo teléfono
     */
    public void setTelefono(String telefono) {
        if (telefono != null && !telefono.isEmpty())
            this.telefono = telefono;
    }

    /**
     * Recibe un correo electrónico, pero actualmente no modifica el estudiante.
     *
     * @param email correo electrónico propuesto
     */
    public void setEmail(String email) {


    }

    /**
     * Actualiza la edad si no es negativa.
     *
     * @param edad nueva edad
     */
    public void setEdad(int edad) {
        if (edad >= 0)
            this.edad = edad;
    }

    /**
     * Devuelve el DNI del estudiante.
     *
     * @return DNI del estudiante
     */
    public String getDni() {
        return this.dni;
    }

    /**
     * Devuelve el nombre del estudiante.
     *
     * @return nombre del estudiante
     */
    public String getNombre() {
        return this.nombre;
    }

    /**
     * Devuelve el teléfono del estudiante.
     *
     * @return teléfono del estudiante
     */
    public String getTelefono() {
        return this.telefono;
    }

    /**
     * Devuelve el correo electrónico del estudiante.
     *
     * @return correo electrónico del estudiante
     */
    public String getEmail() {
        return this.email;
    }

    /**
     * Devuelve la edad del estudiante.
     *
     * @return edad del estudiante
     */
    public int getEdad() {
        return this.edad;
    }


    /**
     * Devuelve una cadena con los datos del estudiante correctamente formateados
     *
     * @return cadena con los datos del estudiante
     */
    public String toString() {
        String cadena = "Nombre: " + this.nombre + " | ";
        cadena = cadena + "DNI: " + this.dni + " | ";
        cadena += "Telefono: " + this.telefono + " | ";
        cadena += "Email: " + this.email + " | ";
        cadena += "Edad: " + this.edad + " | ";
        cadena += "NumeroSecreto: " + this.numSecreto;
        return cadena;
    }

    /**
     * Compara dos objetos Estudiante mediante su DNI (dos estudiantes son iguales si tienen el mismo DNI)
     *
     * @param obj la referencia del objeto con la que comparar
     * @return true si los dos objetos son iguales, false en caso contrario
     */
    public boolean equals(Object obj) {
        boolean sonIguales = false;

        if (obj != null && obj instanceof Estudiante) {
            Estudiante auxiliar = (Estudiante) obj;
            if (this.dni.equals(auxiliar.dni)) {
                sonIguales = true;
            }
        }

        return sonIguales;
    }
}
