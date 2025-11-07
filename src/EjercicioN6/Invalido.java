package EjercicioN6;

import EjercicioN3.Bailarin;
import EjercicioN3.Caminante;

public class Invalido implements Caminante, Bailarin {

    @Override
    public void caminar() {
        System.out.println("El invalido no camina.");
    }

    @Override
    public void bailar() {
        System.out.println("El invalido tampoco baila baila.");
    }

}