
package ejerciciosrecursividad;


public class Ejercicio3_2 {
    
    public static void main(String[] args) {
        
         System.out.println(invertirCadena("HOLA")); 
    }
    
    public static String invertirCadena(String texto){
        
        //Caso base
        if ( texto.isEmpty() ||texto.length() == 1) {
            return texto;
        }
        
        //Caso recursivo
        return texto.charAt(texto.length() - 1) + invertirCadena(texto.substring(0, texto.length() - 1));
    
    }
}
