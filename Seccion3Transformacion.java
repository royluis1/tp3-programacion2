import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class Seccion3Transformacion {

    public void ejecutarEjercicios() {
        System.out.println("--- Ejercicio 3.1: Transformación con Map ---");
        Stream.of("Juan", "Maria", "Ana")
              .map(s -> s.toUpperCase())
              .forEach(s -> System.out.println("En mayúsculas: " + s));

        System.out.println("\n--- Ejercicio 3.2: Map a tipos primitivos ---");
        int sumaLetras = Stream.of("Juan", "Maria", "Ana")
                               .mapToInt(s -> s.length())
                               .sum(); // Operación final propia de flujos primitivos numéricos
        System.out.println("La suma de todas las letras de los nombres es: " + sumaLetras);

        System.out.println("\n--- Ejercicio 3.3: Aplanamiento con flatMap ---");
        List<List<String>> datos = Arrays.asList(
            Arrays.asList("Juan", "Ana"),
            Arrays.asList("Alejandro", "Luis", "Margarita")
        );
        
        long nombresLargos = datos.stream()
                                  .flatMap(l -> l.stream()) // Aplana sublistas en un solo Stream
                                  .filter(s -> s.length() > 4)
                                  .count();
        System.out.println("Nombres con más de 4 caracteres en total: " + nombresLargos);

        System.out.println("\n--- Ejercicio 3.4: Ordenación ---");
        List<String> textos = Arrays.asList("Zorro", "Abeja", "Murcielago", "Gato");
        
        System.out.println("Orden natural (Alfabético):");
        textos.stream()
              .sorted()
              .forEach(t -> System.out.println("- " + t));

        System.out.println("\nOrden por longitud (Comparator lambda):");
        textos.stream()
              .sorted((a, b) -> a.length() - b.length())
              .forEach(t -> System.out.println("- " + t));
    }
}
