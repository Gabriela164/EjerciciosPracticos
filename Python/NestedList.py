if __name__ == '__main__':
    
    score_list = []
    name_list = []
    
    dictionary = {}
    
    for _ in range(int(input())):
        
        name = input()
        score = float(input())
        
        score_list.append(score)
        name_list.append(name)
        
        dictionary[name] = score 
        
    
    # Ordenamos y eliminamos duplicados de la lista de puntaje (score)
    sin_duplicados = list(set(score_list)) 
    sin_duplicados.sort()
    
    # Obtenemos los nombres de los estudiantes con la segunda calificación más baja
    result = [nombre for nombre, nota in dictionary.items() if nota == sin_duplicados[1]]
    
    # Ordenamos la lista de forma alfabética
    result.sort()
    
    
    print("\n".join(result))
       
        
        