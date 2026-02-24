package ejemplo1;

import java.util.List;
import ejemplo1.AnimalFactory.TipoAnimal;

public class Main {

    public static void main(String[] args) {
        List<TipoAnimal> tipos = List.of(
            TipoAnimal.PERRO,
            TipoAnimal.GATO,
            TipoAnimal.LORO,
            TipoAnimal.BALLENA
        );

        for (TipoAnimal tipo : tipos) {
            Animal animal = AnimalFactory.crear(tipo);
            System.out.println("=== " + animal.getNombre() + " ===");
            animal.hacerSonido();
            animal.moverse();
            System.out.println();
        }
    }
}
