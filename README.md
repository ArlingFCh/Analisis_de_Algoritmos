# Análisis de Algoritmos (S13337) — UNP 2026-2

Repositorio académico con implementaciones en **Java 25 LTS**, pseudocódigo formal, diapositivas y una **página web interactiva** con simuladores paso a paso, tablas comparativas y gráficas SVG.

- **Universidad:** Universidad Nacional de Piura (UNP) — Ingeniería Informática
- **Curso:** Análisis de Algoritmos (S13337)
- **Semestre:** 2026-2
- **Autor:** Arlington Humberto Flores Chero
- **Página interactiva (GitHub Pages):** https://arlingfch.github.io/Analisis_de_Algoritmos/pagina_interactiva/
- - **Video de la exposición (YouTube):** [Ver exposición en YouTube](https://youtu.be/WTFr_oU4_PQ)

## Algoritmos incluidos

| # | Algoritmo | Paradigma | Peor caso | Espacio | Caso de prueba | Archivo Java |
|---|-----------|-----------|-----------|---------|----------------|--------------|
| 01 | **Búsqueda Binaria** | Divide y vencerás | `O(log n)` | `O(1)` iter. | Índice de 15 filas (`id = 52` en 3 pasos; `10⁶` filas en máx. 20 comp.) | [`codigo/BusquedaBinaria.java`](codigo/BusquedaBinaria.java) |
| 02 | **Mochila Fraccionaria** | Voraz (*greedy*) | `O(n log n)` | `O(1)–O(n)` | QoS `W = 50 Mbps` con 4 flujos (`240` vs `220` en 0/1) | [`codigo/MochilaFraccionaria.java`](codigo/MochilaFraccionaria.java) |
| 03 | **DFS (Búsqueda en Profundidad)** | Recorrido de grafos | `O(V + E)` | `O(V)` | Grafo dirigido A–G (`V = 7, E = 8`), ciclo `D → E → F → C → D` y cruzada `D → G` | [`codigo/DFS.java`](codigo/DFS.java) |
| 04 | **Backtracking** | Exhaustiva con poda | Exponencial `O(bᵈ)` | `O(d)` | 4 Reinas `O(1)` (`17` vs `256`, `-93.36%`) y Horarios (`5` vs `81` / `36`) | [`codigo/Backtracking.java`](codigo/Backtracking.java) |

## Estructura del repositorio

```text
Analisis_de_Algoritmos/
├── PSEUDOCODIGO.md                 # Pseudocódigo formal y análisis de complejidad
├── README.md                       # Documentación del proyecto
├── .gitignore                      # Archivos temporales y compilados ignorados
├── pagina_interactiva/
│   └── index.html                  # Simuladores interactivos, tablas y gráficas SVG
├── codigo/
│   ├── BusquedaBinaria.java
│   ├── MochilaFraccionaria.java
│   ├── DFS.java
│   └── Backtracking.java
└── presentacion/
    ├── Análisis de Algoritmos.pptx # Diapositivas finales del proyecto
    └── Analisis_de_Algoritmos.pdf  # Versión PDF para vista previa en GitHub
```

## Cómo ejecutar el código (Java 25 LTS)

Los archivos fuente usan características de **Java 25 LTS** (`import module java.base;`, `IO.println` y `static void main()`).

**Ejecución directa (sin compilar manualmente):**

```bash
java codigo/BusquedaBinaria.java
java codigo/MochilaFraccionaria.java
java codigo/DFS.java
java codigo/Backtracking.java
```

**O compilando primero con `javac`:**

```bash
javac codigo/BusquedaBinaria.java
java -cp codigo BusquedaBinaria
```

## Vista local de la página interactiva

Abre [`pagina_interactiva/index.html`](pagina_interactiva/index.html) directamente en cualquier navegador moderno. Los simuladores, tablas y gráficas funcionan sin conexión a internet ni librerías externas *(los enlaces a los archivos del repositorio requieren conexión)*.

## Referencias

- Cormen, T. H., Leiserson, C. E., Rivest, R. L. y Stein, C. (2022). *Introduction to Algorithms* (4.ª ed.). MIT Press.
- Brassard, G. y Bratley, P. (1997). *Fundamentos de Algoritmia*. Prentice Hall.
- Skiena, S. S. (2008). *The Algorithm Design Manual*. Springer.
- Aho, A. V., Hopcroft, J. E. y Ullman, J. D. (1988). *Estructura de Datos y Algoritmos*. Addison-Wesley.
