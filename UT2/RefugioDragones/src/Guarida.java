public class Guarida {
    private int capacidad;
    private Dragon[] dragones;

    public Guarida(int capacidad) {
        this.capacidad = capacidad;
        this.dragones = new Dragon[this.capacidad];
    }

    public Guarida() {
        this.capacidad = 10;
        this.dragones = new Dragon[this.capacidad];
    }

    public int getCapacidad() {
        return this.capacidad;
    }

    public boolean estaEnGuarida(Dragon dragonAEncontrar) {
        boolean encontrado = false;

        for (int i = 0; i < this.dragones.length && !encontrado; i++) {
            if (this.dragones[i] != null && this.dragones[i].equals(dragonAEncontrar)) {
                encontrado = true;
            }
        }

        return encontrado;
    }

    public boolean insertarDragon(Dragon dragonNuevo) {
        boolean insertado = false;
        if (dragonNuevo != null && !this.estaEnGuarida(dragonNuevo)) {
            for (int i = 0; i < this.dragones.length && !insertado; i++) {
                if (this.dragones[i] == null) {
                    this.dragones[i] = dragonNuevo;
                    insertado = true;
                }
            }
        }
        return insertado;
    }

    public int getPlazasLibres() {
        int contador = 0;
        for (int i = 0; i < this.dragones.length; i++) {
            if (this.dragones[i] == null) {
                contador++;
            }
        }
        return contador;
    }
}
