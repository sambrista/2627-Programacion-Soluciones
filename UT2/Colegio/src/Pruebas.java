import java.util.Scanner;

/**
 * Contiene una demostración de las operaciones con estudiantes y grupos.
 */
public class Pruebas {
    /**
     * Ejecuta ejemplos de inserción, búsqueda, actualización y eliminación.
     */
    public void main() {

        // Preparamos estudiantes de ejemplo, incluido uno nulo para comprobar ese caso.
        Estudiante e1 = null;
        Estudiante e2 = new Estudiante();
        Estudiante e3 = new Estudiante("25896325X", "Pedro", "957896589", "pedro@gmail.com", 25);
        Estudiante e4 = new Estudiante("7897897T", "Ana", "957363636", "pedro@gmail.com", 28);
        Estudiante e5 = new Estudiante("12312312X", "Lucía", "666123145", "lucia30@gmail.com", 30);
        Estudiante e6 = new Estudiante("11112222T", "Juan", "777897897", "juanini@gmail.com", 18);


        // Creamos el grupo e insertamos a Lucía y a Pedro.
        Grupo g1 = new Grupo("DAM1-A", 30);

        System.out.println("\nLucía Debe insertarse correctamente");
        // Debe insertarse correctamente
        if (g1.insertar(e5)) {
            System.out.println("Insertado correctamente");
        } else {
            System.out.println("No se ha podido insertar");
        }

        System.out.println("\nPedro Debe insertarse correctamente");
        // Debe insertarse correctamente
        if (g1.insertar(e3)) {
            System.out.println("Insertado correctamente");
        } else {
            System.out.println("No se ha podido insertar");
        }

        // Buscamos a Pedro por su DNI y mostramos el resultado.
        System.out.println("\nBuscando a Pedro por DNI");
        System.out.println(g1.buscarPorDni("25896325X"));

        System.out.println("\nNo debe insertarse porque es null");
        // Debe fallar porque el estudiante es nulo.
        if (g1.insertar(e1)) {
            System.out.println("Insertado correctamente");
        } else {
            System.out.println("No se ha podido insertar");
        }

        System.out.println("\nNo debe insertarse porque está repetido");
        // Debe fallar porque ya está insertado
        if (g1.insertar(e3)) {
            System.out.println("Insertado correctamente");
        } else {
            System.out.println("No se ha podido insertar");
        }

        // Insertamos a Juan y comprobamos que el grupo tiene tres estudiantes.
        System.out.println("\nAl insertar a Juan Debe haber tres estudiantes:");
        g1.insertar(e6);
        System.out.println(g1);

        // Intentamos actualizar los datos de Pedro con un nuevo objeto.
        System.out.println("\nActualizando los datos de Pedro");
        Estudiante eActualizado = new Estudiante("25896325X", "Pedro", "666878988", "pedro_27@gmail.com", 26);
        if (g1.actualizarEstudiante(eActualizado)) {
            System.out.println("Estudiante actualizado");
        } else {
            System.out.println("No se ha podido actualizar");
        }

        // Comprobamos que no se puede actualizar a quien no pertenece al grupo.
        System.out.println("\nDebe fallar al actualizar un estudiante que no es del grupo");
        Estudiante eNuevo = new Estudiante("00000000Q", "Tadeo", "555584548", "tadeo@gmail.com", 80);
        if (g1.actualizarEstudiante(eNuevo)) {
            System.out.println("Estudiante actualizado");
        } else {
            System.out.println("No se ha podido actualizar");
        }

        // Comprobamos que tampoco se puede actualizar un estudiante nulo.
        System.out.println("\nDebe fallar al intentar actualizar un estudiante nulo");
        if (g1.actualizarEstudiante(null)) {
            System.out.println("Estudiante actualizado");
        } else {
            System.out.println("No se ha podido actualizar");
        }
        System.out.println(g1);

        // Buscamos a Lucía y modificamos directamente su edad.
        System.out.println("\nCambiando la edad de Lucía a 18 años");
        Estudiante lucia = g1.buscarPorDni("12312312X");
        lucia.setEdad(18);


        System.out.println(g1);

        // Borramos a Lucía y mostramos el grupo resultante.
        System.out.println("\nBorrando a Lucía");
        if (g1.borrarEstudiante(lucia)) {
            System.out.println("Estudiante borrado");
        } else {
            System.out.println("No se ha podido borrar");
        }
        System.out.println(g1);

        // Intentamos borrar a Tadeo y un estudiante nulo; ambos borrados deben fallar.
        System.out.println("\nDebe fallar al borrar a Tadeo, que no está en el grupo");
        if (g1.borrarEstudiante(eNuevo)) {
            System.out.println("Estudiante borrado");
        } else {
            System.out.println("No se ha podido borrar");
        }

        System.out.println("\nDebe fallar al intentar borrar un estudiante nulo");
        if (g1.borrarEstudiante(null)) {
            System.out.println("Estudiante borrado");
        } else {
            System.out.println("No se ha podido borrar");
        }

        // Repetimos las comprobaciones de actualización tras el borrado.
        System.out.println("\nDebe fallar al actualizar a Tadeo, que no es del grupo");
        if (g1.actualizarEstudiante(eNuevo)) {
            System.out.println("Estudiante actualizado");
        } else {
            System.out.println("No se ha podido actualizar");
        }

        System.out.println("\nDebe fallar al intentar actualizar un estudiante nulo");
        if (g1.actualizarEstudiante(null)) {
            System.out.println("Estudiante actualizado");
        } else {
            System.out.println("No se ha podido actualizar");
        }

        System.out.println("\nPedimos un estudiante por teclado y lo insertamos");
        // Pedimos un estudiante al usuario, intentamos insertarlo y mostramos el grupo.
        Estudiante estudiante = pideEstudiante();
        if (g1.insertar(estudiante)) {
            System.out.println("Estudiante insertado correctamente");
        } else {
            System.out.println("No se ha podido insertar el estudiante");
        }
        System.out.println(g1);
    }

    /**
     * Pide los datos de un estudiante y crea el objeto correspondiente.
     *
     * @return estudiante creado con los datos introducidos
     */
    private Estudiante pideEstudiante() {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Introduce el DNI del estudiante: ");
        String dni = scanner.nextLine();
        System.out.print("Introduce el nombre del estudiante: ");
        String nombre = scanner.nextLine();
        System.out.print("Introduce el teléfono del estudiante: ");
        String telefono = scanner.nextLine();
        System.out.print("Introduce el correo electrónico del estudiante: ");
        String email = scanner.nextLine();
        System.out.print("Introduce la edad del estudiante: ");
        int edad = scanner.nextInt();

        return new Estudiante(dni, nombre, telefono, email, edad);
    }

}
