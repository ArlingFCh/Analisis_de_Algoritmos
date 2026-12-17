import module java.base;

/**
 * Backtracking con poda y validacion O(1) - Java 25 LTS
 * Incluye:
 *   1) Problema de las 4 Reinas (y comparativa N = 4..8 vs fuerza bruta N^N)
 *   2) Asignacion de horarios (4 cursos, 3 turnos M/T/N, C3 y C4 != N)
 *
 * Curso: Analisis de Algoritmos (S13337) - Universidad Nacional de Piura (2026-2)
 * Autor: Arlington Humberto Flores Chero
 *
 * Compilar: javac codigo/Backtracking.java
 * Ejecutar: java -cp codigo Backtracking  (o: java codigo/Backtracking.java)
 */
public class Backtracking {

    // ---------- Ejemplo 1: N-Reinas con validacion O(1) ----------
    static class NReinas {
        private final int n;
        private final int[] colPorFila;
        private final boolean[] col;
        private final boolean[] diag1; // indice: fila - col + (n - 1)
        private final boolean[] diag2; // indice: fila + col
        private final List<String> soluciones = new ArrayList<>();
        private int estadosValidos = 0;
        private int estadosIzq = 0;
        private int intentosEvaluados = 0;

        public NReinas(int n) {
            this.n = n;
            this.colPorFila = new int[n];
            this.col = new boolean[n];
            this.diag1 = new boolean[2 * n - 1];
            this.diag2 = new boolean[2 * n - 1];
        }

        public void ejecutar() {
            buscar(0);
        }

        private void buscar(int fila) {
            if (fila == n) {
                var base1 = Arrays.stream(colPorFila).map(c -> c + 1).toArray();
                soluciones.add(Arrays.toString(base1));
                return;
            }
            for (int c = 0; c < n; c++) {
                intentosEvaluados++;
                int d1 = fila - c + (n - 1);
                int d2 = fila + c;
                if (!col[c] && !diag1[d1] && !diag2[d2]) {
                    colPorFila[fila] = c;
                    col[c] = diag1[d1] = diag2[d2] = true;

                    estadosValidos++;
                    if (colPorFila[0] < n / 2) {
                        estadosIzq++;
                    }

                    buscar(fila + 1);

                    // Retroceso: deshacer marca O(1)
                    col[c] = diag1[d1] = diag2[d2] = false;
                }
            }
        }

        public int estadosConRaiz() { return estadosValidos + 1; }
        public int estadosIzq() { return estadosIzq; }
        public int intentos() { return intentosEvaluados; }
        public List<String> soluciones() { return soluciones; }
    }

    // ---------- Ejemplo 2: Horarios (4 cursos, 3 turnos M/T/N) ----------
    static class Horarios {
        private final String[] cursos = {"C1", "C2", "C3", "C4"};
        private final String[] turnos = {"M", "T", "N"};
        // Aristas de conflicto: (C1,C2), (C1,C3), (C2,C3), (C2,C4), (C3,C4). C1 y C4 no chocan.
        private final boolean[][] conflicto = {
                {false, true,  true,  false},
                {true,  false, true,  true},
                {true,  true,  false, true},
                {false, true,  true,  false}
        };
        private final String[] asignacion = new String[4];
        private int asignacionesValidas = 0;

        public void ejecutar() {
            if (resolver(0)) {
                IO.println("  Solucion encontrada: %s".formatted(Arrays.toString(asignacion)));
                IO.println("  Asignaciones validas realizadas: %d (vs 81 = 3^4 | 36 con C3,C4 != N)"
                        .formatted(asignacionesValidas));
            }
        }

        private boolean resolver(int curso) {
            if (curso == cursos.length) {
                return true;
            }
            for (var turno : turnos) {
                if ((curso == 2 || curso == 3) && turno.equals("N")) {
                    IO.println("  %s -> %s (podado: laboratorio cerrado)".formatted(cursos[curso], turno));
                    continue;
                }
                if (esValido(curso, turno)) {
                    asignacion[curso] = turno;
                    asignacionesValidas++;
                    IO.println("  Asignar %s = %s (#%d)".formatted(cursos[curso], turno, asignacionesValidas));

                    if (resolver(curso + 1)) {
                        return true;
                    }

                    IO.println("  Retroceder: deshacer %s = %s".formatted(cursos[curso], turno));
                    asignacion[curso] = null;
                } else {
                    IO.println("  %s -> %s (podado: choque con curso asignado)".formatted(cursos[curso], turno));
                }
            }
            return false;
        }

        private boolean esValido(int curso, String turno) {
            for (int anterior = 0; anterior < curso; anterior++) {
                if (conflicto[curso][anterior] && turno.equals(asignacion[anterior])) {
                    return false;
                }
            }
            return true;
        }
    }

    public static void imprimirTablaComparativaNReinas() {
        IO.println("\n=== Tabla comparativa: N-Reinas (Backtracking O(1) vs Fuerza Bruta N^N) ===");
        IO.println("%-4s %14s %16s %13s %11s %10s"
                .formatted("N", "N^N (sin poda)", "Nodos (c/ raiz)", "Intentos", "Soluciones", "Reduccion"));
        IO.println("-".repeat(74));

        for (int n = 4; n <= 8; n++) {
            var nr = new NReinas(n);
            nr.ejecutar();
            long brute = (long) Math.pow(n, n);
            int conRaiz = nr.estadosConRaiz();
            double reduccion = (1.0 - (double) conRaiz / brute) * 100.0;
            IO.println("%-4d %,14d %,16d %,13d %11d %9.2f%%"
                    .formatted(n, brute, conRaiz, nr.intentos(), nr.soluciones().size(), reduccion));
        }
    }

    static void main() {
        IO.println("=== Backtracking - Ejemplo 1: 4 Reinas (validacion O(1)) ===");
        var reinas4 = new NReinas(4);
        reinas4.ejecutar();
        IO.println("  Soluciones encontradas (%d): %s".formatted(reinas4.soluciones().size(), reinas4.soluciones()));
        IO.println("  Estados validos: mitad izq. = %d (%d con raiz) | total = %d (%d con raiz) vs 256 (4^4)"
                .formatted(reinas4.estadosIzq(), reinas4.estadosIzq() + 1,
                        reinas4.estadosConRaiz() - 1, reinas4.estadosConRaiz()));

        IO.println("\n=== Backtracking - Ejemplo 2: Horarios (4 cursos, 3 turnos M/T/N) ===");
        new Horarios().ejecutar();

        imprimirTablaComparativaNReinas();
    }
}
