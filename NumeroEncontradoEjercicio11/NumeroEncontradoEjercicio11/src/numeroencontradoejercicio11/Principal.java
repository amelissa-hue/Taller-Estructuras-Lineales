
package numeroencontradoejercicio11;

import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        
        NumerosAleatorios numeros=new NumerosAleatorios(); 
        int[][] matriz = numeros.llenarMatriz();
        System.out.println("_:::_::::::::::::::::");
        System.out.print("Digite numero");
        Scanner numero=new Scanner(System.in);
        int buscado = numero.nextInt();
        
        
       System.out.println("_:::_::::::::::::::::");
       boolean resultado = numeros.EncontrarNumero(matriz, buscado); 
       System.out.println("Resultado: " + resultado);
      
    }
    
}
