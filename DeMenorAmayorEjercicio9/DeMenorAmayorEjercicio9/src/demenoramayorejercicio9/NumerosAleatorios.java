
package demenoramayorejercicio9;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

public class NumerosAleatorios {
    ArrayList<Integer> lista = new ArrayList<>();
    
   
        Random random = new Random();
        
        public void generarNumeros(){
        for (int i = 0; i < 20; i++) {
            lista.add(random.nextInt(100) + 1);
        }
        System.out.println("Lista inicial : " + lista);
    
        }
        public void MenoraMayor(){
        System.out.print("-------------");
        ArrayList<Integer> listaAscendente = new ArrayList<>(lista);
        Collections.sort(listaAscendente);
        System.out.println("Lista ordenada de menor a mayor: " + listaAscendente);
        System.out.print("-------------");
        }
       
        public void MayoraMenor(){
        System.out.print("-----------");
        ArrayList<Integer> listaDescendiente = new ArrayList<>(lista);
        Collections.sort(listaDescendiente);
        Collections.sort(listaDescendiente, Collections.reverseOrder());
        System.out.println("Lista ordenada de mayor a menor: " + listaDescendiente);
        System.out.print("-------------");
        
        }
        
        
        public void ArreglosParesImpares(){
        System.out.print("-----------------");
        ArrayList<Integer> listaPares = new ArrayList<>();
        ArrayList<Integer> listaImpares = new ArrayList<>();
        System.out.print("-------------");
        for (int numero:lista){
          if(numero%2==0){
           listaPares.add(numero);
          }
          else{
          listaImpares.add(numero);
          
          } 
        }
        System.out.print("---------------");
        System.out.print("arreglo de Pares"+listaPares);
        System.out.print("arreglo de Impares"+listaImpares);
        System.out.print("------------------");
        }
        
}
