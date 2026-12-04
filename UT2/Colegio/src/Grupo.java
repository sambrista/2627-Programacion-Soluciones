public class Grupo {
    private String nombre;
    private int capacidad;
    private Estudiante[] estudiantes;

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


}


