
package ejerciciosrecursividad;


public class Ejercicio2_2 {
    
    public static void main(String[] args) {
        
        System.out.println("La suma de 1 a 5 es: " + sumaHastaN(5));
        System.out.println("La suma de 1 a 6 es: " + sumaHastaN(6));
        System.out.println("La suma de 1 a 7 es: " + sumaHastaN(7));
    }
    
    public static int sumaHastaN(int n){
        
        //Caso base
        if ( n == 1){
            return 1;
        }
        
        //Caso recursivo
        return n + sumaHastaN(n - 1);
    }
}
