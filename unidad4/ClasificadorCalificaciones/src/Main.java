import java.util.Scanner;

class ClasificadorCalificaciones {

    // Función que clasifica la calificación
    public static String clasificarCalificacion(int calificacion) {

        if (calificacion >= 90 && calificacion <= 100) {
            return "Sobresaliente";
        } else if (calificacion >= 80) {
            return "Notable";
        } else if (calificacion >= 70) {
            return "Aprobatorio";
        } else {
            return "Reprobatorio";
        }
    }

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        // Pedir calificación
        System.out.print("Ingresa la calificación (0-100): ");
        int calificacion = entrada.nextInt();

        // Usar la función para clasificar
        String resultado = clasificarCalificacion(calificacion);

        // Mostrar el resultado
        System.out.println("Resultado: " + resultado);

        entrada.close();
    }
}
