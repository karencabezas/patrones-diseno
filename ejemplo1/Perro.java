package ejemplo1;

public class Perro implements Animal {

    @Override
    public void hacerSonido() {
        System.out.println("Perro: ¡Guau guau!");
    }

    @Override
    public void moverse() {
        System.out.println("Perro: Corre y salta.");
    }

    @Override
    public String getNombre() {
        return "Perro";
    }
}
