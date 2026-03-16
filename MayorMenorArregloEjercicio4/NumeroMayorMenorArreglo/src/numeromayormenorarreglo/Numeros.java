
package numeromayormenorarreglo;


public class Numeros {
    
    
     public void ImprimirNumeros(int[]NumerosAleatorios){
      //numeros aleatorios// 
     for(int i=0;i<NumerosAleatorios.length;i++){
      NumerosAleatorios[i]=(int)(Math.random() * 101) - 50; //numeros aleatorios dentro del arraylist//
         System.out.println(NumerosAleatorios[i]);
     }
   }
   public void ImprimirMayorMenor(int[]NumerosAleatorios){
     int mayor=NumerosAleatorios[0];
     int menor=NumerosAleatorios[0];
      
     for(int i=1;i<NumerosAleatorios.length;i++){ 
       if (NumerosAleatorios[i]<menor){
          menor=NumerosAleatorios[i];
     }
     
      if (NumerosAleatorios[i]>mayor){
          mayor=NumerosAleatorios[i];
     }
                                                }
     System.out.print("mayor:"+ ":" + mayor);
     System.out.print("menor:"+ ":"  + menor);
   }
} 
