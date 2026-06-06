import java.util.Arrays;

public class InsertionSort {
    public static void insertionSort(int[] arreglo) {
        int longitud = arreglo.length;
        for (int i = 1; i < longitud; ++i) {
            int elementoActual = arreglo[i];
            int j = i - 1;
            // Mover los elementos que son mayores que elementoActual a una posición
            // adelante
            while (j >= 0 && arreglo[j] > elementoActual) {
                arreglo[j + 1] = arreglo[j];
                j = j - 1;
            }
            arreglo[j + 1] = elementoActual;
        }
    }

    public static void main(String[] args) {
        int[] arreglo = generarArreglo(10);
        System.out.println("Arreglo original: " + Arrays.toString(arreglo));
        insertionSort(arreglo);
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
