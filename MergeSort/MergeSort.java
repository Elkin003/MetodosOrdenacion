import java.util.Arrays;

public class MergeSort {
    public static void mergeSort(int[] arreglo, int izquierda, int derecha) {
        if (izquierda < derecha) {
            int medio = izquierda + (derecha - izquierda) / 2;

            // Ordenar primera y segunda mitad
            mergeSort(arreglo, izquierda, medio);
            mergeSort(arreglo, medio + 1, derecha);

            // Fusionar las mitades
            merge(arreglo, izquierda, medio, derecha);
        }
    }

    private static void merge(int[] arreglo, int izquierda, int medio, int derecha) {
        int tamanoIzquierda = medio - izquierda + 1;
        int tamanoDerecha = derecha - medio;

        int[] arregloIzquierdo = new int[tamanoIzquierda];
        int[] arregloDerecho = new int[tamanoDerecha];

        for (int i = 0; i < tamanoIzquierda; ++i)
            arregloIzquierdo[i] = arreglo[izquierda + i];
        for (int j = 0; j < tamanoDerecha; ++j)
            arregloDerecho[j] = arreglo[medio + 1 + j];

        int i = 0, j = 0;
        int k = izquierda;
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

    public static void main(String[] args) {
        int[] arreglo = generarArreglo(10);
        System.out.println("Arreglo original: " + Arrays.toString(arreglo));
        mergeSort(arreglo, 0, arreglo.length - 1);
        System.out.println("Arreglo ordenado: " + Arrays.toString(arreglo));
    }

    public static int[] generarArreglo(int tamano) {
        int[] arreglo = new int[tamano];
        java.util.Random random = new java.util.Random();
        for (int i = 0; i < tamano; i++) {
            arreglo[i] = random.nextInt(tamano + 1);
        }
        return arreglo;
    }
}
