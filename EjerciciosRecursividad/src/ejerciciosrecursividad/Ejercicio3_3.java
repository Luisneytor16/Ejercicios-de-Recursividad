
package ejerciciosrecursividad;


public class Ejercicio3_3 {
    
    public static void main(String[] args) {
        
      int[] numeros = {2, 4, 6, 8};
        System.out.println("La suma de 2, 4, 6 y 8 es : " + sumaArray(numeros, 0));
    }
    
    public static int sumaArray(int[] arr, int index){
        
        //Caso base
        if (index == arr.length) {
            return 0;
        }
        
        //Caso recursivo
        return arr[index] + sumaArray(arr, index + 1);
    }
}
