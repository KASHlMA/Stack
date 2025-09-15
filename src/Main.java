import java.util.ArrayDeque;
import java.util.Deque;

public class Main {
    public static void main(String[] args) {
        Deque<Accions> acciones = new ArrayDeque<>();

        acciones.push(new Accions(1, "Escribir titulo"));
        acciones.push(new Accions(2, "Escribir parrafo"));
        acciones.push(new Accions(3, "Borrar parrafo"));
        System.out.println("--------------------");
        acciones.pop();

        System.out.println("Acción que se desharía si vuelves a hacerlo: " + acciones.peek());
        System.out.println("--------------------");

        System.out.println("Todas las acciones que quedan en la pila:");
        for (Accions a : acciones) {
            System.out.println(a);
        }
    }
}
