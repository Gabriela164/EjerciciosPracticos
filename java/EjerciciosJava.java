import java.util.ArrayList;
import java.util.HashMap;

// Ejercicios practicos en java 
// Listas 

public class EjerciciosJava {


    public static void main(String[] args) {
        System.out.println("Ejercicios practicos en java");

        ArrayList<Integer> lista = new ArrayList<>();
        lista.add(10);
        lista.add(20);
        lista.add(30);
        System.out.println("Lista: " + lista);

        // Ejemplo con hashmap
        HashMap<String,Integer> empleadosPorNombre = new HashMap<>();
        empleadosPorNombre.put("Gabriela", 1);
        empleadosPorNombre.put("Ana", 2);
        empleadosPorNombre.put("Luis", 3);
        empleadosPorNombre.put("Carlos", 4);

        //Otros operadores 
        empleadosPorNombre.put("Ana", 5); // Actualiza el valor para la clave "Ana"
        empleadosPorNombre.remove("Luis"); // Elimina la entrada con la clave "Luis"
        int valorAna = empleadosPorNombre.get("Ana"); // Obtiene el valor asociado a


        System.out.println("Empleados por nombre: " + empleadosPorNombre);
        System.out.println("Valor asociado a 'Ana': " + valorAna);


        // Operador clear y keySet
        empleadosPorNombre.clear(); // Elimina todas las entradas del mapa
        System.out.println("Mapa despues de clear: " + empleadosPorNombre);

        empleadosPorNombre.put("Gabriela", 1);
        empleadosPorNombre.put("Ana", 2);
        empleadosPorNombre.put("Luis", 3);
        empleadosPorNombre.put("Carlos", 4);
        System.out.println("Claves en el mapa: " + empleadosPorNombre.keySet()); // Muestra todas las claves en el mapa


        //Iteramos sobre el hashmap
        for (String clave: empleadosPorNombre.keySet()){
            System.out.println("Clave: " + clave + ", Valor: " + empleadosPorNombre.get(clave));
        }
    }
}
