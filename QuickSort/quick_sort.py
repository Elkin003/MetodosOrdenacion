import random

def partition(arreglo, inicio, fin):
    pivote = arreglo[fin]
    i = inicio - 1
    for j in range(inicio, fin):
        if arreglo[j] <= pivote:
            i += 1
            # Intercambiar
            arreglo[i], arreglo[j] = arreglo[j], arreglo[i]
    # Intercambiar con el pivote
    arreglo[i + 1], arreglo[fin] = arreglo[fin], arreglo[i + 1]
    return i + 1

def quick_sort(arreglo, inicio, fin):
    if inicio < fin:
        indice_pivote = partition(arreglo, inicio, fin)
        quick_sort(arreglo, inicio, indice_pivote - 1)
        quick_sort(arreglo, indice_pivote + 1, fin)

def generarArreglo(tamano):
    arreglo = []
    for i in range(tamano):
        arreglo.append(random.randint(0, tamano))
    return arreglo

arreglo = generarArreglo(10)
print("Arreglo original:", arreglo)
quick_sort(arreglo, 0, len(arreglo) - 1)
print("Arreglo ordenado:", arreglo)
