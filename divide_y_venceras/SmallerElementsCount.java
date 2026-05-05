import java.util.Arrays;

public class SmallerElementsCount {
    private int[] count;

    class Elemento {
        int valor;
        int indiceOriginal;

        Elemento(int valor, int indiceOriginal) {
            this.valor = valor;
            this.indiceOriginal = indiceOriginal;
        }
    }

    public int[] solve(int[] nums) {
        int n = nums.length;
        this.count = new int[n];
        Elemento[] elementos = new Elemento[n];

        for (int i = 0; i < n; i++) {
            elementos[i] = new Elemento(nums[i], i);
        }

        mergeSort(elementos, 0, n - 1);
        return count;
    }

    private void mergeSort(Elemento[] arr, int inicio, int fin) {
        if (inicio >= fin) return;

        int medio = inicio + (fin - inicio) / 2;
        mergeSort(arr, inicio, medio);
        mergeSort(arr, medio + 1, fin);
        merge(arr, inicio, medio, fin);
    }

    private void merge(Elemento[] arr, int inicio, int medio, int fin) {
        Elemento[] temp = new Elemento[fin - inicio + 1];
        int i = inicio;      // Puntero mitad izquierda
        int j = medio + 1;   // Puntero mitad derecha
        int k = 0;
        int saltosDerecha = 0; // Contador de elementos menores encontrados a la derecha

        while (i <= medio && j <= fin) {
            if (arr[j].valor < arr[i].valor) {
                // El elemento de la derecha es menor, lo movemos a temp
                temp[k++] = arr[j++];
                saltosDerecha++;
            } else {
                // El elemento de la izquierda es menor o igual
                // Sumamos cuántos elementos menores de la derecha ya pasaron
                count[arr[i].indiceOriginal] += saltosDerecha;
                temp[k++] = arr[i++];
            }
        }

        // Limpiar elementos restantes
        while (i <= medio) {
            count[arr[i].indiceOriginal] += saltosDerecha;
            temp[k++] = arr[i++];
        }
        while (j <= fin) {
            temp[k++] = arr[j++];
        }

        System.arraycopy(temp, 0, arr, inicio, temp.length);
    }

    public static void main(String[] args) {
        SmallerElementsCount sec = new SmallerElementsCount();
        int[] entrada = {5, 2, 6, 1, 3};
        int[] resultado = sec.solve(entrada);
        System.out.println("Entrada: " + Arrays.toString(entrada));
        System.out.println("Salida:  " + Arrays.toString(resultado));
    }
}