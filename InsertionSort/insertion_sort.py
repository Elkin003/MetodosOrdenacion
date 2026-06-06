import random

def insertion_sort(arreglo):
    for i in range(1, len(arreglo)):
        elemento_actual = arreglo[i]
        j = i - 1
        # Mover los elementos que son mayores que elemento_actual a una posición adelante
        while j >= 0 and arreglo[j] > elemento_actual:
            arreglo[j + 1] = arreglo[j]
            j -= 1
        arreglo[j + 1] = elemento_actual

def generarArreglo(tamano):
    arreglo = []
    for i in range(tamano):
        arreglo.append(random.randint(0, tamano))
    return arreglo

arreglo = generarArreglo(10)
print("Arreglo original:", arreglo)
insertion_sort(arreglo)
print("Arreglo ordenado:", arreglo)
