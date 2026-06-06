import java.util.Arrays;

public class BubbleSort {
    public static void bubbleSort(int[] arreglo) {
        int longitud = arreglo.length;
        boolean huboIntercambio;
        for (int i = 0; i < longitud - 1; i++) {
            huboIntercambio = false;
            for (int j = 0; j < longitud - i - 1; j++) {
                if (arreglo[j] > arreglo[j + 1]) {
                    // Intercambiar los elementos si están en el orden incorrecto
                    int temporal = arreglo[j];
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

    public static void main(String[] args) {
        int[] arreglo = generarArreglo(10);
        System.out.println("Arreglo original: " + Arrays.toString(arreglo));
        bubbleSort(arreglo);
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
