package org.example;

public class Main {
    public static void main(String[] args) {

        // Arreglo de 10 caracteres
        char[] letras = {'b', 'a', 'c', 'e', 'f', 'i', 'j', 'o', 'k', 'u'};
        int contadorVocales = 0;

        System.out.println("--- CONTADOR DE VOCALES ---");

        for (int i = 0; i < letras.length; i++) {
            char letraActual = letras[i];

            // Usamos un 'switch' para verificar las vocales
            switch (letraActual) {
                case 'a':
                case 'e':
                case 'i':
                case 'o':
                case 'u':
                    contadorVocales++;
                    break;
                default:
                    break;
            }
        }

        System.out.println("---------------------------------");
        System.out.println("Total de vocales encontradas: **" + contadorVocales + "**");
        System.out.println("--- FIN DEL PROGRAMA ---");
    }
}