import java.util.Scanner;
public class ValidadorContrasena {
    public static void main(String[] args) {
        final String PASSWORD_CORRECTA = "ingenieria2025";
        Scanner scanner = new Scanner(System.in);
        int intentos = 0;
        final int MAX_INTENTOS = 3;
        boolean accesoConcedido = false;
        String contrasenaUsuario;
        System.out.println("--- VALIDADOR DE CONTRASEÑA ---");
        while (intentos < MAX_INTENTOS && !accesoConcedido) {
            intentos++;
            System.out.println("\nIntento #" + intentos + " de " + MAX_INTENTOS);
            System.out.print("Introduce la contraseña: ");
            contrasenaUsuario = scanner.nextLine();

            if (contrasenaUsuario.equals(PASSWORD_CORRECTA)) {

                accesoConcedido = true;
            } else {

                if (intentos < MAX_INTENTOS) {
                    System.out.println("Contraseña incorrecta. Intenta de nuevo.");
                }
            }
        }

        System.out.println("---------------------------------");

        if (accesoConcedido) {
            System.out.println("¡Acceso concedido! Bienvenido/a.");
        } else {
            System.out.println("Acceso denegado. Agotaste los " + MAX_INTENTOS + " intentos. Contacte a soporte.");
        }
        scanner.close();
    }
}