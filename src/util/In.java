package util;

import java.util.Scanner;

public class In {

    private static Scanner scanner = new Scanner(System.in);

    public static String lerString() {
        return scanner.nextLine();
    }

    public static int lerInt() {

        while (true) {

            try {
                return Integer.parseInt(scanner.nextLine());

            } catch (NumberFormatException e) {
                System.out.print("Digite um numero inteiro valido: ");
            }
        }
    }

    public static double lerDouble() {

        while (true) {

            try {
                return Double.parseDouble(
                    scanner.nextLine().replace(",", ".")
                );

            } catch (NumberFormatException e) {
                System.out.print("Digite um numero valido: ");
            }
        }
    }
}