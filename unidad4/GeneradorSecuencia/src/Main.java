import java.util.Scanner;

class GeneradorSecuencia {

    public static void generarSecuencia(int n) {
        for (int i = 1; i <= n; i++) {
            if (i % 2 == 0) {
                System.out.println(i + " - Par");
            } else {
                System.out.println(i + " - Impar");
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingresa un número entero positivo: ");
        int numero = sc.nextInt();

        generarSecuencia(numero);
    }
}
