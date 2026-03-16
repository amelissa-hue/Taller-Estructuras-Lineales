
package numeroencontradoejercicio11;

import java.util.Random;

public class NumerosAleatorios {
    
    public int[][] llenarMatriz(){
    int[][] matriz = new int[5][5];//inicalizamos la matriz
    Random random=new Random(); 
    for(int filas=0;filas<matriz.length;filas++){
        for(int columnas=0;columnas<matriz[filas].length;columnas++){
          matriz[filas][columnas] = random.nextInt(100) + 1; 
          System.out.print(matriz[filas][columnas]+ " ");
        }    
        System.out.println();
    }
        return matriz;  
    }
    
    
    
  public boolean EncontrarNumero(int matriz[][], int numero){
        boolean encontrado = false;
        for (int fila = 0; fila < matriz.length; fila++) {
      for(int columna=0;columna<matriz[fila].length;columna++){
         if (matriz[fila][columna] == numero) { 
             System.out.println("numero encontrado en fila " + fila + ", columna " + columna);
                encontrado = true;
                break; // salir del bucle de columas
         }
      }
           if (encontrado) break;//salir del bloque de filas
    
     }    
    
      if (!encontrado){//diferente a encontrado 
              System.out.print("El numero no se encontro");
         
      }
        return encontrado;
   }
  
}
