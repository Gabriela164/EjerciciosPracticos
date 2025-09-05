public class Palindromo {
    //public boolean isPalindrome(int x) {
        
    //}


    /*public static boolean isPalindrome(int num) {

        //Lo convierte a string 
        String original = Integer.toString(num);


        // usa StringBuilder para manipular la cadena, lo inverte y lo vuelve a 
        // convertir a string 
        String reversed = new StringBuilder(original).reverse().toString();
        return original.equals(reversed);
    }*/


    // Usando logica 

    public static boolean isPalindrome(int num) {
        // Convierte el número a positivo para manejar números negativos
        int originalNum = Math.abs(num);
        int reverse = 0; 
 
        // Itera sobre cada digito del numero. Hasta que num sea 0
        while (num != 0) {

            //Recupera el el ultimo digito con modulo 10
            int lastDigit = num % 10;

            // Construye el numero al reves multiplicando el numero actual por 10 y sumando el ultimo digito
            reverse = reverse * 10 + lastDigit;

            // Elimina el ultimo digito del numero dividiendolo entre 10
            num /= 10;
        }
 
        return originalNum == reverse;
    }

    public static void main(String args[]){
        int numero = 12121;

        System.out.println("El numero: " + Integer.toString(numero)+ " es palindromo? " + isPalindrome(numero));

    }

}
