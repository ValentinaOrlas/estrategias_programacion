import java.util.*;

class Arista implements Comparable<Arista> {
    String u, v;
    int costo;
    Arista(String u, String v, int costo) {
        this.u = u; this.v = v; this.costo = costo;
    }
    public int compareTo(Arista otra) { return this.costo - otra.costo; }
}

public class RedFibraOptica {
    // Estructura Union-Find para detectar ciclos
    static Map<String, String> padre = new HashMap<>();

    static String buscar(String i) {
        if (padre.get(i).equals(i)) return i;
        return buscar(padre.get(i));
    }

    static void union(String i, String j) {
        String raizI = buscar(i);
        String raizJ = buscar(j);
        padre.put(raizI, raizJ);
    }

    public static void resolverKruskal(List<Arista> aristas, List<String> municipios) {
        for (String m : municipios) padre.put(m, m);
        
        Collections.sort(aristas); // Paso Voraz: Ordenar por costo
        List<Arista> mst = new ArrayList<>();
        int costoTotal = 0;

        for (Arista arista : aristas) {
            if (!buscar(arista.u).equals(buscar(arista.v))) {
                union(arista.u, arista.v);
                mst.add(arista);
                costoTotal += arista.costo;
            }
        }

        System.out.println("Conexiones de Fibra Óptica Óptimas:");
        for (Arista a : mst) System.out.println(a.u + " - " + a.v + " ($" + a.costo + ")");
        System.out.println("Costo Total Mínimo: $" + costoTotal);
    }

    public static void main(String[] args) {
        List<String> municipios = Arrays.asList("Calarca", "Armenia", "Salento", "Circasia");
        List<Arista> aristas = new ArrayList<>();
        aristas.add(new Arista("Calarca", "Armenia", 10000));
        aristas.add(new Arista("Armenia", "Salento", 30000));
        aristas.add(new Arista("Calarca", "Salento", 50000));
        aristas.add(new Arista("Salento", "Circasia", 20000));
        aristas.add(new Arista("Armenia", "Circasia", 40000));

        resolverKruskal(aristas, municipios);
    }
}