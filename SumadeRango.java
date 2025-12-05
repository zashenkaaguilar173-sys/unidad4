import java.util.Scanner;
public class SumadeRango {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int inicioRango; // A
        int finRango;    // B
        int sumaTotal = 0;
        System.out.println("--- SUMADOR DE RANGO ---");
        do {
            System.out.print("Ingresa el inicio del rango (A): ");
            inicioRango = scanner.nextInt();

            System.out.print("Ingresa el fin del rango (B): ");
            finRango = scanner.nextInt();
            if (inicioRango > finRango) {
                System.out.println("Error: El inicio (A) debe ser menor o igual al fin (B). Vuelve a intentar.");
            }
        } while (inicioRango > finRango);
        System.out.println("\nIniciando suma del rango [" + inicioRango + ", " + finRango + "]...");
        for (int i = inicioRango; i <= finRango; i++) {
            sumaTotal += i;
        }
        System.out.println("---------------------------------");
        System.out.println("Resultado:");
        System.out.println("La suma de todos los números es: **" + sumaTotal + "**");
        System.out.println("---------------------------------");
        scanner.close();
    }
}
