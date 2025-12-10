import java.util.Scanner;

class CalculadoraPromedio {

    public static float calcularPromedio(float[] calificaciones, int tamaño) {
        float suma = 0;

        for (int i = 0; i < tamaño; i++) {
            suma += calificaciones[i];
        }

        return suma / tamaño;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        float[] calificaciones = new float[5];

        System.out.println("Ingresa 5 calificaciones:");

        for (int i = 0; i < 5; i++) {
            System.out.print("Calificación " + (i + 1) + ": ");
            calificaciones[i] = sc.nextFloat();
        }

        float promedio = calcularPromedio(calificaciones, 5);

        System.out.println("El promedio de las 5 calificaciones es: " + promedio);
    }
}
