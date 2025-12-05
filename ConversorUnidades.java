import java.util.Scanner;
public class ConversorUnidades {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double valorOriginal;
        double valorConvertido;
        int opcion;
        System.out.println("--- CONVERSOR DE UNIDADES ---");
        System.out.print("Ingresa el valor numérico a convertir: ");
        valorOriginal = scanner.nextDouble();
        System.out.println("\nSelecciona la conversión:");
        System.out.println("1. Kilómetros (km) a Millas (mi)");
        System.out.println("2. Centígrados (C) a Fahrenheit (F)");
        System.out.println("3. Metros (m) a Pies (ft)");
        System.out.print("Ingresa la opción (1, 2 o 3): ");
        opcion = scanner.nextInt();
        System.out.println("---------------------------------");
        switch (opcion) {
            case 1:
                valorConvertido = valorOriginal * 0.621371;
                System.out.println("Resultado: " + valorOriginal + " km son **" + valorConvertido + " mi**.");
                break;
            case 2:
                valorConvertido = (valorOriginal * 9.0/5.0) + 32;
                System.out.println("Resultado: " + valorOriginal + " °C son **" + valorConvertido + " °F**.");
                break;
            case 3:
                valorConvertido = valorOriginal * 3.28084;
                System.out.println("Resultado: " + valorOriginal + " m son **" + valorConvertido + " ft**.");
                break;
            default:
                System.out.println("Opción no reconocida.");
                break;
        }
        scanner.close();
        System.out.println("--- FIN DEL PROGRAMA ---");
    }
}