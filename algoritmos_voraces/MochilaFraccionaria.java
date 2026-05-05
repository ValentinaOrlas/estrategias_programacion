import java.util.*;

class Objeto {
    int id;
    double peso, valor, ratio, cantidad;

    Objeto(int id, double cantidad, double peso, double valor) {
        this.id = id;
        this.cantidad = cantidad;
        this.peso = peso;
        this.valor = valor;
        this.ratio = valor / peso;
    }
}

public class MochilaFraccionaria {

    public static void resolver(Objeto[] objetos, double capacidad, String heuristica) {
        // Clonamos para no afectar el arreglo original
        List<Objeto> lista = new ArrayList<>(Arrays.asList(objetos));

        // Aplicar Heurística
        if (heuristica.equals("valor")) {
            lista.sort((a, b) -> Double.compare(b.valor, a.valor));
        } else if (heuristica.equals("peso")) {
            lista.sort((a, b) -> Double.compare(a.peso, b.peso));
        } else if (heuristica.equals("ratio")) {
            lista.sort((a, b) -> Double.compare(b.ratio, a.ratio));
        }

        double valorTotal = 0;
        double pesoActual = 0;
        System.out.println("\n--- Heurística: " + heuristica + " ---");

        for (Objeto obj : lista) {
            double totalPesoDisponibleObj = obj.peso * obj.cantidad;
            
            if (pesoActual + totalPesoDisponibleObj <= capacidad) {
                // Tomamos todas las unidades de este objeto
                pesoActual += totalPesoDisponibleObj;
                valorTotal += obj.valor * obj.cantidad;
                System.out.println("Objeto " + obj.id + ": Se toman " + obj.cantidad + " unidades.");
            } else {
                // Fraccionamos el objeto
                double resto = capacidad - pesoActual;
                double fraccion = resto / obj.peso;
                valorTotal += fraccion * obj.valor;
                pesoActual += resto;
                System.out.println("Objeto " + obj.id + ": Se toma fraccion de " + String.format("%.2f", fraccion) + " unidades.");
                break; // Contenedor lleno
            }
        }
        System.out.println("Valor Total: " + valorTotal + " | Peso Final: " + pesoActual);
    }

    public static void main(String[] args) {
        Objeto[] objs = {
            new Objeto(1, 3, 210, 15),
            new Objeto(2, 2, 230, 50),
            new Objeto(3, 4, 150, 20),
            new Objeto(4, 5, 40, 55),
            new Objeto(5, 1, 500, 300)
        };
        double capacidad = 520;

        resolver(objs, capacidad, "valor");
        resolver(objs, capacidad, "peso");
        resolver(objs, capacidad, "ratio");
    }
}