public class InversorArreglo {
    public static void main(String[] args) {

        // Declarar e inicializar un arreglo de 5 números enteros
        int[] numeros = {10, 20, 30, 40, 50};

        System.out.println("--- INVERSOR DE ARREGLO ---");
        System.out.print("Arreglo Original: ");

        // Imprimir el original para comparación
        for (int i = 0; i < numeros.length; i++) {
            System.out.print(numeros[i] + (i < numeros.length - 1 ? ", " : ""));
        }
        System.out.println("\n-----------------------------");

        System.out.print("Elementos en Orden Inverso: ");

        // Usar un ciclo for para recorrer e imprimir en orden inverso
        for (int i = numeros.length - 1; i >= 0; i--) {
            System.out.print(numeros[i] + (i > 0 ? ", " : ""));
        }

        System.out.println("\n--- FIN DEL PROGRAMA ---");
    }
}