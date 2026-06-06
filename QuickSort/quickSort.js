function quickSort(arreglo, inicio = 0, fin = arreglo.length - 1) {
    if (inicio < fin) {
        let indicePivote = partition(arreglo, inicio, fin);

        quickSort(arreglo, inicio, indicePivote - 1);
        quickSort(arreglo, indicePivote + 1, fin);
    }
}

function partition(arreglo, inicio, fin) {
    let pivote = arreglo[fin];
    let i = inicio - 1;

    for (let j = inicio; j < fin; j++) {
        if (arreglo[j] <= pivote) {
            i++;
            // Intercambiar
            let temporal = arreglo[i];
            arreglo[i] = arreglo[j];
            arreglo[j] = temporal;
        }
    }

    // Intercambiar con el pivote
    let temporal = arreglo[i + 1];
    arreglo[i + 1] = arreglo[fin];
    arreglo[fin] = temporal;

    return i + 1;
}

let arreglo = generarArreglo(10);
console.log("Arreglo original:", arreglo);
quickSort(arreglo);
console.log("Arreglo ordenado:", arreglo);

function generarArreglo(tamano) {
    let arreglo = [];
    for (let i = 0; i < tamano; i++) {
        let numeroAleatorio = Math.floor(Math.random() * (tamano + 1));
        arreglo.push(numeroAleatorio);
    }
    return arreglo;
}
