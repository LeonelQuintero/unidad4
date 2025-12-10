import java.util.Scanner;

public class CalculadoraArea {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Elige una opción:");
        System.out.println("1. Calcular área de un círculo");
        System.out.println("2. Calcular área de un rectángulo");
        int opcion = sc.nextInt();

        double area = 0;

        if (opcion == 1) {
            System.out.print("Ingresa el radio: ");
            double radio = sc.nextDouble();
            area = Math.PI * Math.pow(radio, 2);

        } else if (opcion == 2) {
            System.out.print("Ingresa la base: ");
            double base = sc.nextDouble();
            System.out.print("Ingresa la altura: ");
            double altura = sc.nextDouble();
            area = base * altura;

        } else {
            System.out.println("Opción no válida.");
            return;
        }

        System.out.println("El área es: " + area);

        if (area > 100) {
            System.out.println("El área es mayor que 100 unidades cuadradas.");
        } else {
            System.out.println("El área es menor o igual que 100 unidades cuadradas.");
        }
    }
}
