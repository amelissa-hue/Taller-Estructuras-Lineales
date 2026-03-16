
package pkg100primerosnumeorospaares;
public class ImprimirPares {
    
    public void ImprimirNumerosPares(int []ResultadoPares){
    for( int i=0;i<100;i++){
    ResultadoPares[i] = 2 * (i + 1);
    
     } 
     }
    public void ImprimirUnaLinea(int[] ResultadoPares){
        System.out.print("una sola linea");
        for(int i = 0; i < 100; i++) {
            System.out.print(ResultadoPares[i]  +  " "); 
        }
         System.out.println();
    }
    public  void  ImprimirDiezLineas(int[] ResultadoPares){
      int contador=0; 
      for(int linea=1;linea<=10;linea++){
        System.out.println("linea" +linea+":  ");
       for(int j =0; j < 10; j++) { // 10 números por línea
                System.out.println(ResultadoPares[contador] + " ");
                contador++; // avanzar al siguiente número
         }
        
         } 
   
    }
}