function mergeSort(arreglo, izquierda = 0, derecha = arreglo.length - 1) {
    if (izquierda < derecha) {
        let medio = Math.floor(izquierda + (derecha - izquierda) / 2);

        // Ordenar primera y segunda mitad
        mergeSort(arreglo, izquierda, medio);
        mergeSort(arreglo, medio + 1, derecha);

        // Fusionar las mitades
        merge(arreglo, izquierda, medio, derecha);
    }
}

function merge(arreglo, izquierda, medio, derecha) {
    let tamanoIzquierda = medio - izquierda + 1;
    let tamanoDerecha = derecha - medio;

    let arregloIzquierdo = new Array(tamanoIzquierda);
    let arregloDerecho = new Array(tamanoDerecha);

    for (let i = 0; i < tamanoIzquierda; i++) {
        arregloIzquierdo[i] = arreglo[izquierda + i];
    }
    for (let j = 0; j < tamanoDerecha; j++) {
        arregloDerecho[j] = arreglo[medio + 1 + j];
    }

    let i = 0, j = 0;
    let k = izquierda;

    while (i < tamanoIzquierda && j < tamanoDerecha) {
        if (arregloIzquierdo[i] <= arregloDerecho[j]) {
            arreglo[k] = arregloIzquierdo[i];
            i++;
        } else {
            arreglo[k] = arregloDerecho[j];
            j++;
        }
        k++;
    }

    while (i < tamanoIzquierda) {
        arreglo[k] = arregloIzquierdo[i];
        i++;
        k++;
    }

    while (j < tamanoDerecha) {
        arreglo[k] = arregloDerecho[j];
        j++;
        k++;
    }
}

let arreglo = generarArreglo(10);
console.log("Arreglo original:", arreglo);
mergeSort(arreglo);
console.log("Arreglo ordenado:", arreglo);

function generarArreglo(tamano) {
    let arreglo = [];
    for (let i = 0; i < tamano; i++) {
        let numeroAleatorio = Math.floor(Math.random() * (tamano + 1));
        arreglo.push(numeroAleatorio);
    }
    return arreglo;
}
