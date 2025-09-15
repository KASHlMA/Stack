public class Accions {
    int id;
    String accion;

    Accions(int id, String accion) {
        this.id = id;
        this.accion = accion;
    }

    public String toString() {
        return id + "._" + accion;
    }
}
