import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.function.IntPredicate;
import java.util.function.ToIntFunction;

public class Seccion1Lambdas {

    public void ejecutarEjercicios() {
        System.out.println("--- Ejercicio 1.1: Interfaces Funcionales Base ---");
        
        // 1. Predicate: Evalúa una condición y devuelve boolean
        Predicate<Integer> esPar = n -> n % 2 == 0;
        System.out.println("¿El número 4 es par? " + esPar.test(4));

        // 2. Function: Recibe un tipo y devuelve otro
        Function<String, Integer> longitudCadena = s -> s.length();
        System.out.println("Longitud de 'Hola Mundo': " + longitudCadena.apply("Hola Mundo"));

        // 3. Consumer: Recibe un valor, hace algo y no devuelve nada (void)
        Consumer<Integer> imprimirNumero = n -> System.out.println("Número recibido: " + n);
        imprimirNumero.accept(15);

        // 4. Supplier: No recibe parámetros, pero devuelve un valor
        Supplier<Double> numeroAleatorio = () -> Math.random();
        System.out.println("Número aleatorio generado: " + numeroAleatorio.get());

        System.out.println("\n--- Ejercicio 1.2: Ordenación con Comparator ---");
        List<String> textos = new ArrayList<>(Arrays.asList("Programacion", "Java", "POO", "Universidad"));
        System.out.println("Lista original: " + textos);
        
        // Ordenando por longitud con una expresión lambda
        textos.sort((a, b) -> a.length() - b.length());
        System.out.println("Lista ordenada por longitud: " + textos);

        System.out.println("\n--- Ejercicio 1.3: Variantes Primitivas ---");
        // ToIntFunction: Evita crear el objeto Integer (boxing), devolviendo directamente un int primitivo
        ToIntFunction<String> longitudPrimitiva = s -> s.length();
        System.out.println("Longitud (primitiva) de 'Desarrollo': " + longitudPrimitiva.applyAsInt("Desarrollo"));

        // IntPredicate: Recibe un int primitivo, optimizando memoria
        IntPredicate esParPrimitivo = n -> n % 2 == 0;
        System.out.println("¿El número 7 es par? " + esParPrimitivo.test(7));
    }
}