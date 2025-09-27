/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package parcial2;

import java.util.Scanner;

/**
 *
 * @author mayqm
 */
public class sueldo33 {

    

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] A = new int[3];
        int[] B = new int[3];
        int[] result = new int[3];
        int option;

        System.out.println("Ingrese los valores del vector A (3 elementos):");
        for (int i = 0; i < 3; i++) {
            System.out.print("A[" + i + "] = ");
            A[i] = scanner.nextInt();
        }

        System.out.println("Ingrese los valores del vector B (3 elementos):");
        for (int i = 0; i < 3; i++) {
            System.out.print("B[" + i + "] = ");
            B[i] = scanner.nextInt();
        }

        do {
            System.out.println("--- Menú ---");
            System.out.println("1. Calcular (5A + 3B)");
            System.out.println("2. Calcular (A + B)");
            System.out.println("3. Calcular (2A - 2B)");
            System.out.println("4. Salir");
            System.out.print("Seleccione una opción: ");
            option = scanner.nextInt();

            switch (option) {
                case 1:
                 for (int i = 0; i < 3; i++) {
                        result[i] = 5 * A[i] + 3 * B[i];
                    }
                    System.out.println("Resultado (5A + 3B):");
                    printVector(result);
                    break;

             case 2:
                    for (int i = 0; i < 3; i++) {
                        result[i] = A[i] + B[i];
                    }
                 System.out.println("Resultado (A + B):");
                    printVector(result);
                    break;

                case 3:
                    for (int i = 0; i < 3; i++) {
                        result[i] = 2 * A[i] - 2 * B[i];
                    }
                    System.out.println("Resultado (2A - 2B):");
                    printVector(result);
                    break;

                case 4:
                    System.out.println("Saliendo del programa... :D");
                    break;

              default:
                    System.out.println("Opción invlida. Intente de nuevo.");
            }

        } while (option != 4);

        scanner.close();
    }

    // Método para imprimir el vector resultado
    public static void printVector(int[] vector) {
        System.out.println("(" + vector[0] + ", " + vector[1] + ", " + vector[2] + ")");
    }
}
    

    

