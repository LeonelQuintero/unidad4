import java.util.Scanner;

public class UnidadeOpcion {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        // Pedir valor numérico
        System.out.print("Ingresa un valor numérico: ");
        double valor = entrada.nextDouble();

        // Mostrar menú
        System.out.println("\n=== Menú de Conversión ===");
        System.out.println("1. Kilómetros a Millas");
        System.out.println("2. Centígrados a Fahrenheit");
        System.out.println("3. Metros a Pies");
        System.out.print("Elige una opción: ");
        int opcion = entrada.nextInt();

        double resultado;

        // Switch para convertir
        switch (opcion) {

            case 1:
                resultado = valor * 0.621371;
                System.out.println(valor + " km = " + resultado + " millas");
                break;

            case 2:
                resultado = (valor * 9.0 / 5.0) + 32;
                System.out.println(valor + " °C = " + resultado + " °F");
                break;

            case 3:
                resultado = valor * 3.28084;
                System.out.println(valor + " metros = " + resultado + " pies");
                break;

            default:
                System.out.println("Opción no válida.");
                break;
        }

        entrada.close();
    }
}
