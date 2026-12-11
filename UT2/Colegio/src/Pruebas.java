import java.util.Scanner;

public class Pruebas {
    public void main() {

        Estudiante e1 = null;
        Estudiante e2 = new Estudiante();
        Estudiante e3 = new Estudiante("25896325X", "Pedro", "957896589", "pedro@gmail.com", 25);
        Estudiante e4 = new Estudiante("7897897T", "Ana", "957363636", "pedro@gmail.com", 28);
        Estudiante e5 = new Estudiante("12312312X", "Lucía", "666123145", "lucia30@gmail.com", 30);
        Estudiante e6 = new Estudiante("11112222T", "Juan", "777897897", "juanini@gmail.com", 18);


        Grupo g1 = new Grupo("DAM1-A", 30);
        System.out.println("\nINSERTANDO ALUMNOS");
        g1.insertar(e5);

        System.out.println("\nDEBE INSERTARSE BIEN");
        // Debe insertarse bien
        if (g1.insertar(e3)) {
            System.out.println("Insertado correctamente");
        } else {
            System.out.println("No se ha podido insertar");
        }

        System.out.println("\nBUSCANDO A PEDRO POR DNI");
        System.out.println(g1.buscarPorDni("25896325X"));

        System.out.println("\nNO DEBE INSERTARSE POR SER NULL");
        // Debe fallar por estar vacío
        if (g1.insertar(e1)) {
            System.out.println("Insertado correctamente");
        } else {
            System.out.println("No se ha podido insertar");
        }

        System.out.println("\nNO DEBE INSERTARSE POR ESTAR REPETIDO");
        // Debe fallar porque ya está insertado
        if (g1.insertar(e3)) {
            System.out.println("Insertado correctamente");
        } else {
            System.out.println("No se ha podido insertar");
        }

        // Pedir datos del alumno que queremos acutalizar
        g1.insertar(e6);
        System.out.println("\nDEBE HABER 3 ALUMNOS:");
        System.out.println(g1);

        System.out.println("\nACTUALIZANDO LOS DATOS DE PEDRO");
        Estudiante eActualizado = new Estudiante("25896325X", "Pedro", "666878988", "pedro_27@gmail.com", 26);
        if (g1.actualizarEstudiante(eActualizado)) {
            System.out.println("Estudiante actualizado");
        } else {
            System.out.println("No se ha podido actualizar");
        }
        System.out.println("DEBE FALLAR AL ACTUALIZAR ESTUDIANTE QUE NO ES DEL GRUPO");
        Estudiante eNuevo = new Estudiante("00000000Q", "Tadeo", "555584548", "tadeo@gmail.com", 80);
        if (g1.actualizarEstudiante(eNuevo)) {
            System.out.println("Estudiante actualizado");
        } else {
            System.out.println("No se ha podido actualizar");
        }

        System.out.println("DEBE FALLAR AL INTENTAR ACTUALIZAR NULL");
        if (g1.actualizarEstudiante(null)) {
            System.out.println("Estudiante actualizado");
        } else {
            System.out.println("No se ha podido actualizar");
        }
        System.out.println(g1);
        System.out.println("\nPONERLE 18 AÑOS A LUCÍA");
        // Quiero ponerle 18 años a Lucia
        Estudiante lucia = g1.buscarPorDni("12312312X");
        lucia.setEdad(18);


        System.out.println(g1);
        System.out.println("BORRANDO A LUCÍA");
        g1.borrarEstudiante(lucia);
        System.out.println(g1);

        System.out.println("DEBE FALLAR AL BORRAR ESTUDIANTE QUE NO ES DEL GRUPO");
        if (g1.actualizarEstudiante(eNuevo)) {
            System.out.println("Estudiante actualizado");
        } else {
            System.out.println("No se ha podido actualizar");
        }

        System.out.println("DEBE FALLAR AL INTENTAR BORRAR NULL");
        if (g1.actualizarEstudiante(null)) {
            System.out.println("Estudiante actualizado");
        } else {
            System.out.println("No se ha podido actualizar");
        }

        Estudiante estudiantePedido = pideEstudiante();
        g1.insertar(estudiantePedido);
        System.out.println(g1);
    }

    private Estudiante pideEstudiante() {
        Scanner sc = new Scanner(System.in);
        String dni;
        System.out.print("Introduce el dni del alumno: ");
        dni = sc.nextLine();
        String nombre;
        System.out.print("Introduce el nombre del alumno: ");
        nombre = sc.nextLine();
        String email;
        System.out.print("Introduce el email del alumno: ");
        email = sc.nextLine();
        String telefono;
        System.out.print("Introduce el telefono del alumno: ");
        telefono = sc.nextLine();
        int edad;
        System.out.print("Introduce la edad del alumno: ");
        edad = sc.nextInt();
        Estudiante estudiantePedido = new Estudiante(dni, nombre, email, telefono, edad);
        return estudiantePedido;
    }

}
