
package paresascenhdentesejercicio7;

import java.util.ArrayList;

public class NumerosPares {
   
     public static ArrayList<Integer> imprmirNumerosPares(int cantidad){
      ArrayList<Integer> listaPares = new ArrayList<>();  
      int contador=1; 
      do {
       int numeroPar= 2*contador; 
       listaPares.add(numeroPar);
       System.out.println(numeroPar);
        contador++; 
      } while(contador<=cantidad);   
        
       return listaPares;
    
    }
}

