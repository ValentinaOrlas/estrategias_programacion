import java.util.*;

class Punto implements Comparable<Punto> {
    int x, y;
    Punto(int x, int y) { this.x = x; this.y = y; }

    // Ordenar por coordenada Y (y luego X) para encontrar el punto inicial
    public int compareTo(Punto otro) {
        if (this.y != otro.y) return this.y - otro.y;
        return this.x - otro.x;
    }
}

public class GrahamScan {
    // Determina la orientación de la triada (p, q, r)
    // 0 -> Colineales, 1 -> Sentido horario, 2 -> Sentido antihorario
    public static int orientacion(Punto p, Punto q, Punto r) {
        int val = (q.y - p.y) * (r.x - q.x) - (q.x - p.x) * (r.y - q.y);
        if (val == 0) return 0;
        return (val > 0) ? 1 : 2;
    }

    public static List<Punto> solve(Punto[] puntos) {
        int n = puntos.length;
        if (n < 3) return Arrays.asList(puntos);

        // 1. Encontrar el punto más bajo (P0)
        int min = 0;
        for (int i = 1; i < n; i++) {
            if (puntos[i].compareTo(puntos[min]) < 0) min = i;
        }
        Punto temp = puntos[0];
        puntos[0] = puntos[min];
        puntos[min] = temp;

        // 2. Ordenar puntos por ángulo polar respecto a P0
        Punto p0 = puntos[0];
        Arrays.sort(puntos, 1, n, (a, b) -> {
            int o = orientacion(p0, a, b);
            if (o == 0) {
                return (distSq(p0, a) < distSq(p0, b)) ? -1 : 1;
            }
            return (o == 2) ? -1 : 1;
        });

        // 3. Construir la envolvente usando una pila
        Stack<Punto> pila = new Stack<>();
        pila.push(puntos[0]);
        pila.push(puntos[1]);
        pila.push(puntos[2]);

        for (int i = 3; i < n; i++) {
            while (pila.size() > 1 && orientacion(siguienteDeCima(pila), pila.peek(), puntos[i]) != 2) {
                pila.pop();
            }
            pila.push(puntos[i]);
        }
        return new ArrayList<>(pila);
    }

    private static Punto siguienteDeCima(Stack<Punto> s) {
        Punto cima = s.pop();
        Punto res = s.peek();
        s.push(cima);
        return res;
    }

    private static int distSq(Punto p1, Punto p2) {
        return (p1.x - p2.x) * (p1.x - p2.x) + (p1.y - p2.y) * (p1.y - p2.y);
    }

    public static void main(String[] args) {
        Punto[] puntos = {new Punto(0, 3), new Punto(1, 1), new Punto(2, 2), new Punto(4, 4),
                        new Punto(0, 0), new Punto(1, 2), new Punto(3, 1), new Punto(3, 3)};
        List<Punto> envolvente = solve(puntos);
        System.out.println("Puntos de la Envolvente Convexa:");
        for (Punto p : envolvente) System.out.println("(" + p.x + ", " + p.y + ")");
    }
}