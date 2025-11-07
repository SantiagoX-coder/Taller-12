package EjercicioN1;

public class Ave implements Volador, Cantante  {

    @Override
    public void volar() {
        System.out.println("Vuela la paloma en su palomar");
    }
    @Override
    public void cantar() {
        System.out.println("Bururururu ru ru ru");
    }
}
