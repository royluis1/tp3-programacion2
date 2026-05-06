import java.util.stream.Stream;

public class Seccion2Streams {

    public void ejecutarEjercicios() {
        System.out.println("--- Ejercicio 2.1: Creación y Extracción ---");
        long elementosRestantes = Stream.of(2, 5, 3, 3, 6, 2, 4)
                .distinct() // Elimina duplicados (queda: 2, 5, 3, 6, 4)
                .skip(1)    // Salta el primer elemento (salta el 2, queda: 5, 3, 6, 4)
                .limit(3)   // Se queda solo con los 3 siguientes (queda: 5, 3, 6)
                .count();   // Operación final: los cuenta
        
        System.out.println("Total de elementos resultantes: " + elementosRestantes);

        System.out.println("\n--- Ejercicio 2.2: Filtrado y Procesamiento Intermedio ---");
        long mayoresATres = Stream.of(1, 5, 2, 8, 3, 4)
                .filter(s -> s > 3) // Filtra dejando solo (5, 8, 4)
                .peek(n -> System.out.println("Elemento fluyendo: " + n)) // Muestra el valor
                .count(); // Desencadena la ejecución

        System.out.println("Cantidad de números mayores a 3: " + mayoresATres);
    }
}