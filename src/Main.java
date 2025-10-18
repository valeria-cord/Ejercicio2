import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);


        System.out.print("Ingresa el primer número: ");
        double numero1 = scanner.nextDouble();

        System.out.print("Ingresa el segundo número: ");
        double numero2 = scanner.nextDouble();


        System.out.println("\nSelecciona la operación:");
        System.out.println("1. Suma");
        System.out.println("2. Resta");
        System.out.println("3. Multiplicación");
        System.out.println("4. División");

        System.out.print("Opción (1-4): ");
        int opcion = scanner.nextInt();


        switch (opcion) {
            case 1:
                System.out.println("Resultado de la suma: " + (numero1 + numero2));
                break;
            case 2:
                System.out.println("Resultado de la resta: " + (numero1 - numero2));
                break;
            case 3:
                System.out.println("Resultado de la multiplicación: " + (numero1 * numero2));
                break;
            case 4:
                if (numero2 != 0) {
                    System.out.println("Resultado de la división: " + (numero1 / numero2));
                } else {
                    System.out.println("¡Error! No se puede dividir entre cero.");
                }
                break;
            default:
                System.out.println("Opción inválida. Por favor, selecciona entre 1 y 4.");
        }

        scanner.close();
    }
}
