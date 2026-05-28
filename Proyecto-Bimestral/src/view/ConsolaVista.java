package view;

import java.util.Scanner;

public class ConsolaVista {
    private Scanner scanner = new Scanner(System.in);

    public void mostrarMenu() {
        System.out.println("\n===== MENÚ ÁLBUM MUNDIAL =====");
        System.out.println("1. Registrar cromo manualmente");
        System.out.println("2. Simular compra de sobre (N cromos)");
        System.out.println("3. Mostrar estadísticas de progreso");
        System.out.println("4. Intercambiar cromos (repetido por faltante)");
        System.out.println("5. Mostrar álbum completo");
        System.out.println("6. Salir");
        System.out.print("Seleccione una opción: ");
    }

    public int leerOpcion() {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    public String leerTexto(String mensaje) {
        System.out.print(mensaje);
        return scanner.nextLine();
    }

    public int leerEntero(String mensaje) {
        System.out.print(mensaje);
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    public void mostrarMensaje(String mensaje) {
        System.out.println(mensaje);
    }
}