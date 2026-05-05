package programacion_dinamica;

public class Mochila01 {
    
    public static void resolverMochila() {
        int[] w = {1, 3, 4, 5, 7}; // Pesos
        int[] v = {2, 5, 10, 14, 15}; // Valores
        int capacidad = 8;
        int n = v.length;

        int[][] dp = new int[n + 1][capacidad + 1];

        // Construcción de la tabla
        for (int i = 1; i <= n; i++) {
            for (int j = 0; j <= capacidad; j++) {
                if (w[i - 1] <= j) {
                    // Decisión: Máximo entre no tomarlo o tomarlo (valor + valor restante)
                    dp[i][j] = Math.max(dp[i - 1][j], v[i - 1] + dp[i - 1][j - w[i - 1]]);
                } else {
                    // No cabe, heredamos el valor de arriba
                    dp[i][j] = dp[i - 1][j];
                }
            }
        }

        System.out.println("La ganancia máxima es: " + dp[n][capacidad]);
    }

    public static void main(String[] args) {
        resolverMochila();
    }
}
