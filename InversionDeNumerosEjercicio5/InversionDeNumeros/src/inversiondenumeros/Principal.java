
package inversiondenumeros;
public class Principal {
    public static void main(String[] args) {
      int arregloNumeros[] = new int[25]; 
      numerosAleatorios numero= new numerosAleatorios ();
      numero.llenarArregloConAleatorios(arregloNumeros);
      long[] invertido = numero.InvertirNumeros(arregloNumeros);
      numero.ImprimirNumerosInvertidos(invertido);
    }
    
}
