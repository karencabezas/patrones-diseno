package ejemplo1;

public class AnimalFactory {

    public enum TipoAnimal {
        PERRO, GATO, LORO, BALLENA
    }

    public static Animal crear(TipoAnimal tipo) {
        return switch (tipo) {
            case PERRO   -> new Perro();
            case GATO    -> new Gato();
            case LORO    -> new Loro();
            case BALLENA -> new Ballena();
        };
    }
}
