
package matriztranspuestaejercicio14;
public class Matriz {
    private final int[][] datos;

    public Matriz(int[][] datos) {
        this.datos = datos;
    }
    
    public void mostrar() {
        for (int[] fila : datos) {
            for (int valor : fila) {
                System.out.print(valor + " ");
            }
            System.out.println();
        }
    }
    
    public Matriz transponer() {
        int filas = datos.length;
        int columnas = datos[0].length;
        int[][] transpuesta = new int[columnas][filas];

        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                transpuesta[j][i] = datos[i][j];
            }
        }
        return new Matriz(transpuesta);
    }
    
    
    
}
