
package sumamediaejercicio6;

import java.util.ArrayList;

public class SumaMediaEjercicio6 {
    public static void main(String[] args) {
    Aleatorio aleatorio = new Aleatorio();
     int[] generarNumeros = new int[20];
     aleatorio.numerosAleatorios(generarNumeros);
     aleatorio.MostrarNumeros(generarNumeros);
     aleatorio.SumarNumeros(generarNumeros);
     aleatorio.encontrarMedia(generarNumeros); 
     
        
        
    }
    
}
