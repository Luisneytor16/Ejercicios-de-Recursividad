
package ejerciciosrecursividad;


public class Ejercicio2_3 {
    
    public static void main(String[] args) {
        
        System.out.println("La el resultado de la potencia de 2 la 5 es: " + potencia(2,5));
        System.out.println("La el resultado de la potencia de 2 la 6 es: " + potencia(2,6));
        System.out.println("La el resultado de la potencia de 2 la 7 es: " + potencia(2,7));

    }
    
    public static int potencia(int base, int exponente){
        
        //Caso base
        if ( exponente == 0){
            return 1;
        }
        
        //Caso recursivo
        return base * potencia(base, exponente - 1);
    }
    
}
