// Clase genérica Par con dos tipos de datos
class Par<T, U> {
    private T primero;
    private U segundo;

    // Constructor con ambos parámetros
    public Par(T primero, U segundo) {
        this.primero = primero;
        this.segundo = segundo;
    }

    // Getter para primero
    public T getPrimero() {
        return primero;
    }

    // Getter para segundo
    public U getSegundo() {
        return segundo;
    }

    // Método mostrar que imprime ambos valores
    public void mostrar() {
        System.out.println("Primero: " + primero + ", Segundo: " + segundo);
    }
}

public class Main {
    public static void main(String[] args) {
        // Ejemplo 1: Par<String, Integer> (nombre y edad)
        Par<String, Integer> persona = new Par<>("Juan", 28);
        System.out.println("=== Ejemplo 1: Nombre y Edad ===");
        persona.mostrar();
        System.out.println("Nombre: " + persona.getPrimero());
        System.out.println("Edad: " + persona.getSegundo());

        System.out.println();

        // Ejemplo 2: Par<String, Boolean> (producto y disponible)
        Par<String, Boolean> producto = new Par<>("Laptop", true);
        System.out.println("=== Ejemplo 2: Producto y Disponibilidad ===");
        producto.mostrar();
        System.out.println("Producto: " + producto.getPrimero());
        System.out.println("Disponible: " + producto.getSegundo());
    }
}
