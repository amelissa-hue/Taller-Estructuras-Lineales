
package mayorfrecuenciaejercicio8;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

   public class FrecuenciaNumeros {
    public static ArrayList<Integer>generarListaAleatoria(int cantidad, int limite){
        ArrayList<Integer> lista = new ArrayList<>();
        Random random = new Random();
        for (int i = 0; i < cantidad; i++) {
        lista.add(random.nextInt(limite) + 1);
    }
        return lista; 
    }
 
  public static   Map<Integer, Integer> calcularFrecuencia(ArrayList<Integer>lista){
      Map <Integer, Integer> frecuencia=new HashMap<>(); 
      for (int numero :lista ){
      frecuencia.put(numero, frecuencia.getOrDefault(numero, 0)+1);
      }
      
        return frecuencia;
    } 
   
    //mostrar la tabla de frecuencias// 
  public static void mostrarTablaFrecuencia(Map<Integer, Integer> frecuencia, int limite){
    System.out.println("numero| frecuencia");
    System.out.println("-------------------");
    for (int i = 1; i <= limite; i++) {
        int veces = frecuencia.getOrDefault(i, 0);
        System.out.printf("%-6d | %-6d%n", i, veces);
    }
      System.out.println("-------------------%frecuencia%");
}
    public static void mostrarNumeroMasFrecuente(Map<Integer, Integer> frecuencia) {
        int numeroMasFrecuente = -1;
        int maxFrecuencia = 0;

        for (Map.Entry<Integer, Integer> entry : frecuencia.entrySet()) {
            if (entry.getValue() > maxFrecuencia) {
                maxFrecuencia = entry.getValue();
                numeroMasFrecuente = entry.getKey();
            }
        }
        System.out.print("-----------------------------------------");
        System.out.println("el numero que mas se repite es : " + numeroMasFrecuente + " con frecuencia: " + maxFrecuencia);

    }
   }
 