
package intercambiosfilas;

import java.util.Random;
import java.util.Scanner;

public class IntercambiarFilas{
   
    private int[][] matrix;
    private int rows;
    private int cols;
    private static final int MAX_VALUE = 99;

    public void execute() {
        leerDimensiones();
        generarDatos();
        imprimir("Matriz antes del intercambio");
        intercambiarFilas();
        imprimir("Matriz después de intercambiar fila 0 y fila 1");
    }

    private void leerDimensiones() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ingrese número de filas (m): ");
        rows = scanner.nextInt();
        System.out.print("Ingrese número de columnas (n): ");
        cols = scanner.nextInt();
    }

    private void generarDatos() {
        Random random = new Random();
        matrix = new int[rows][cols];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                matrix[i][j] = random.nextInt(MAX_VALUE) + 1;
            }
        }
    }

    private void intercambiarFilas() {
        if (rows >= 2) { 
            int[] temp = matrix[0];
            matrix[0] = matrix[1];
            matrix[1] = temp;
        }
    }

    private void imprimir(String etiqueta) {
        System.out.println("--/////- " + etiqueta + " -////--");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.printf("%4d", matrix[i][j]);
            }
            System.out.println();
        }
        System.out.println();
    }
    
    
    
    
    
}
