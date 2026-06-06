function insertionSort(arreglo) {
    let longitud = arreglo.length;
    for (let i = 1; i < longitud; i++) {
        let elementoActual = arreglo[i];
        let j = i - 1;
        // Mover los elementos que son mayores que elementoActual a una posición adelante
        while (j >= 0 && arreglo[j] > elementoActual) {
            arreglo[j + 1] = arreglo[j];
            j = j - 1;
        }
        arreglo[j + 1] = elementoActual;
    }
}

let arreglo = generarArreglo(10);
console.log("Arreglo original:", arreglo);
insertionSort(arreglo);
console.log("Arreglo ordenado:", arreglo);

function generarArreglo(tamano) {
    let arreglo = [];
    for (let i = 0; i < tamano; i++) {
        let numeroAleatorio = Math.floor(Math.random() * (tamano + 1));
        arreglo.push(numeroAleatorio);
    }
    return arreglo;
}
