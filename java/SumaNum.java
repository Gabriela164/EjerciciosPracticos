import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

public class SumaNum {
    
    /*
     * Dado un array de enteros nums y un entero objetivo target,
     * devuelve los índices de los dos números de tal manera que sumen target.
     * Tenemos dos soluciones: una con tiempo O(n²) y otra con tiempo O(n)
     */


    public static void main(String[] args) {


        //Esto toma tiempo O(n²)
        // Itera sobre cada par de números en el arreglo y verifica si su suma es igual a target
        int[] nums = {1, 3, 5};
        ArrayList<Integer> result = new ArrayList<>();
        int suma = 6;

        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[i] + nums[j] == suma) {
                    result.add(i);
                    result.add(j);
                }
            }
        }
        
        System.out.println(result);

        //Esto toma tiempo O(n)
        int[] nums2 = {1, 2, 9, 5};
        int suma2 = 7;  

        //Creamos un HashMap para almacenar los números y sus índices
        HashMap<Integer, Integer> map = new HashMap<>();
        int[] result_2 = new int[2];
        
        // Iteramos sobre el arreglo
        for (int i = 0; i < nums2.length; i++) {

            // Calculamos el complemento que necesitamos para llegar a la suma
            int complemento = suma2 - nums2[i];

            // Si el complemento ya está en el mapa, hemos encontrado la solución
            if (map.containsKey(complemento)) {
                result_2[0] = map.get(complemento);  //Obtiene el indice del complemento
                result_2[1] = i;                     //Obtiene el indice del numero actual
            }

            // Si no, añadimos el número actual y su índice al mapa
            map.put(nums2[i], i);

        }

        // Convertimos el arreglo resultado a una cadena para imprimirlo
        System.out.println(Arrays.toString(result_2));
    }
}
