package EjercicioN4;

public class Persona implements Trabajador, Hablador {
    @Override
    public void trabajar() {
        System.out.println("El vale está chambeando.");
    }

    @Override
    public void hablar() {
        System.out.println("El vale anda muy parlero tirando código.");

    }
}