
public class ProblemaDevuelta {

    public static void darDevuelta(int monto, int[] valores, int[] cantidadDisp) {
        int[] resultado = new int[valores.length];
        int montoRestante = monto;

        // Recorremos de la denominación más grande a la más pequeña
        for (int i = valores.length - 1; i >= 0; i--) {
            if (montoRestante >= valores[i]) {
                // Calculamos cuántos billetes de esta denominación necesitamos
                int necesarios = montoRestante / valores[i];
                // Tomamos lo que necesitamos o lo que haya disponible
                int tomados = Math.min(necesarios, cantidadDisp[i]);
                
                resultado[i] = tomados;
                montoRestante -= tomados * valores[i];
            }
        }

        // Verificación
        if (montoRestante == 0) {
            System.out.println("Billetes entregados para " + monto + ":");
            for (int i = valores.length - 1; i >= 0; i--) {
                if (resultado[i] > 0) {
                    System.out.println(resultado[i] + " billetes de " + valores[i]);
                }
            }
        } else {
            System.out.println("No es posible entregar la devuelta exacta con los billetes disponibles.");
        }
    }

    public static void main(String[] args) {
        int[] denominaciones = {10000, 20000, 50000, 100000};
        int[] disponibilidad = {3, 2, 1, 5}; // Ejemplo del enunciado
        int monto = 280000; // Ejemplo de prueba

        darDevuelta(monto, denominaciones, disponibilidad);
    }
}