public class MajorityElement {

    public int findMajority(int[] nums) {
        return search(nums, 0, nums.length - 1);
    }

    private int search(int[] nums, int inicio, int fin) {
        // Caso base: un solo elemento es el mayoritario de sí mismo
        if (inicio == fin) {
            return nums[inicio];
        }

        // 1. DIVIDE: Partimos el arreglo a la mitad
        int medio = inicio + (fin - inicio) / 2;
        int izq = search(nums, inicio, medio);
        int der = search(nums, medio + 1, fin);

        // 2. CONQUISTA: Si ambas mitades coinciden, ese es el ganador
        if (izq == der) {
            return izq;
        }

        // 3. COMBINA: Si son diferentes, contamos quién aparece más en este rango
        int conteoIzq = countInRange(nums, izq, inicio, fin);
        int conteoDer = countInRange(nums, der, inicio, fin);

        // Retornamos el que gane en este tramo, o -1 si nadie supera N/2 al final
        // (La validación final de > N/2 se hace normalmente al cierre del algoritmo)
        return (conteoIzq > conteoDer) ? izq : der;
    }

    private int countInRange(int[] nums, int num, int inicio, int fin) {
        int count = 0;
        for (int i = inicio; i <= fin; i++) {
            if (nums[i] == num) count++;
        }
        return count;
    }

    public static void main(String[] args) {
        MajorityElement me = new MajorityElement();
        int[] entrada = {2, 2, 1, 1, 1, 2, 2};
        int resultado = me.findMajority(entrada);
        
        // Verificación final estricta de > N/2
        int finalCount = 0;
        for(int n : entrada) if(n == resultado) finalCount++;
        
        if (finalCount > entrada.length / 2) {
            System.out.println("Salida: " + resultado);
        } else {
            System.out.println("Salida: -1");
        }
    }
}