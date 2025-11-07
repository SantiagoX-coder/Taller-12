package EjercicioN3;

public class Main {
    public static void main(String[] args) {
        // No se puede instanciar la clase Bad2 porque no implementa el metodo good de la interfaz Bad.
        // Bad2 badInstance = new Bad2(); // Esto causaría un error de compilación.
        System.out.println("La interfaz Bad no puede ser instanciada directamente.");

        Invalido invalido = new Invalido();
        invalido.caminar();
        invalido.bailar();


    }
}