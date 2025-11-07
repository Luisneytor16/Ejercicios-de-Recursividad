
package ejerciciosrecursividad;


public class Ejercicio3_4 {
    
    public static void main(String[] args) {
        
         String palabraOriginal = "Reconocer";
         String palabraInvertida = invertirCadena(palabraOriginal);
         
         System.out.println("" + palabraOriginal.equalsIgnoreCase(palabraInvertida));
         if(palabraOriginal.equalsIgnoreCase(palabraInvertida)){
             System.out.println("Es palindromo");
         }else{
             System.out.println("No es palindromo");
         }
    }
    
   public static boolean esPalindromo(String texto){
       
       //Caso base
       if(texto.length() <= 1){
           return true;
       }
       
       if(texto.charAt(0) != texto.charAt(texto.length() - 1)){
           return false;
       }
       
       //Caso recursirvo
       return esPalindromo(texto.substring(1, texto.length() - 1));
   }
   
    public static String invertirCadena(String texto){
        
        if ( texto.isEmpty() ||texto.length() == 1) {
            return texto;
        }
        
        return texto.charAt(texto.length() - 1) + invertirCadena(texto.substring(0, texto.length() - 1));
    }
}
