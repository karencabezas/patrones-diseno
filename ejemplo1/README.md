# Patrón de Diseño: Factory

## Descripción

El patrón **Factory** delega la responsabilidad de instanciar objetos a una clase fábrica, desacoplando al cliente de las clases concretas. El cliente solo conoce la interfaz del producto.

---

## Diagrama de Clases

```mermaid
classDiagram
    class Animal {
        <<interface>>
        +hacerSonido() void
        +moverse() void
        +getNombre() String
    }

    class Perro {
        +hacerSonido() void
        +moverse() void
        +getNombre() String
    }

    class Gato {
        +hacerSonido() void
        +moverse() void
        +getNombre() String
    }

    class Loro {
        +hacerSonido() void
        +moverse() void
        +getNombre() String
    }

    class Ballena {
        +hacerSonido() void
        +moverse() void
        +getNombre() String
    }

    class AnimalFactory {
        <<factory>>
        +crear(TipoAnimal tipo)$ Animal
    }

    class TipoAnimal {
        <<enumeration>>
        PERRO
        GATO
        LORO
        BALLENA
    }

    class Main {
        +main(String[] args)$ void
    }

    Animal <|.. Perro
    Animal <|.. Gato
    Animal <|.. Loro
    Animal <|.. Ballena

    AnimalFactory ..> Animal : crea
    AnimalFactory ..> Perro : instancia
    AnimalFactory ..> Gato : instancia
    AnimalFactory ..> Loro : instancia
    AnimalFactory ..> Ballena : instancia
    AnimalFactory --> TipoAnimal : usa

    Main ..> AnimalFactory : llama
    Main ..> Animal : usa
```

---

## Diagrama de Secuencia

```mermaid
sequenceDiagram
    participant Main
    participant AnimalFactory
    participant Perro
    participant Gato
    participant Loro
    participant Ballena

    Main->>AnimalFactory: crear(PERRO)
    AnimalFactory->>Perro: new Perro()
    AnimalFactory-->>Main: Animal (Perro)
    Main->>Perro: hacerSonido()
    Perro-->>Main: "¡Guau guau!"
    Main->>Perro: moverse()
    Perro-->>Main: "Corre y salta."

    Main->>AnimalFactory: crear(GATO)
    AnimalFactory->>Gato: new Gato()
    AnimalFactory-->>Main: Animal (Gato)
    Main->>Gato: hacerSonido()
    Gato-->>Main: "¡Miau miau!"
    Main->>Gato: moverse()
    Gato-->>Main: "Camina sigiloso y trepa."

    Main->>AnimalFactory: crear(LORO)
    AnimalFactory->>Loro: new Loro()
    AnimalFactory-->>Main: Animal (Loro)
    Main->>Loro: hacerSonido()
    Loro-->>Main: "¡Hola, hola! ¡Loro bonito!"
    Main->>Loro: moverse()
    Loro-->>Main: "Vuela y planea entre árboles."

    Main->>AnimalFactory: crear(BALLENA)
    AnimalFactory->>Ballena: new Ballena()
    AnimalFactory-->>Main: Animal (Ballena)
    Main->>Ballena: hacerSonido()
    Ballena-->>Main: "~~ Canto profundo del océano ~~"
    Main->>Ballena: moverse()
    Ballena-->>Main: "Nada lentamente en el océano."
```

---

## Estructura del proyecto

```
ejemplo1/
├── Animal.java         — interfaz (producto abstracto)
├── Perro.java          — producto concreto
├── Gato.java           — producto concreto
├── Loro.java           — producto concreto
├── Ballena.java        — producto concreto
├── AnimalFactory.java  — fábrica (con enum TipoAnimal)
└── Main.java           — cliente
```

## Participantes del patrón

| Rol | Clase |
|-----|-------|
| Producto abstracto | `Animal` |
| Productos concretos | `Perro`, `Gato`, `Loro`, `Ballena` |
| Fábrica | `AnimalFactory` |
| Cliente | `Main` |

## Ventajas

- El cliente (`Main`) no depende de ninguna clase concreta.
- Agregar un nuevo animal solo requiere: crear la clase e incluirla en el `switch` de la fábrica.
- Principio abierto/cerrado: abierto a extensión, cerrado a modificación del cliente.
