
package ejerciciosrecursividad;


public class Ejercicio2_1 {

    public static void main(String[] args) {
        
        System.out.println("El facorial de 9! es: " + factorial(9));
        System.out.println("El facorial de 11! es: " + factorial(11));
        System.out.println("El facorial de 12! es: " + factorial(12));
    }
    
    public static int factorial(int n){
        
        //Caso base
        if (n ==0 || n == 1){
            return 1;
        }
        
        //Caso recursivo
        return n * factorial(n-1);
    }
}
