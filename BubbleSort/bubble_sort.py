import random

def bubble_sort(arreglo):
    longitud = len(arreglo)
    for i in range(longitud - 1):
        hubo_intercambio = False
        for j in range(longitud - i - 1):
            if arreglo[j] > arreglo[j + 1]:
                # Intercambiar los elementos si están en el orden incorrecto
                arreglo[j], arreglo[j + 1] = arreglo[j + 1], arreglo[j]
                hubo_intercambio = True
        # Si no hubo intercambios, el arreglo ya está ordenado
        if not hubo_intercambio:
            break

def generarArreglo(tamano):
    arreglo = []
    for i in range(tamano):
        arreglo.append(random.randint(0, tamano))
    return arreglo

arreglo = generarArreglo(10)
print("Arreglo original:", arreglo)
bubble_sort(arreglo)
print("Arreglo ordenado:", arreglo)
