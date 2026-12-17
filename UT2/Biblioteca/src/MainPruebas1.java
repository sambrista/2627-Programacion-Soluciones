import modelo.*;

public class MainPruebas1 {
    public void main(){
        Biblioteca biblioteca = new Biblioteca("Municipal", 2);
        Libro libro1 = new Libro("123", "El Quijote", "Cervantes");
        Libro libro2 = new Libro("456", "Matilda", "Roald Dahl");

        System.out.println(biblioteca.insertarLibro(libro1)); // true
        System.out.println(biblioteca.insertarLibro(null)); // false
        System.out.println(biblioteca.insertarLibro(
                new Libro("123", "Otro título", "Otro autor"))); // false: ISBN repetido
        System.out.println(biblioteca.insertarLibro(libro2)); // true
        System.out.println(biblioteca.insertarLibro(
                new Libro("789", "Otro", "Autor"))); // false: lleno
        System.out.println(biblioteca.buscarLibro("123"));
        System.out.println(biblioteca.buscarLibro("999")); // null
        System.out.println(biblioteca.modificarLibro(new Libro("123", "Don Quijote", "Cervantes"))); // true
        System.out.println(biblioteca.buscarLibro("123")); // título actualizado
        System.out.println(biblioteca.modificarLibro(new Libro("999", "Otro", "Autor"))); // false
        System.out.println(biblioteca.modificarLibro(null)); // false
       //System.out.println(biblioteca.borrarLibro("123")); // true
       // System.out.println(biblioteca.obtenerLibros().length); // 1
        System.out.println(biblioteca.buscarLibro("456")); // Matilda: sigue existiendo
        System.out.println(biblioteca.buscarLibro("123")); // null
        System.out.println(biblioteca.insertarLibro(
                new Libro("789", "Otro", "Autor"))); // true: reutiliza el hueco
       // System.out.println(biblioteca.obtenerLibros().length); // 2
    }
}
