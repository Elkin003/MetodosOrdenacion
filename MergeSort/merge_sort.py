import random

def merge_sort(arreglo, izquierda, derecha):
    if izquierda < derecha:
        medio = izquierda + (derecha - izquierda) // 2
        
        # Ordenar primera y segunda mitad
        merge_sort(arreglo, izquierda, medio)
        merge_sort(arreglo, medio + 1, derecha)
        
        # Fusionar las mitades
        merge(arreglo, izquierda, medio, derecha)

def merge(arreglo, izquierda, medio, derecha):
    tamano_izquierda = medio - izquierda + 1
    tamano_derecha = derecha - medio
    
    arreglo_izquierdo = [0] * tamano_izquierda
    arreglo_derecho = [0] * tamano_derecha
    
    for i in range(tamano_izquierda):
        arreglo_izquierdo[i] = arreglo[izquierda + i]
        
    for j in range(tamano_derecha):
        arreglo_derecho[j] = arreglo[medio + 1 + j]
        
    i = 0
    j = 0
    k = izquierda
    
    while i < tamano_izquierda and j < tamano_derecha:
        if arreglo_izquierdo[i] <= arreglo_derecho[j]:
            arreglo[k] = arreglo_izquierdo[i]
            i += 1
        else:
            arreglo[k] = arreglo_derecho[j]
            j += 1
        k += 1
        
    while i < tamano_izquierda:
        arreglo[k] = arreglo_izquierdo[i]
        i += 1
        k += 1
        
    while j < tamano_derecha:
        arreglo[k] = arreglo_derecho[j]
        j += 1
        k += 1

def generarArreglo(tamano):
    arreglo = []
    for i in range(tamano):
        arreglo.append(random.randint(0, tamano))
    return arreglo

arreglo = generarArreglo(10)
print("Arreglo original:", arreglo)
merge_sort(arreglo, 0, len(arreglo) - 1)
print("Arreglo ordenado:", arreglo)
