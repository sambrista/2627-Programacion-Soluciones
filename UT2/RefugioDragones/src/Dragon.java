public class Dragon {
    private String nombre;
    private int edad;
    private int nivelDeFuego;

    public Dragon(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
        this.nivelDeFuego = (int) (Math.random() * (10 + 1));
    }

    public Dragon() {
        this.nombre = "Sin nombre";
        this.edad = 0;
        this.nivelDeFuego = (int) (Math.random() * (10 + 1));
    }

    public String getNombre() {
        return this.nombre;
    }

    public int getEdad() {
        return this.edad;
    }

    public int getNivelDeFuego() {
        return this.nivelDeFuego;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    @Override
    public String toString() {
        return "Nombre: " + this.nombre + ", Edad: " + this.edad + ", Nivel de Fuego: " + this.nivelDeFuego;
    }

    public void lanzarLlamarada() {
        System.out.println("El dragón ("+this.nombre+") ha lanzado una llamarada de nivel (" + this.nivelDeFuego+")");
    }

    @Override
    public boolean equals(Object obj) {
        boolean sonIguales = false;

        if (obj != null && obj instanceof Dragon) {
            Dragon otroDragon = (Dragon) obj;
            if (this.nombre.equals(otroDragon.nombre) && this.edad == otroDragon.edad) {
                sonIguales = true;
            }
        }
        return sonIguales;
    }
}
