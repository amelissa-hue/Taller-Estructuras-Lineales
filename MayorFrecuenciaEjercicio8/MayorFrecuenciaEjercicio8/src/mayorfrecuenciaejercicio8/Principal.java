
package mayorfrecuenciaejercicio8;

import java.util.ArrayList;
import java.util.Map;

public class Principal {
    public static void main(String[] args) {
        ArrayList<Integer> lista = FrecuenciaNumeros.generarListaAleatoria(100, 20);
        System.out.println("Lista generada: " + lista);
        
        Map<Integer, Integer> frecuencia = FrecuenciaNumeros.calcularFrecuencia(lista);
        FrecuenciaNumeros.mostrarTablaFrecuencia(frecuencia, 20);
        FrecuenciaNumeros.mostrarNumeroMasFrecuente(frecuencia);
        
        
        
        
    }
    
}
