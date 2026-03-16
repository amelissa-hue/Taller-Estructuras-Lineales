
package matriztranspuestaejercicio14;
public class principal {
    public static void main(String[] args) {
       int[][] valores = {
            {1, 2, 3},
            {4, 5, 6},
            {8, 4,3},
            {3, 5, 6},
            {2, 7, 2}
            
        };
       
       Matriz matriz = new Matriz(valores);
       
       System.out.print(":::::::::::::::::::::::::::::::::");
       System.out.println("Matriz original:");
        matriz.mostrar();
       System.out.print(":::::::::::::::::::::::::::::::::");
        System.out.println("\n  Matriz transpuesta:");
        Matriz transpuesta = matriz.transponer();
        transpuesta.mostrar();
        

    }
    
}
