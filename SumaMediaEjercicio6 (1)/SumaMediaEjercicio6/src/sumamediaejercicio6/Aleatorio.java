
package sumamediaejercicio6;
public class Aleatorio {
    public void numerosAleatorios(int[] generarNumeros){
        for(int i=0; i< generarNumeros.length;i++){
         generarNumeros[i]= (int)(Math.random()* 21) -10;
         if(generarNumeros[i]==10){
           break;
         }
         
         }
    }
         
    public void MostrarNumeros(int[] generarNumeros){
       for(int i=0; i< generarNumeros.length;i++){
           System.out.println(generarNumeros[i]);
         }
     }
    
    public int SumarNumeros(int[] generarNumeros){
        int suma = 0;
        for(int i = 0; i< generarNumeros.length; i++){
        suma += generarNumeros[i];
    }
        System.out.println("Suma: " + suma);
        return suma;
    }
    
    public void encontrarMedia(int[] generarNumeros){
         int suma = SumarNumeros(generarNumeros); 
         int media= suma/generarNumeros.length;
         System.out.println("Media: " + media);
    } 
      
    
    
    }
    
    
    
     
        
        
        
  
      
    
    
    
    
    
    

