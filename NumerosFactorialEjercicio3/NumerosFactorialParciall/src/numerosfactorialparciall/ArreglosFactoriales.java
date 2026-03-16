
package numerosfactorialparciall;
public class ArreglosFactoriales {
   public void NumerosAleatorios(int[]NumerosAleatorios){
     
      for(int i=0; i<NumerosAleatorios.length;i++){
       NumerosAleatorios[i]  = (int)(Math.random() * 20) + 1;
        System.out.println(NumerosAleatorios[i]); 
        }
      
      } 
      
    public void NumerosFactoriales(int[]NumerosFactoriales){
         long [] factoriales;
       factoriales = new long[NumerosFactoriales.length];
        
         
         for(int i=0; i< NumerosFactoriales.length;i++ ){
           factoriales[i] =(long)calcularFactorial(NumerosFactoriales[i]);
           System.out.print(factoriales[i] +":   "); 
         }
     
     } 
        public long calcularFactorial(long numero) {
        long resultado = 1;
        for (int i = 1; i <= numero; i++) {
            resultado *= i;
        }
        return resultado;
    }
}



