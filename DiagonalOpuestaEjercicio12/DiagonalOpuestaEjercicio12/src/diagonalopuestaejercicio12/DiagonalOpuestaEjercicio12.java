
package diagonalopuestaejercicio12;

import java.util.Scanner;


public class DiagonalOpuestaEjercicio12 {

    
    public static void main(String[] args) {
      Scanner numero = new Scanner(System.in);
        System.out.print("ingrese el tamano la matriz (n): ");
        int tamanoMatriz = numero.nextInt();  
        NumerosAleatorios matriz = new NumerosAleatorios(tamanoMatriz); // objeto con inicialización automática

        System.out.println("\n Matriz Original:");
        matriz.mostrar();

        int sumaDiagonal = matriz.sumarDiagonalSecundaria();
        System.out.println("\n La sumatoria de la diagonal secundaria es: " + sumaDiagonal);
        
        


    }
    
}
