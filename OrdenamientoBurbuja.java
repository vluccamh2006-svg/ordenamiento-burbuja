package ordenamiento;

import java.util.Arrays;

public class OrdenamientoBurbuja {

    public static void ordenarBurbuja(int[] arreglo) {
        int n = arreglo.length;
        boolean huboIntercambio;

        for (int i = 0; i < n - 1; i++) {
            huboIntercambio = false;

            for (int j = 0; j < n - 1 - i; j++) {
                if (arreglo[j] > arreglo[j + 1]) {
                    int temp = arreglo[j];
                    arreglo[j] = arreglo[j + 1];
                    arreglo[j + 1] = temp;
                    huboIntercambio = true;
                }
            }

            if (!huboIntercambio) {
                break;
            }
        }
    }

    public static void main(String[] args) {
        int[] numeros = {64, 34, 25, 12, 22, 11, 90};

        System.out.println("Arreglo original: " + Arrays.toString(numeros));
        ordenarBurbuja(numeros);
        System.out.println("Arreglo ordenado: " + Arrays.toString(numeros));
    }
}