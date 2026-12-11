import java.util.InputMismatchException;
import java.util.Scanner;

public class RecuperacionUT1 {
    private final Scanner sc = new Scanner(System.in);

    public void main() {
        int[] pedidos = new int[7];
        boolean pedidosRellenos = false;
        int opcion;

        do {
            System.out.println("\n*** PEDIDOS SEMANALES ***");
            System.out.println("Dias: 0 = lunes, 1 = martes, ..., 6 = domingo");
            System.out.println("1. Registrar pedidos de la semana");
            System.out.println("2. Comprobar objetivo de un dia");
            System.out.println("3. Contar días sin pedidos");
            System.out.println("4. Buscar el primer dia con pocos pedidos");
            System.out.println("5. Calcular importe semanal");
            System.out.println("0. Salir");
            opcion = leerEntero("Elige una opción: ");

            if (opcion >= 2 && opcion <= 5 && !pedidosRellenos) {
                System.out.println("Primero debes registrar los pedidos.");
            } else {
                switch (opcion) {
                    case 1:
                        rellenaPedidos(pedidos); // EJERCICIO 1
                        pedidosRellenos = true;
                        break;

                    case 2:
                        int dia = leerEntero("Dia de la semana (0-6): ");
                        if (dia >= 0 && dia < pedidos.length) {
                            if (cumpleObjetivo(pedidos[dia], dia)) { // EJERCICIO 2
                                System.out.println("Objetivo cumplido.");
                            } else {
                                System.out.println("Objetivo no cumplido.");
                            }
                        } else {
                            System.out.println("Dia no valido.");
                        }
                        break;

                    case 3:
                        int totalDias = contarDiasSinPedidos(pedidos); // EJERCICIO 3
                        System.out.println("Dias sin pedidos: " + totalDias);
                        break;

                    case 4:
                        int limite = leerEntero("Limite de pedidos: ");
                        int diaEncontrado = buscarDiaBajo(pedidos, limite); // EJERCICIO 4
                        if (diaEncontrado == -1) {
                            System.out.println("No hay días por debajo del limite.");
                        } else {
                            System.out.println("Primer dia encontrado: " + nombreDia(diaEncontrado));
                        }
                        break;

                    case 5:
                        double precio = pideDouble("Precio de cada unidad: ");
                        double importe = calcularImporteSemanal(pedidos, precio); // EJERCICIO 5
                        System.out.printf("Importe semanal: %.2f euros%n", importe);
                        break;

                    case 0:
                        System.out.println("Hasta pronto!");
                        break;

                    default:
                        System.out.println("Opción incorrecta.");
                }
            }
        } while (opcion != 0);
    }

    /** Lee un número entero. Ya implementado. */
    public int leerEntero(String mensaje) {
        int numero = 0;
        boolean valido = false;
        do {
            try {
                System.out.print(mensaje);
                numero = sc.nextInt();
                valido = true;
            } catch (InputMismatchException e) {
                System.out.println("Error: introduce un numero entero.");
                sc.nextLine();
            }
        } while (!valido);
        return numero;
    }

    /** Pide un número real. Ya implementado. */
    public double pideDouble(String mensaje) {
        double numero = 0;
        boolean valido = false;
        do {
            try {
                System.out.print(mensaje);
                numero = sc.nextDouble();
                valido = true;
            } catch (InputMismatchException e) {
                System.out.println("Error: introduce un numero real.");
                sc.nextLine();
            }
        } while (!valido);
        return numero;
    }

    /** Pide un entero comprendido entre minimo y maximo, incluidos. */
    public int pedirEnRango(int minimo, int maximo, String mensaje) {
        int numero;
        do {
            numero = leerEntero(mensaje);
            if (numero < minimo || numero > maximo) {
                System.out.println("Error: introduce un numero entre "
                        + minimo + " y " + maximo + ".");
            }
        } while (numero < minimo || numero > maximo);
        return numero;
    }

    /** Devuelve el nombre del día (0 = lunes, ..., 6 = domingo) o "?" si no es válido. Ya implementado. */
    public String nombreDia(int dia) {
        String nombre;
        switch (dia) {
            case 0: nombre = "lunes"; break;
            case 1: nombre = "martes"; break;
            case 2: nombre = "miércoles"; break;
            case 3: nombre = "jueves"; break;
            case 4: nombre = "viernes"; break;
            case 5: nombre = "sábado"; break;
            case 6: nombre = "domingo"; break;
            default: nombre = "?";
        }
        return nombre;
    }

    /** Calcula una bonificación del 10 % sobre un importe. Ya implementado. */
    public double calcularBonificacion(double importe) {
        return importe * 0.10;
    }

    // ESCRIBE AQUÍ LOS CINCO MÉTODOS DEL EXAMEN.

    public void rellenaPedidos(int[] pedidos) {
        for (int i = 0; i < pedidos.length; i++) {
            pedidos[i] = pedirEnRango(0,100, "Introduce los pedidos del día " + nombreDia(i));
        }
    }

    public boolean cumpleObjetivo(int pedidosDelDia, int dia) {
        boolean loCumple = false;
        if (dia <= 4 && pedidosDelDia >= 50) {
            loCumple = true;
        } else if (dia > 4 && pedidosDelDia >= 30) {
            loCumple = true;
        }
        return loCumple;
    }

    public boolean cumpleObjetivoSwitch(int pedidosDelDia, int dia) {
        boolean loCumple = false;
        switch (dia) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
                if (pedidosDelDia >= 50) {
                    loCumple = true;
                }
                break;
            case 5:
            case 6:
                if (pedidosDelDia >= 30) {
                    loCumple = true;
                }
                break;
        }
        return loCumple;
    }

    public int contarDiasSinPedidos(int[] pedidos) {
        int contador = 0;
        for (int i = 0; i < pedidos.length; i++) {
            if (pedidos[i] == 0) {
                contador++;
            }
        }
        return contador;
    }

    public int buscarDiaBajo(int[] pedidos, int limite) {
        int posicion = -1;
        int dia = 0;
        while (posicion == -1 && dia < pedidos.length) {
            if (pedidos[dia] < limite) {
                posicion = dia;
            } else {
                dia++;
            }
        }
        return posicion;
    }

    public double calcularImporteSemanal(int[] pedidos, double precio) {
        double importeTotal = 0;
        double importeDia = 0;

        for (int i = 0; i < pedidos.length; i++) {
            importeDia = pedidos[i] * precio;
            if (cumpleObjetivo(pedidos[i], i)) {
                importeDia = importeDia - calcularBonificacion(importeDia);
            }
            importeTotal += importeDia;
        }

        return importeTotal;
    }

}
