import java.util.Arrays;

public class QuickSort {
    public static void quickSort(int[] arreglo, int inicio, int fin) {
        if (inicio < fin) {
            int indicePivote = partition(arreglo, inicio, fin);

            // Ordenar los elementos antes y después de la partición
            quickSort(arreglo, inicio, indicePivote - 1);
            quickSort(arreglo, indicePivote + 1, fin);
        }
    }

    private static int partition(int[] arreglo, int inicio, int fin) {
        int pivote = arreglo[fin];
        int i = (inicio - 1);

        for (int j = inicio; j < fin; j++) {
            if (arreglo[j] <= pivote) {
                i++;
                // Intercambiar arreglo[i] y arreglo[j]
                int temporal = arreglo[i];
                arreglo[i] = arreglo[j];
                arreglo[j] = temporal;
            }
        }

        // Intercambiar arreglo[i+1] y el pivote (arreglo[fin])
        int temporal = arreglo[i + 1];
        arreglo[i + 1] = arreglo[fin];
        arreglo[fin] = temporal;

        return i + 1;
    }

    public static void main(String[] args) {
        int[] arreglo = generarArreglo(10);

        System.out.println("Arreglo original: " + Arrays.toString(arreglo));
        quickSort(arreglo, 0, arreglo.length - 1);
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
