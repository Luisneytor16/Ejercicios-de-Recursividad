
package ejerciciosrecursividad;


public class Ejercicio3_1 {
    
    public static void main(String[] args) {
        
         System.out.print("Los primeros 10 numeros del fibonacci son: ");  imprimirFibonacci(10); 
    }
    
    public static int fibonacci(int n){
        //Caso base
        if ( n == 0) return 0;
        
        if(n == 1) return 1;
        
       
        //Caso recursivo
        return fibonacci(n - 1) + fibonacci(n - 2);
        
        
    }
    // Método que imprime los primeros n términos
    public static void imprimirFibonacci(int n){
        for (int i = 0; i < n; i++) {
            System.out.print(fibonacci(i) + " ");
        }
    }
}
