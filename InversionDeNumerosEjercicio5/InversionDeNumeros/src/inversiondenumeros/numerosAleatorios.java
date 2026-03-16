
package inversiondenumeros;
public class numerosAleatorios {
    public void llenarArregloConAleatorios(int []arregloNumeros){
    for(int i=0;i<arregloNumeros.length;i++){
       arregloNumeros [i]=(int)(Math.random()* 20) + 1;
        System.out.print(arregloNumeros[i]+"   ");
     } 
        System.out.println();
 }
public long[] InvertirNumeros(int[]arregloNumeros){
    //crear otro nuevo arreglo// 
      long [] invertir;
       invertir= new long[arregloNumeros.length];
       for(int i=0;i<arregloNumeros.length;i++){
       invertir[i]= arregloNumeros[arregloNumeros.length - 1 - i];
  
       }
   
       return invertir; 
 }
public void ImprimirNumerosInvertidos(long  [] invertir){
   
    for(int i=0;i<invertir.length;i++){
       System.out.println(":::::::::::::::::::::::::::::::Numeros invertidos");
      System.out.print( invertir[i]+"");
    }  
     
    }
}
     
    
    

