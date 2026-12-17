package vista;

import java.util.InputMismatchException;
import java.util.Scanner;

public class VistaConsola {
    private Scanner sc = new Scanner(System.in);

    public String pedirCadena(String mensaje) {
        System.out.print(mensaje);
        return this.sc.nextLine();
    }

    public void mostrarCadena(String mensaje) {
        System.out.println(mensaje);
    }

    public int pedirEntero(String mensaje) {
        int numero = 0;
        boolean valido = false;

        do {
            System.out.print(mensaje);
            try {
                numero = this.sc.nextInt();
                valido = true;
            } catch (InputMismatchException e) {
                this.mostrarCadena("Introduce un número entero válido.");
            }
            this.sc.nextLine();
        } while (!valido);

        return numero;
    }

    public double pedirDouble(String mensaje) {
        double numero = 0;
        boolean valido = false;

        do {
            System.out.print(mensaje);
            try {
                numero = this.sc.nextDouble();
                valido = true;
            } catch (InputMismatchException e) {
                this.mostrarCadena("Introduce un número decimal válido.");
            }
            this.sc.nextLine();
        } while (!valido);

        return numero;
    }

    public int mostrarMenu(){
        int opcion;
        this.mostrarCadena("\n*** BIBLIOTECA ***");
        this.mostrarCadena("1. Insertar libro");
        this.mostrarCadena("2. Buscar libro");
        this.mostrarCadena("3. Listar libros");
        this.mostrarCadena("4. Modificar libro");
        this.mostrarCadena("5. Eliminar libro");
        this.mostrarCadena("6. Prestar libro");
        this.mostrarCadena("7. Devolver libro");
        this.mostrarCadena("0. Salir");

        opcion = this.pedirEntero("Opción: ");
        return opcion;
    }

}
