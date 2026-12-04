import java.util.Scanner;

public class Pruebas {
    public void main() {

        Estudiante e1 = null;
        Estudiante e2 = new Estudiante();
        Estudiante e3 = new Estudiante("25896325X", "Pedro", "957896589", "pedro@gmail.com", 25);
        Estudiante e4 = new Estudiante("7897897T", "Ana", "957363636", "pedro@gmail.com", 28);


        Grupo g1 = new Grupo("DAM1-A", 30);


        if (g1.insertar(e3)) {
            System.out.println("Insertado correctamente");
        } else {
            System.out.println("No se ha podido insertar");
        }

        System.out.println(g1.buscarPorDni("25896325X"));

        if (g1.insertar(e1)) {
            System.out.println("Insertado correctamente");
        } else {
            System.out.println("No se ha podido insertar");
        }

        if (g1.insertar(e3)) {
            System.out.println("Insertado correctamente");
        } else {
            System.out.println("No se ha podido insertar");
        }


    }


}
