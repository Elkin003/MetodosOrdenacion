function bubbleSort(arreglo) {
    let longitud = arreglo.length;
    let huboIntercambio;
    for (let i = 0; i < longitud - 1; i++) {
        huboIntercambio = false;
        for (let j = 0; j < longitud - i - 1; j++) {
            if (arreglo[j] > arreglo[j + 1]) {
                // Intercambiar los elementos si están en el orden incorrecto
                let temporal = arreglo[j];
                arreglo[j] = arreglo[j + 1];
                arreglo[j + 1] = temporal;
                huboIntercambio = true;
            }
        }
        // Si no hubo intercambios, el arreglo ya está ordenado
        if (!huboIntercambio)
            break;
    }
}

let arreglo = generarArreglo(10);
console.log("Arreglo original:", arreglo);
bubbleSort(arreglo);
console.log("Arreglo ordenado:", arreglo);

function generarArreglo(tamano) {
    let arreglo = [];
    for (let i = 0; i < tamano; i++) {
        let numeroAleatorio = Math.floor(Math.random() * (tamano + 1));
        arreglo.push(numeroAleatorio);
    }
    return arreglo;
}
