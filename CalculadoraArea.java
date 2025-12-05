import java.util.Scanner;
import java.lang.Math; // Importamos para usar la constante Math.PI (es más preciso que 3.14)

public class CalculadoraArea {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double area = 0.0;
        int eleccion;      
        System.out.println("--- CALCULADORA DE ÁREA ---");
        System.out.println("1. Círculo");
        System.out.println("2. Rectángulo");
        System.out.print("Ingresa tu elección (1 o 2): ");
        eleccion = scanner.nextInt();
        switch (eleccion) {
            case 1:
                System.out.println("\n--- Modo Círculo ---");
                System.out.print("Ingresa el radio (r): ");
                double radio = scanner.nextDouble();
                area = Math.PI * radio * radio;
                System.out.println("El área del Círculo es: " + area + " u²");
                break;
            case 2:

                System.out.println("\n--- Modo Rectángulo ---");
                System.out.print("Ingresa la base (b): ");
                double base = scanner.nextDouble();
                System.out.print("Ingresa la altura (h): ");
                double altura = scanner.nextDouble();


                area = base * altura;

                System.out.println("El área del Rectángulo es: " + area + " u²");
                break;

            default:
                System.out.println("Opción no válida. No se calculó el área.");
                area = -1.0;
                break;
        }
        System.out.println("------------------------------");

        if (area > 0.0) {
            if (area > 100.0) {
                System.out.println("El área calculada es **MAYOR** que 100 unidades cuadradas.");
            } else {

                System.out.println("El área calculada es **MENOR o IGUAL** a 100 unidades cuadradas.");
            }
        }
        scanner.close();
        System.out.println("--- FIN DEL PROGRAMA ---");
    }
}