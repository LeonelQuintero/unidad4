import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String passwordCorrecta = "ingenieria2025";
        String passwordIngresada;
        int intentos = 0;

        while (intentos < 3) {
            System.out.print("Ingresa la contraseña: ");
            passwordIngresada = sc.nextLine();

            if (passwordIngresada.equals(passwordCorrecta)) {
                System.out.println("Acceso concedido.");
                return;  // Termina el programa
            } else {
                intentos++;
                System.out.println("Contraseña incorrecta. Intentos restantes: " + (3 - intentos));
            }
        }

        System.out.println("Acceso denegado. Contacte a soporte.");
    }
}
