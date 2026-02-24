# Ejemplo 3 — Patrón Composite: Combos de Hamburguesas

## Descripción

Implementación del patrón **Composite** aplicado a un sistema de menú de hamburguesería.

El patrón permite tratar **productos individuales** y **combos** de forma uniforme mediante una interfaz común (`MenuComponent`). Un combo puede contener productos sueltos u otros combos, formando un **árbol de N niveles**. El cliente nunca necesita saber si está trabajando con una hoja o un compuesto.

---

## Estructura de archivos

```
ejemplo3/
├── MenuComponent.java   # COMPONENT — interfaz abstracta común
├── MenuItem.java        # LEAF      — producto individual (hoja)
├── Combo.java           # COMPOSITE — agrupa MenuComponents (puede anidar combos)
└── Main.java            # Demo del árbol de combos
```

---

## Diagrama de Clases

```mermaid
classDiagram
    direction TB

    class MenuComponent {
        <<abstract>>
        +getNombre() String*
        +getPrecio() double*
        +mostrar(indent: String) void*
        +agregar(componente: MenuComponent) void
        +eliminar(componente: MenuComponent) void
    }

    class MenuItem {
        -nombre: String
        -precio: double
        -categoria: String
        +MenuItem(nombre, precio, categoria)
        +getNombre() String
        +getPrecio() double
        +mostrar(indent: String) void
    }

    class Combo {
        -nombre: String
        -descuento: double
        -items: List~MenuComponent~
        +Combo(nombre, descuento)
        +agregar(componente: MenuComponent) void
        +eliminar(componente: MenuComponent) void
        +getNombre() String
        +getPrecio() double
        +mostrar(indent: String) void
        -getPrecioSinDescuento() double
    }

    class Main {
        +main(args: String[]) void
    }

    MenuComponent <|-- MenuItem : extends
    MenuComponent <|-- Combo : extends
    Combo o-- MenuComponent : items (0..*)
    Main --> MenuComponent : usa como interfaz
    Main --> MenuItem : crea hojas
    Main --> Combo : crea compuestos
```

> **Clave del patrón:** `Combo` hereda de `MenuComponent` y además **contiene** una lista de `MenuComponent`. Esto permite anidar combos dentro de combos recursivamente.

---

## Árbol de composición del ejemplo

```
Combo Familiar (20% desc.)
├── Combo Simple (10% desc.)         ← Composite anidado
│   ├── Classic Burger               ← Leaf
│   ├── Papas Medianas               ← Leaf
│   └── Refresco Mediano             ← Leaf
├── Combo Simple (10% desc.)         ← Composite anidado
│   ├── Classic Burger               ← Leaf
│   ├── Papas Medianas               ← Leaf
│   └── Refresco Mediano             ← Leaf
├── Combo Doble (15% desc.)          ← Composite anidado
│   ├── Double Burger                ← Leaf
│   ├── Papas Fritas                 ← Leaf
│   ├── Refresco Grande              ← Leaf
│   └── McFlurry Oreo                ← Leaf
├── Nuggets x6                       ← Leaf
└── Ensalada Caesar                  ← Leaf
```

---

## Diagrama de Secuencia

### Construcción del árbol y cálculo recursivo de precio

```mermaid
sequenceDiagram
    participant Main
    participant comboFamiliar as Combo Familiar
    participant comboSimple as Combo Simple
    participant comboDoble as Combo Doble
    participant itemA as Classic Burger (Leaf)
    participant itemB as Papas Medianas (Leaf)
    participant itemC as Refresco Mediano (Leaf)

    Note over Main: Construccion del arbol

    Main->>comboSimple: agregar(Classic Burger)
    Main->>comboSimple: agregar(Papas Medianas)
    Main->>comboSimple: agregar(Refresco Mediano)

    Main->>comboFamiliar: agregar(comboSimple)
    Main->>comboFamiliar: agregar(comboSimple)
    Main->>comboFamiliar: agregar(comboDoble)
    Main->>comboFamiliar: agregar(Nuggets x6)
    Main->>comboFamiliar: agregar(Ensalada Caesar)

    Note over Main: Calculo recursivo de precio

    Main->>comboFamiliar: getPrecio()

    comboFamiliar->>comboSimple: getPrecio()
    comboSimple->>itemA: getPrecio()
    itemA-->>comboSimple: 8.50
    comboSimple->>itemB: getPrecio()
    itemB-->>comboSimple: 2.80
    comboSimple->>itemC: getPrecio()
    itemC-->>comboSimple: 2.50
    comboSimple-->>comboFamiliar: 13.80 * 0.90 = 12.42

    comboFamiliar->>comboDoble: getPrecio()
    comboDoble-->>comboFamiliar: 20.50 * 0.85 = 17.43

    Note over comboFamiliar: suma subtotal: 12.42+12.42+17.43+4.50+4.00 = 50.77
    comboFamiliar-->>Main: 50.77 * 0.80 = 40.61
```

### Polimorfismo: el cliente trata todo como MenuComponent

```mermaid
sequenceDiagram
    participant Main
    participant catalogo as MenuComponent[ ]
    participant leaf as MenuItem
    participant composite as Combo

    Note over Main: Itera el catalogo sin saber el tipo real

    Main->>catalogo: componente.getNombre()
    catalogo->>leaf: getNombre()
    leaf-->>Main: "Classic Burger"

    Main->>catalogo: componente.getPrecio()
    catalogo->>leaf: getPrecio()
    leaf-->>Main: 8.50

    Main->>catalogo: componente.getNombre()
    catalogo->>composite: getNombre()
    composite-->>Main: "Combo Simple"

    Main->>catalogo: componente.getPrecio()
    catalogo->>composite: getPrecio()
    Note over composite: calcula recursivamente
    composite-->>Main: 12.42
```

---

## Roles del patrón Composite

| Rol | Clase | Responsabilidad |
|---|---|---|
| **Component** | `MenuComponent` | Define el contrato común: `getNombre()`, `getPrecio()`, `mostrar()` |
| **Leaf** | `MenuItem` | Producto atómico. Implementa el contrato, no tiene hijos |
| **Composite** | `Combo` | Contiene hijos, delega `getPrecio()` recursivamente y aplica descuento |
| **Client** | `Main` | Trabaja solo con `MenuComponent`, sin distinguir hoja o compuesto |

---

## Ventaja clave del patrón

```java
// El cliente trata MenuItem y Combo exactamente igual:
MenuComponent[] catalogo = { hamburguesa, papas, comboSimple, comboFamiliar };

for (MenuComponent componente : catalogo) {
    System.out.printf("%-35s -> $%.2f%n",
        componente.getNombre(), componente.getPrecio()); // misma llamada
}
```

Sin el patrón Composite, el cliente necesitaría `instanceof` para distinguir si es un producto o un combo, rompiendo el principio **Abierto/Cerrado**.

---

## Ejecución

```bash
# Desde la raiz del proyecto
javac ejemplo3/*.java
java ejemplo3.Main
```

### Salida esperada (extracto)

```
====== COMBOS DISPONIBLES ======

  +-- COMBO: Combo Simple            (descuento: 10%)
      Subtotal sin descuento: $13.80
      TOTAL con descuento:    $12.42
      Incluye:
        [HAMBURGUESA] Classic Burger             $8.50
        [PAPAS] Papas Medianas             $2.80
        [BEBIDA] Refresco Mediano           $2.50

  +-- COMBO: Combo Familiar (x4 personas)  (descuento: 20%)
      Subtotal sin descuento: $50.77
      TOTAL con descuento:    $40.61
      Incluye:
        +-- COMBO: Combo Simple  ...  (anidado)
        +-- COMBO: Combo Simple  ...  (anidado)
        +-- COMBO: Combo Doble   ...  (anidado)
        [EXTRA] Nuggets x6
        [EXTRA] Ensalada Caesar

====== AHORRO VS. PRECIO SIN COMBO ======
  Combo Simple — precio suelto: $13.80 | con combo: $12.42 | ahorro: $1.38
```
