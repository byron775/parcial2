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
public class Parcial2 {

    static int[][] A = {
        {2, 3, 1},
        {4, 0, 5}
    };

    static int[][] B = {
        {0, 4, 3},
        {1, 6, 2}
    };

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcion;

        do {
            mostrarMenu();
            System.out.print("Seleccione una opción :D : ");
            opcion = scanner.nextInt();

            switch (opcion) {
                case 1:
                  System.out.println("Resultado de 2A + 3B:");
                    imprimirMatriz(sumarMatrices(escalarMatriz(A, 2), escalarMatriz(B, 3)));
                    break;
              case 2:
                   System.out.println("Resultado de A - B:");
                    imprimirMatriz(restarMatrices(A, B));
                    break;
             case 3:
                    System.out.println("Resultado de 4A - 3B:");
                    imprimirMatriz(restarMatrices(escalarMatriz(A, 4), escalarMatriz(B, 3)));
                    break;
                case 4:
                    System.out.println("Saliendo   del programa...");
                    break;
                   default:
                    System.out.println(" Opción inválida.");
            }

                if (opcion != 4) {
                  System.out.print("¿Desea salir? (s/n): ");
                char salir = scanner.next().charAt(0);
                if (salir == 's' || salir == 'S') {
                    opcion = 4;
                }
            }

        } while (opcion != 4);
    }

       public static void mostrarMenu() {
        System.out.println("\n--- MENÚ DE OPERACIONES ---");
        System.out.println("1. 2A + 3B");
        System.out.println("2. A - B");
           System.out.println("3. 4A - 3B");
          System.out.println("4. Salir");
    }

      public static int[][] escalarMatriz(int[][] matriz, int escalar) {
        int filas = matriz.length;
        int columnas = matriz[0].length;
        int[][] resultado = new int[filas][columnas];

        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                resultado[i][j] = matriz[i][j] * escalar;
         }
        }

        return resultado;
    }

    public static int[][] sumarMatrices(int[][] matriz1, int[][] matriz2) {
        int filas = matriz1.length;
        int columnas = matriz1[0].length;
        int[][] resultado = new int[filas][columnas];

        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                resultado[i][j] = matriz1[i][j] + matriz2[i][j];
            }
        }

        return resultado;
    }

    public static int[][] restarMatrices(int[][] matriz1, int[][] matriz2) {
        int filas = matriz1.length;
        int columnas = matriz1[0].length;
        int[][] resultado = new int[filas][columnas];

        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                resultado[i][j] = matriz1[i][j] - matriz2[i][j];
            }
        }

        return resultado;
    }

    public static void imprimirMatriz(int[][] matriz) {
        for (int[] fila : matriz) {
            for (int valor : fila) {
                System.out.print(valor + "\t");
            }
            System.out.println();
        }
    }
}