package ejemplo1;

public class Gato implements Animal {

    @Override
    public void hacerSonido() {
        System.out.println("Gato: ¡Miau miau!");
    }

    @Override
    public void moverse() {
        System.out.println("Gato: Camina sigiloso y trepa.");
    }

    @Override
    public String getNombre() {
        return "Gato";
    }
}
