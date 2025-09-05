persona = {"nombre": "Juan", "edad": 25, "ciudad": "Madrid"}

# print(persona.keys())    # Imprime dict_keys(["nombre", "edad", "ciudad"])
# print(persona.values())  # Imprime dict_values(["Juan", 25, "Madrid"])
# print(persona.items())   # Imprime dict_items([("nombre", "Juan"), ("edad", 25), ("ciudad", "Madrid")])

# persona.update({"profesion": "Ingeniero"})
# persona.update({"error":"Gabriela"})
# print(persona)  # Imprime {"nombre": "Juan", "edad": 25, "ciudad": "Madrid", "profesion": "Ingeniero"}

#Para crear conjuntos con llaves o set()
# frutas = {"manzana", "banana", "naranja"}
# numeros = set([1, 2, 3, 4, 5])

# conjunto1 = {1,2,3}
# conjunto2 = {3,4,5}

# union = conjunto1 | conjunto2
# print(union)

# interseccion = conjunto1 & conjunto2
# print(interseccion)

# diferencia = conjunto1 - conjunto2
# print(diferencia)

# diferencia_simetrica = conjunto1 ^ conjunto2
# print(diferencia_simetrica)

# frutas.add("pera")
# print(frutas)

# frutas.remove("banana")
# print(frutas)

# frutas.discard("manzana")
# print(frutas)

# frutas.clear()
# print(frutas)

# sumar = lambda x:x + 3

# print(sumar(5))

#documentacion

def area_rectangulo(base,altura):
    """
    Calcula el area de un rectangulo

    Args:
        base (float): La base del rectangulo
        altura (floar): La altura del rectangulo_
    Returns:
        float: El area del rectángulo
    """
    return base * altura

#Esta funcion acepta varios argumentos
def suma_variable(*numeros):
    total = 0
    for numero in numeros:
        total += numero
    return total


# print(suma_variable(1, 2, 3))  # Imprime 6
# print(suma_variable(4, 5, 6, 7))  # Imprime 22

#Manejo de excepciones

# try: 
#     #Codigo que puede generar una excepcion
#     resultado = 10/0
#     print(resultado)
# except ZeroDivisionError:
#     print("Error:Division por cero")
# except ValueError:
#     print("Error:Valor invalido")

#El bloque finally siempre se ejecuta, normalmente se ocupa para
#liberar recyrsos o limpieza
# try:
#     archivo = open("archivo.txt", "r")
# except FileNotFoundError:
#     print("Error: Archivo no encontrado")
# finally:
#     archivo.close()

import random
import datetime


numero_aleatorio = random.randint(1, 10)
print(numero_aleatorio)  # Imprime un número entero aleatorio entre 1 y 10


fecha_actual = datetime.datetime.now()
print(fecha_actual)  # Imprime la fecha y hora actual

lista = [1,2,3]
lista.append(4)
print(lista)