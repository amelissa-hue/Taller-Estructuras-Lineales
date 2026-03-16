
package ejercicio13matrizsimetrica;

import java.util.Random;

public class Matriz {
   private final int size;
    private final int[][] data;

    public Matriz(int size) {
        this.size = size;
        this.data = new int[size][size];
        fillWithRandomNumbers();
    }

    
    private void fillWithRandomNumbers() {
        Random random = new Random();
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                data[i][j] = random.nextInt(100); // valores entre 0 y 99
            }
        }
    }

   
    public boolean isSymmetric() {
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (data[i][j] != data[j][i]) {
                    return false;
                }
            }
        }
        return true;
    }

    
    public void printMatrix() {
        for (int[] row : data) {
            for (int value : row) {
                System.out.printf("%3d ", value);
            }
            System.out.println();
        }
    }

   
    public void printCorners() {
        System.out.println("Esquinas de la matriz:");
        System.out.println("Superior izquierda: " + data[0][0]);
        System.out.println("Superior derecha: " + data[0][size - 1]);
        System.out.println("Inferior izquierda: " + data[size - 1][0]);
        System.out.println("Inferior derecha: " + data[size - 1][size - 1]);
    }
 
    
    
    
    
}
