
package paresascenhdentesejercicio7;

import java.util.ArrayList;
import java.util.Scanner;
import static paresascenhdentesejercicio7.NumerosPares.imprmirNumerosPares;


public class Principal {
    public static void main(String[] args) {
      System.out.println("ArrayList Original"); 
      ArrayList<Integer> pares = imprmirNumerosPares(20);
      
        //ubicar posicion//
        Scanner numero = new Scanner(System.in);
        System.out.print("Ingrese numero: ");
        int nuevoNumero = numero.nextInt();
        
        int posicion = 0;
        while (posicion < pares.size() && pares.get(posicion) < nuevoNumero) {
            posicion++;
        }
        
        pares.add(posicion, nuevoNumero);
        System.out.println("ArrayList insertado: " + pares);
        
       //ingrese numero para eliminar//
        System.out.print("ingrese un numero para elminar");
        int numeroEliminado=numero.nextInt();
        
        if (pares.contains(numeroEliminado)) {
          pares.remove(Integer.valueOf(numeroEliminado)); 
            System.out.println("El numero fue eliminado"+numeroEliminado);
        } else {
            System.out.println("el numero no se encuntra en la lista pares");
        }
      
       //actualizar arraylist//
       
       System.out.println(pares);
    }
    
}
