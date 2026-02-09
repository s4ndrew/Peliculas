package clases;

import java.util.Scanner;

public class Utils {
    public static final Scanner scanner = new Scanner(System.in);

    public static int escanearNumeroEntero(String mensaje){
        System.out.println(mensaje);
        int entero = scanner.nextInt();
        scanner.nextLine();
        return entero;
    }

    public static double escanearNumeroDouble(String mensaje){
        System.out.println(mensaje);
        double decimal = scanner.nextDouble();
        scanner.nextLine();
        return decimal;
    }

    public static String escanearTexto(String mensaje) {
        System.out.println(mensaje);
        return scanner.nextLine();
    }
}
