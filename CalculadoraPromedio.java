package org.example;
import java.util.Scanner;
public class CalculadoraPromedio {
    public static double calcularPromedio(double[] arreglo, int tamano) {
        double suma = 0.0;
        for (int i = 0; i < tamano; i++) {
            suma += arreglo[i];
        }
        if (tamano > 0) {
            return suma / tamano;
        } else {
            return 0.0;
        }
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        final int TAMANO_ARREGLO = 5;
        System.out.println("--- CALCULADORA DE PROMEDIO DE CALIFICACIONES ---");
        double[] calificaciones = new double[TAMANO_ARREGLO];
        System.out.println("Por favor, ingresa las 5 calificaciones:");
        for (int i = 0; i < TAMANO_ARREGLO; i++) {
            System.out.print("Calificación #" + (i + 1) + ": ");
            calificaciones[i] = scanner.nextDouble();
        }
        double promedioFinal = calcularPromedio(calificaciones, TAMANO_ARREGLO);
        System.out.println("-------------------------------------------------");
        System.out.printf("El promedio de las %d calificaciones es: **%.2f**%n", TAMANO_ARREGLO, promedioFinal);
        scanner.close();
    }
}