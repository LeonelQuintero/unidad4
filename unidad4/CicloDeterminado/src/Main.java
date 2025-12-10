import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Ingresa el inicio del rango (A): ");
        int A = sc.nextInt();

        System.out.print("Ingresa el fin del rango (B): ");
        int B = sc.nextInt();

        if (A > B) {
            System.out.println("Error: A no puede ser mayor que B.");
            return;
        }

        int suma = 0;

        for (int i = A; i <= B; i++) {
            suma += i;
        }

        System.out.println("La suma de todos los enteros entre " + A + " y " + B + " es: " + suma);
    }
}
