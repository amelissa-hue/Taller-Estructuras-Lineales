package diagonalopuestaejercicio12;


import java.util.Random;


public class NumerosAleatorios {
     private int[][] datos; //

     public NumerosAleatorios(int n) {
        datos = new int[n][n];
        inicializar(); // se llama automáticamente
    }
    private void inicializar() {
        Random rand = new Random();
        for (int i = 0; i < datos.length; i++) {
            for (int j = 0; j < datos[i].length; j++) {
                datos[i][j] = rand.nextInt(101) - 50; 
            }
        }
    }
    
   public void mostrar() {
        for (int[] fila : datos) {
            for (int valor : fila) {
              System.out.printf("%4d", valor);
            }
            System.out.println();
        }
    }
   public int sumarDiagonalSecundaria() {
        int suma = 0;
        int n = datos.length;
        for (int i = 0; i < n; i++) {
            suma += datos[i][n - 1 - i];
        }
        return suma;
    }
}
   
    


