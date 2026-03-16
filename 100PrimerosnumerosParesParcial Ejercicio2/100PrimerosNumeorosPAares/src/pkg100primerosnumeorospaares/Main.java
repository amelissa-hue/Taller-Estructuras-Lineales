
package pkg100primerosnumeorospaares;

public class Main {
    public static void main(String[] args) {
        int[] pares = new int[100]; // almacena los 100 números pares
        ImprimirPares numerospares = new ImprimirPares(); 
        numerospares.ImprimirNumerosPares(pares);
        numerospares.ImprimirUnaLinea(pares);  
        numerospares.ImprimirNumerosPares(pares);
        numerospares.ImprimirDiezLineas(pares);
    }  
}



         
 
   
    
    
    
    
