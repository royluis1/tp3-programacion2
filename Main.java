public class Main {
    public static void main(String[] args) {
        System.out.println("========== SECCIÓN 1: LAMBDAS ==========");
        Seccion1Lambdas s1 = new Seccion1Lambdas();
        s1.ejecutarEjercicios();

        System.out.println("\n========== SECCIÓN 2: STREAMS ==========");
        Seccion2Streams s2 = new Seccion2Streams();
        s2.ejecutarEjercicios();

        System.out.println("\n========== SECCIÓN 3: TRANSFORMACIÓN Y APLANAMIENTO ==========");
        Seccion3Transformacion s3 = new Seccion3Transformacion();
        s3.ejecutarEjercicios();

        System.out.println("\n========== SECCIÓN 4: OPERACIONES FINALES ==========");
        Seccion4Finales s4 = new Seccion4Finales();
        s4.ejecutarEjercicios();
    }
}