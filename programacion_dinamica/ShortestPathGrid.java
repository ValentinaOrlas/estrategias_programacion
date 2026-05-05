package programacion_dinamica;

public class ShortestPathGrid {
    public static int minCostPath(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        // Arreglo de tamaño N para optimizar espacio
        int[] dp = new int[n];

        // Caso base: (0,0)
        dp[0] = grid[0][0];

        // Inicializar primera fila (solo se puede llegar desde la izquierda)
        for (int j = 1; j < n; j++) {
            dp[j] = dp[j - 1] + grid[0][j];
        }

        for (int i = 1; i < m; i++) {
            int prevDiagonal = dp[0]; // Guarda DP[i-1][j-1]
            dp[0] += grid[i][0]; // Primera columna (solo se llega desde arriba)

            for (int j = 1; j < n; j++) {
                int temp = dp[j]; // Guardamos para la siguiente diagonal
                
                // La recurrencia: actual = celda + min(arriba, izquierda, diagonal)
                dp[j] = grid[i][j] + Math.min(Math.min(dp[j], dp[j - 1]), prevDiagonal);
                
                prevDiagonal = temp;
            }
        }

        return dp[n - 1];
    }

    public static void main(String[] args) {
        int[][] matrix = {
            {1, 2, 3},
            {4, 8, 2},
            {1, 5, 3}
        };
        System.out.println("Costo mínimo: " + minCostPath(matrix));
    }
}