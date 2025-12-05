import java.util.Scanner;
public class ClasificadorCalificaciones {
    // 1. Requisito: La Función (Método)
    public static String clasificarCalificacion(double calificacion) {

        // Requisito: if-else anidados para la clasificación
        if (calificacion >= 90 && calificacion <= 100) {
            return "Sobresaliente";

        } else if (calificacion >= 80 && calificacion <= 89) {
            return "Notable";

        } else if (calificacion >= 70 && calificacion <= 79) {
            return "Aprobatorio";

        } else if (calificacion >= 0 && calificacion <= 69) {
            return "Reprobatorio";

        } else {
            // Manejo para notas negativas o mayores a 100
            return "Calificación inválida (debe estar entre 0 y 100)";
        }
    }

    // 2. Programa Principal
    public static void main(String[] args) {

        // Requisito: Variables, Entradas/Salidas
        Scanner scanner = new Scanner(System.in);
        double calificacionUsuario;
        String resultadoClasificacion;

        System.out.println("--- CLASIFICADOR DE CALIFICACIONES ---");
        System.out.print("Ingresa la calificación numérica (0-100): ");
        calificacionUsuario = scanner.nextDouble();

        // Requisito: Usar la función
        resultadoClasificacion = clasificarCalificacion(calificacionUsuario);

        System.out.println("--------------------------------------");
        System.out.println("La clasificación para la nota " + calificacionUsuario + " es:");
        System.out.println("**" + resultadoClasificacion + "**");
        System.out.println("--------------------------------------");

        scanner.close();
    }
}