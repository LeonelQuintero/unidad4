import java.util.Scanner;

class BusquedaNumero {

    public static void main(String[] args) {

        int[] numeros = {5, 12, 7, 20, 3, 15, 9};
        Scanner entrada = new Scanner(System.in);

        System.out.print("Ingresa un número para buscar: ");
        int buscado = entrada.nextInt();

        boolean encontrado = false;
        int i = 0;

        while (i < numeros.length && !encontrado) {

            if (numeros[i] == buscado) {
                encontrado = true;
                System.out.println("Número encontrado en la posición: " + i);
            }

            i++;
        }

        if (!encontrado) {
            System.out.println("El número no se encontró.");
        }

        entrada.close();
    }
}
