class Solution:
    
    '''
    Convierte un número romano a un entero.
    @param s: str - Cadena que representa el número romano.
    @return: int - El número entero correspondiente al número romano.
    
    En numeros romanos si el valor de un simbolo es menor que el siguiente, se resta su valor.
    Si no, se suma su valor.
    
    '''

    def romanToInt(self, s: str) -> int:

        #Construimos el diccionario de numeros romanos a numero decimal
        roman = {
            'I': 1, 
            'V': 5,
            'X': 10, 
            'L': 50,
            'C': 100,
            'D': 500,
            'M': 1000
        }

        total = 0
        
        # Recorremos la cadena de caracteres
        for i in range(len(s) - 1):
            
            # Si el valor del caracter actual es menor que el siguiente, restamos su valor
            # Si no, sumamos su valor
            if roman[s[i]] < roman[s[i+1]]:
                total -= roman[s[i]]
            else:
                total += roman[s[i]]
            
            # Finalmente, sumamos el valor del último caracter
        return total + roman[s[-1]]
        
        
    # Ejemplo de uso
solution = Solution()

print(solution.romanToInt("XIII"))   # 13
print(solution.romanToInt("XXV"))  # 25
print(solution.romanToInt("MCMXCIV"))  # 1994