package model;

import java.util.Scanner;

public class Main {
    private Scanner sc = new Scanner(System.in);
    private Biblioteca biblioteca = new Biblioteca("Municipal", 50);

    public void main() {
        String opcion;
        do {
            System.out.println("\n*** BIBLIOTECA ***");
            System.out.println("1. Insertar libro");
            System.out.println("0. Salir");
            System.out.print("Opción: ");
            opcion = this.sc.nextLine();

            switch (opcion) {
                case "1":
                    insertarLibro();
                    break;
                case "0":
                    System.out.println("Hasta pronto");
                    break;
                default:
                    System.out.println("Opción no válida");
                    break;
            }
        } while (!opcion.equals("0"));
    }

    public void insertarLibro() {
        System.out.print("ISBN: ");
        String isbn = this.sc.nextLine();
        System.out.print("Título: ");
        String titulo = this.sc.nextLine();
        System.out.print("Autor: ");
        String autor = this.sc.nextLine();

        Libro libro = new Libro(isbn, titulo, autor);
        boolean registrado = this.biblioteca.insertarLibro(libro);

        if (registrado) {
            System.out.println("Libro registrado correctamente");
        } else {
            System.out.println("No se ha podido registrar el libro");
        }
    }
}