import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Seccion4Finales {

    public void ejecutarEjercicios() {
        System.out.println("--- Ejercicio 4.1: Comprobaciones lógicas ---");
        // Nota: Los flujos (Streams) no se pueden reutilizar una vez que se aplica una operación final.
        // Por eso creamos una lista base y abrimos un nuevo stream para cada comprobación.
        List<Integer> numeros = Arrays.asList(2, 5, 7, 3, 6, 2, 3);
        
        boolean algunoMayorA5 = numeros.stream().anyMatch(n -> n > 5);
        boolean todosMayoresA5 = numeros.stream().allMatch(n -> n > 5);
        boolean ningunoMayorA10 = numeros.stream().noneMatch(n -> n > 10);
        
        System.out.println("¿Algún número mayor a 5? " + algunoMayorA5);
        System.out.println("¿Todos son mayores a 5? " + todosMayoresA5);
        System.out.println("¿Ninguno es mayor a 10? " + ningunoMayorA10);

        System.out.println("\n--- Ejercicio 4.2: Búsqueda y Clase Optional ---");
        Optional<Integer> primerPar = Stream.of(5, 7, 3, 4, 9, 2)
                                            .filter(n -> n % 2 == 0)
                                            .findFirst();
        
        if (primerPar.isPresent()) {
            System.out.println("El primer número par encontrado es: " + primerPar.get());
        } else {
            System.out.println("No se encontraron números pares.");
        }

        System.out.println("\n--- Ejercicio 4.3: Reducción ---");
        Optional<Integer> sumaTotal = Stream.of(10, 20, 30, 40)
                                            .reduce((a, b) -> a + b);
        
        System.out.println("Suma total mediante reduce: " + sumaTotal.get());

        System.out.println("\n--- Ejercicio 4.4: Reducción a Colección ---");
        // Generar una Lista limpia
        List<Integer> listaLimpia = Stream.of(1, 1, 2, 3, 3, 3, 4)
                                          .distinct()
                                          .collect(Collectors.toList());
        System.out.println("Lista sin duplicados: " + listaLimpia);

        // Generar un Mapa a partir de objetos Persona
        List<Persona> personas = Arrays.asList(
            new Persona("11111111", "Lucas"),
            new Persona("22222222", "Marta"),
            new Persona("33333333", "Pedro")
        );

        Map<String, String> mapaPersonas = personas.stream()
            .collect(Collectors.toMap(p -> p.getDni(), p -> p.getNombre()));

        System.out.println("Mapa generado (DNI=Nombre): " + mapaPersonas);
    }
}