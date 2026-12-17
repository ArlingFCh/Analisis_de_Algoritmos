import module java.base;

/**
 * Busqueda Binaria (Divide y Venceras) - Java 25 LTS
 * Curso: Analisis de Algoritmos (S13337) - Universidad Nacional de Piura (2026-2)
 * Autor: Arlington Humberto Flores Chero
 *
 * Compilar: javac codigo/BusquedaBinaria.java
 * Ejecutar: java -cp codigo BusquedaBinaria  (o directamente: java codigo/BusquedaBinaria.java)
 */
public class BusquedaBinaria {

    public record Resultado(int indice, int comparaciones) {}

    public static Resultado buscar(int[] arreglo, int clave, boolean mostrarTraza) {
        int lo = 0;
        int hi = arreglo.length - 1;
        int comparaciones = 0;

        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2; // Evita desbordamiento de enteros
            int valor = arreglo[mid];
            comparaciones++;

            if (valor == clave) {
                if (mostrarTraza) {
                    IO.println("  Paso %d: lo=%2d, hi=%2d, mid=%2d, A[mid]=%2d -> Encontrado en indice %d"
                            .formatted(comparaciones, lo, hi, mid, valor, mid));
                }
                return new Resultado(mid, comparaciones);
            } else if (valor < clave) {
                if (mostrarTraza) {
                    IO.println("  Paso %d: lo=%2d, hi=%2d, mid=%2d, A[mid]=%2d -> %d < %d, lo=%d"
                            .formatted(comparaciones, lo, hi, mid, valor, valor, clave, mid + 1));
                }
                lo = mid + 1;
            } else {
                if (mostrarTraza) {
                    IO.println("  Paso %d: lo=%2d, hi=%2d, mid=%2d, A[mid]=%2d -> %d > %d, hi=%d"
                            .formatted(comparaciones, lo, hi, mid, valor, valor, clave, mid - 1));
                }
                hi = mid - 1;
            }
        }

        if (mostrarTraza) {
            IO.println("  Fin: lo=%d > hi=%d -> Clave %d no encontrada (%d comparaciones)"
                    .formatted(lo, hi, clave, comparaciones));
        }
        return new Resultado(-1, comparaciones);
    }

    public static Resultado busquedaLineal(int[] arreglo, int clave) {
        int comparaciones = 0;
        for (int i = 0; i < arreglo.length; i++) {
            comparaciones++;
            if (arreglo[i] == clave) {
                return new Resultado(i, comparaciones);
            }
        }
        return new Resultado(-1, comparaciones);
    }

    public static void imprimirTablaComparativa() {
        int[] tamanos = {15, 100, 1_000, 10_000, 100_000, 1_000_000};
        IO.println("\n=== Tabla comparativa: Busqueda Binaria vs Lineal ===");
        IO.println("%-12s %16s %16s %14s".formatted("n (filas)", "Lineal (peor)", "Binaria (peor)", "Mejora"));
        IO.println("-".repeat(62));

        for (int n : tamanos) {
            int binariaPeor = (int) Math.floor(Math.log(n) / Math.log(2)) + 1;
            double mejora = (double) n / binariaPeor;
            IO.println("%,12d %,16d %16d %13.1fx".formatted(n, n, binariaPeor, mejora));
        }
    }

    static void main() {
        int[] ids = {3, 8, 12, 17, 23, 29, 34, 41, 47, 52, 58, 63, 71, 80, 92};

        IO.println("=== Busqueda Binaria - O(log n) ===");
        IO.println("Indice ordenado (n = %d): %s".formatted(ids.length, Arrays.toString(ids)));

        IO.println("\n1) Caso exitoso: buscar id = 52");
        var resBin52 = buscar(ids, 52, true);
        var resLin52 = busquedaLineal(ids, 52);
        IO.println("  Resumen -> Binaria: %d comp. | Lineal: %d comp."
                .formatted(resBin52.comparaciones(), resLin52.comparaciones()));

        IO.println("\n2) Peor caso (clave inexistente): buscar id = 50");
        var resBin50 = buscar(ids, 50, true);
        var resLin50 = busquedaLineal(ids, 50);
        IO.println("  Resumen -> Binaria: %d comp. | Lineal: %d comp."
                .formatted(resBin50.comparaciones(), resLin50.comparaciones()));

        imprimirTablaComparativa();
    }
}
