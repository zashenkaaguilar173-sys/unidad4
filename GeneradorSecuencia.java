package org.example;
import java.util.Scanner;

public class GeneradorSecuencia {

    /**
     * Función que imprime números de 1 hasta N, reemplazándolos por "Par" o "Impar".
     * @param N El número entero positivo hasta donde se generará la secuencia[cite: 47].
     */
    public static void generarSecuencia(int N) {

        System.out.println("\n--- Secuencia Generada (1 hasta " + N + ") ---");

        // Utiliza un ciclo for para imprimir todos los números desde 1 hasta N
        for (int i = 1; i <= N; i++) {

            // Si es divisible por 2 (Par)
            if (i % 2 == 0) {
                System.out.println("Número " + i + ": Par");
            } else {
                // Si no lo es (Impar)
                System.out.println("Número " + i + ": Impar");
            }
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int nUsuario;

        System.out.println("--- GENERADOR DE SECUENCIA PAR/IMPAR ---");

        // Solicita el valor de N al usuario [cite: 49]
        System.out.print("Ingresa un número entero positivo (N): ");
        nUsuario = scanner.nextInt();

        if (nUsuario > 0) {
            generarSecuencia(nUsuario); // Llama a la función
        } else {
            System.out.println("N debe ser un número positivo.");
        }

        scanner.close();
    }
}