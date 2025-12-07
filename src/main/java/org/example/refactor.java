package org.example;


import java.util.Scanner;

public class refactor {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int option;
        do {
            System.out.println("Elige una opción:");
            System.out.println("1. Sumatorio");
            System.out.println("2. Media");
            System.out.println("3. Salir");
            option = scanner.nextInt();
            scanner.nextLine();

            if (option == 1) {
                int num1;
                do {
                    num1 = askPositiveNumber(scanner);
                } while (num1 <= 0);

                int sum = 0;
                for (int i = 1; i <= num1; i++) {
                    sum += i;
                }

                System.out.println("El sumatorio es " + sum);
            } else if (option == 2) {
                int num2;
                do {
                    num2 = askPositiveNumber(scanner);
                } while (num2 <= 0);

                int sum = 0;
                for (int cosa = 0; cosa < num2; cosa++) {
                    System.out.print("Introduce un número:");
                    sum += scanner.nextInt();
                    scanner.nextLine();
                }

                System.out.println("La media es " + (sum / num2));
            } else if (option == 3) {
                System.out.println("Saliendo...");
            } else {
                System.out.println("Opción inválida");
            }

        } while (option != 3);
    }

    private static int askPositiveNumber(Scanner scanner) {
        int num;
        System.out.print("Introduce un entero positivo: ");
        num = scanner.nextInt();
        scanner.nextLine();
        return num;
    }
}
