import java.sql.SQLOutput;

public class Pruebas {
    public void main () {
        Dragon dragon1 = new Dragon();
        Dragon dragon2 = new Dragon("Drogo", 8);

        System.out.println(dragon1);
        System.out.println(dragon2);
        dragon2.setNombre("Draco");
        dragon2.setEdad(12);
        System.out.println(dragon2);
        System.out.println(dragon2.getNombre() + "-" + dragon2.getEdad() + "-" + dragon2.getNivelDeFuego());

        dragon2.lanzarLlamarada();
        dragon1.lanzarLlamarada();

        Guarida guarida1 = new Guarida();
        Guarida guarida2 = new Guarida(2);

        System.out.println("Capacidad: " + guarida2.getCapacidad());
        guarida1.insertarDragon(dragon1);

        Dragon dragon3 = new Dragon("Felipe", 5);
        System.out.println(guarida2.getPlazasLibres()); // Debe dar 2
        System.out.println(guarida2.insertarDragon(dragon1)); // Debe funcionar
        System.out.println(guarida2.getPlazasLibres()); // Debe dar 1
        System.out.println(guarida2.insertarDragon(dragon1)); // Debe dar false
        System.out.println(guarida2.insertarDragon(null)); // Debe dar falso
        System.out.println(guarida2.insertarDragon(dragon2)); // Debe funcionar
        System.out.println(guarida2.getPlazasLibres()); // Debe dar 0
        System.out.println(guarida2.insertarDragon(dragon3)); // Debe dar error
    }
}
