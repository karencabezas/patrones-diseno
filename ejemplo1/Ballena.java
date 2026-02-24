package ejemplo1;

public class Ballena implements Animal {

    @Override
    public void hacerSonido() {
        System.out.println("Ballena: ~~ Canto profundo del océano ~~");
    }

    @Override
    public void moverse() {
        System.out.println("Ballena: Nada lentamente en el océano.");
    }

    @Override
    public String getNombre() {
        return "Ballena";
    }
}
