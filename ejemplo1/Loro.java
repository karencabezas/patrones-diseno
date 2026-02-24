package ejemplo1;

public class Loro implements Animal {

    @Override
    public void hacerSonido() {
        System.out.println("Loro: ¡Hola, hola! ¡Loro bonito!");
    }

    @Override
    public void moverse() {
        System.out.println("Loro: Vuela y planea entre árboles.");
    }

    @Override
    public String getNombre() {
        return "Loro";
    }
}
