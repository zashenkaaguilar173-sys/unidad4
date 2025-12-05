package org.example;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Declarar un arreglo de 7 números enteros [cite: 42]
        int[] arreglo = {15, 25, 30, 48, 51, 65, 70};
        int indice = 0;
        int numeroBuscado;
        boolean encontrado = false; // Se usa como "bandera"

        System.out.println("--- BÚSQUEDA DE NÚMERO ---");
        System.out.print("Ingresa el número que deseas buscar: ");
        numeroBuscado = scanner.nextInt(); // Pide el número al usuario [cite: 42]

        // Utiliza un ciclo while para recorrer el arreglo
        while (indice < arreglo.length) {

            if (arreglo[indice] == numeroBuscado) {
                // Si el número es encontrado
                System.out.println("---------------------------------");
                System.out.println("¡Número encontrado!");
                // Imprimir la posición (índice)
                System.out.println("Se encontró en la posición (índice): **" + indice + "**");

                encontrado = true;
                break; // Termina el ciclo inmediatamente
            }

            indice++;
        }

        // Si el número no se encuentra después de revisar todo el arreglo [cite: 44]
        if (!encontrado) {
            System.out.println("---------------------------------");
            System.out.println("El número " + numeroBuscado + " no se encontró en el arreglo.");
        }

        scanner.close();
    }
}