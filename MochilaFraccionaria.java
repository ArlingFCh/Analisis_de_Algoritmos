import module java.base;

/**
 * Mochila Fraccionaria (Algoritmo Voraz / Greedy) - Java 25 LTS
 * Curso: Analisis de Algoritmos (S13337) - Universidad Nacional de Piura (2026-2)
 * Autor: Arlington Humberto Flores Chero
 *
 * Compilar: javac codigo/MochilaFraccionaria.java
 * Ejecutar: java -cp codigo MochilaFraccionaria  (o: java codigo/MochilaFraccionaria.java)
 */
public class MochilaFraccionaria {

    public record Flujo(String id, String nombre, double valor, double peso) {
        public double razon() {
            return valor / peso;
        }
    }

    public static double resolverFraccionaria(List<Flujo> flujos, double capacidad, boolean mostrarDetalle) {
        var ordenados = flujos.stream()
                .sorted(Comparator.comparingDouble(Flujo::razon).reversed())
                .toList();

        double restante = capacidad;
        double valorTotal = 0.0;

        if (mostrarDetalle) {
            IO.println("%-18s %8s %11s %8s %16s"
                    .formatted("Flujo", "Valor", "Peso(Mbps)", "v/w", "Seleccion"));
            IO.println("-".repeat(66));
        }

        for (var flujo : ordenados) {
            if (flujo instanceof Flujo(var id, var nombre, var valor, var peso)) {
                var etiqueta = "%s %s".formatted(id, nombre);
                double razon = flujo.razon();

                if (restante == 0) {
                    if (mostrarDetalle) {
                        IO.println("%-18s %8.0f %11.0f %8.2f %16s"
                                .formatted(etiqueta, valor, peso, razon, "0% (fuera)"));
                    }
                    continue;
                }

                if (peso <= restante) {
                    restante -= peso;
                    valorTotal += valor;
                    if (mostrarDetalle) {
                        IO.println("%-18s %8.0f %11.0f %8.2f %16s"
                                .formatted(etiqueta, valor, peso, razon, "100%"));
                    }
                } else {
                    double fraccion = restante / peso;
                    valorTotal += valor * fraccion;
                    if (mostrarDetalle) {
                        var sel = "%.0f/%.0f (%.1f%%)".formatted(restante, peso, fraccion * 100);
                        IO.println("%-18s %8.0f %11.0f %8.2f %16s"
                                .formatted(etiqueta, valor, peso, razon, sel));
                    }
                    restante = 0;
                }
            }
        }
        return valorTotal;
    }

    public static double resolver01Optima(List<Flujo> flujos, double capacidad) {
        int n = flujos.size();
        double mejorValor = 0.0;

        for (int mask = 0; mask < (1 << n); mask++) {
            double pesoSum = 0.0;
            double valorSum = 0.0;
            for (int i = 0; i < n; i++) {
                if ((mask & (1 << i)) != 0) {
                    pesoSum += flujos.get(i).peso();
                    valorSum += flujos.get(i).valor();
                }
            }
            if (pesoSum <= capacidad && valorSum > mejorValor) {
                mejorValor = valorSum;
            }
        }
        return mejorValor;
    }

    public static void imprimirTablaComparativa(List<Flujo> flujos) {
        double[] capacidades = {10, 20, 30, 40, 50, 60, 70, 75};
        IO.println("\n=== Tabla comparativa: Fraccionaria (voraz) vs 0/1 (optima) ===");
        IO.println("%-14s %15s %14s %14s".formatted("Capacidad (W)", "Fraccionaria", "Mochila 0/1", "Diferencia"));
        IO.println("-".repeat(60));

        for (double cap : capacidades) {
            double frac = resolverFraccionaria(flujos, cap, false);
            double zeroOne = resolver01Optima(flujos, cap);
            IO.println("%-14s %15.0f %14.0f %+14.0f"
                    .formatted("%.0f Mbps".formatted(cap), frac, zeroOne, frac - zeroOne));
        }
    }

    static void main() {
        var flujos = List.of(
                new Flujo("A", "Videollamadas", 60, 10),
                new Flujo("B", "Streaming", 100, 20),
                new Flujo("C", "Respaldo", 120, 30),
                new Flujo("D", "Descargas", 30, 15)
        );
        double capacidad = 50.0;

        IO.println("=== Mochila Fraccionaria - O(n log n) | W = 50 Mbps ===");
        double optimoFrac = resolverFraccionaria(flujos, capacidad, true);
        double optimo01 = resolver01Optima(flujos, capacidad);

        IO.println("\nValor optimo fraccionario: %.0f".formatted(optimoFrac));
        IO.println("Mejor solucion 0/1 (B + C): %.0f (ventaja al fraccionar: +%.0f)"
                .formatted(optimo01, optimoFrac - optimo01));

        imprimirTablaComparativa(flujos);
    }
}
