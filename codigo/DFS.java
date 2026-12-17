import module java.base;

/**
 * Busqueda en Profundidad (DFS) con deteccion de ciclos y tiempos d/f - Java 25 LTS
 * Curso: Analisis de Algoritmos (S13337) - Universidad Nacional de Piura (2026-2)
 * Autor: Arlington Humberto Flores Chero
 *
 * Compilar: javac codigo/DFS.java
 * Ejecutar: java -cp codigo DFS  (o: java codigo/DFS.java)
 */
public class DFS {

    enum Color { BLANCO, GRIS, NEGRO }

    private final Map<String, List<String>> grafo;
    private final Map<String, Color> color = new LinkedHashMap<>();
    private final Map<String, Integer> descubrimiento = new LinkedHashMap<>();
    private final Map<String, Integer> finalizacion = new LinkedHashMap<>();
    private final Map<String, String> padre = new LinkedHashMap<>();
    private final Deque<String> pila = new ArrayDeque<>();
    private int tiempo = 0;
    private int aristasArbol = 0;
    private int aristasRetroceso = 0;
    private int aristasAvance = 0;
    private int aristasCruzadas = 0;

    public DFS(Map<String, List<String>> grafo) {
        this.grafo = grafo;
        for (var nodo : grafo.keySet()) {
            color.put(nodo, Color.BLANCO);
            padre.put(nodo, null);
        }
    }

    public void ejecutar(String origen) {
        visitar(origen);
        for (var nodo : grafo.keySet()) {
            if (color.get(nodo) == Color.BLANCO) {
                visitar(nodo);
            }
        }
    }

    private void visitar(String u) {
        color.put(u, Color.GRIS);
        descubrimiento.put(u, ++tiempo);
        pila.addLast(u);
        IO.println("Descubrir %-2s (d=%2d) | Pila LIFO: %s".formatted(u, tiempo, pila));

        for (var v : grafo.get(u)) {
            switch (color.get(v)) {
                case BLANCO -> {
                    aristasArbol++;
                    padre.put(v, u);
                    visitar(v);
                }
                case GRIS -> {
                    aristasRetroceso++;
                    IO.println("  -> Arista de RETROCESO %s -> %s (%s esta GRIS). Ciclo: %s"
                            .formatted(u, v, v, construirCiclo(u, v)));
                }
                case NEGRO -> {
                    boolean esAvance = descubrimiento.get(u) < descubrimiento.get(v);
                    if (esAvance) {
                        aristasAvance++;
                    } else {
                        aristasCruzadas++;
                    }
                    var tipo = esAvance ? "AVANCE" : "CRUZADA";
                    IO.println("  -> Arista %s %s -> %s (%s esta NEGRO, f=%d). Sin ciclo."
                            .formatted(tipo, u, v, v, finalizacion.get(v)));
                }
            }
        }

        color.put(u, Color.NEGRO);
        finalizacion.put(u, ++tiempo);
        pila.removeLast();
        IO.println("Cerrar    %-2s (f=%2d) | Pila LIFO: %s".formatted(u, tiempo, pila));
    }

    private String construirCiclo(String u, String v) {
        Deque<String> ciclo = new ArrayDeque<>();
        var actual = u;
        while (actual != null && !actual.equals(v)) {
            ciclo.addFirst(actual);
            actual = padre.get(actual);
        }
        ciclo.addFirst(v);
        ciclo.addLast(v);
        return String.join(" -> ", ciclo);
    }

    public void imprimirResumen() {
        int totalV = grafo.size();
        int totalE = grafo.values().stream().mapToInt(List::size).sum();

        IO.println("\n=== Tabla de tiempos d/f por vertice (V = %d, E = %d) ===".formatted(totalV, totalE));
        IO.println("%-8s %6s %6s %10s %14s".formatted("Vertice", "d", "f", "Intervalo", "Adyacentes"));
        IO.println("-".repeat(50));
        for (var nodo : grafo.keySet()) {
            int d = descubrimiento.get(nodo);
            int f = finalizacion.get(nodo);
            IO.println("%-8s %6d %6d %10d %14s"
                    .formatted(nodo, d, f, f - d, grafo.get(nodo)));
        }

        IO.println("\n=== Clasificacion de aristas examinadas ===");
        IO.println("  Arbol:     %d".formatted(aristasArbol));
        IO.println("  Retroceso: %d  (%s)".formatted(aristasRetroceso,
                aristasRetroceso > 0 ? "CICLO DETECTADO" : "sin ciclos"));
        IO.println("  Avance:    %d".formatted(aristasAvance));
        IO.println("  Cruzadas:  %d".formatted(aristasCruzadas));
        IO.println("  Total V + E = %d + %d = %d operaciones lineales".formatted(totalV, totalE, totalV + totalE));
    }

    static void main() {
        Map<String, List<String>> dependencias = new LinkedHashMap<>();
        dependencias.put("A", List.of("B", "D"));
        dependencias.put("B", List.of("G"));
        dependencias.put("C", List.of("D"));
        dependencias.put("D", List.of("E", "G"));
        dependencias.put("E", List.of("F"));
        dependencias.put("F", List.of("C"));
        dependencias.put("G", List.of());

        IO.println("=== Busqueda en Profundidad (DFS) - O(V + E) ===");
        var dfs = new DFS(dependencias);
        dfs.ejecutar("A");
        dfs.imprimirResumen();
    }
}
