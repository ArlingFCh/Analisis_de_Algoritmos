# Pseudocódigo Formal — Análisis de Algoritmos (S13337)

**Universidad Nacional de Piura · Ingeniería Informática · Semestre 2026-2**  
**Autor:** Arlington Humberto Flores Chero  

Este documento presenta el pseudocódigo formal correspondiente a las implementaciones en **Java 25 LTS** ubicadas en `codigo/`.

---

## 1. Búsqueda Binaria (Divide y Vencerás)

- **Precondición:** El arreglo $A[0 \dots n-1]$ debe estar ordenado de forma ascendente.
- **Complejidad temporal:** $O(\log n)$ en el peor caso; $O(1)$ en el mejor caso.
- **Complejidad espacial:** $O(1)$ (versión iterativa).

```text
ALGORITMO BusquedaBinaria(A, n, clave)
    // Entrada: Arreglo ordenado A[0..n-1], tamaño n, valor buscado clave
    // Salida:  Índice donde se encuentra clave, o -1 si no existe

    lo <- 0
    hi <- n - 1
    comparaciones <- 0

    MIENTRAS lo <= hi HACER
        mid <- lo + PISO((hi - lo) / 2)   // Evita desbordamiento de enteros
        comparaciones <- comparaciones + 1

        SI A[mid] == clave ENTONCES
            RETORNAR (mid, comparaciones)
        SINO SI A[mid] < clave ENTONCES
            lo <- mid + 1                  // Descartar mitad izquierda
        SINO
            hi <- mid - 1                  // Descartar mitad derecha
        FIN SI
    FIN MIENTRAS

    RETORNAR (-1, comparaciones)
FIN ALGORITMO
```

**Recurrencia:** $T(n) = T(n/2) + O(1) \implies T(n) = O(\log n)$.

---

## 2. Mochila Fraccionaria (Algoritmo Voraz / Greedy)

- **Estrategia voraz:** Ordenar los flujos en orden descendente según su densidad de valor $v_i / w_i$ y tomar la mayor cantidad posible de cada uno hasta llenar la capacidad $W$.
- **Complejidad temporal:** $O(n \log n)$ dominado por el ordenamiento.
- **Complejidad espacial:** $O(1)$ auxiliar (o $O(n)$ si se crea una copia ordenada).

```text
ALGORITMO MochilaFraccionaria(Flujos, W)
    // Entrada: Lista de flujos con (id, nombre, valor v, peso w) y capacidad W
    // Salida:  Valor total óptimo alcanzable

    ORDENAR Flujos de forma descendente según la razón (v / w)
    restante <- W
    valorTotal <- 0

    PARA CADA flujo en Flujos HACER
        SI restante == 0 ENTONCES
            SALIR DEL BUCLE
        FIN SI

        SI flujo.peso <= restante ENTONCES
            // Se toma el 100% del flujo
            valorTotal <- valorTotal + flujo.valor
            restante <- restante - flujo.peso
        SINO
            // Se toma únicamente la fracción que cabe en la red
            fraccion <- restante / flujo.peso
            valorTotal <- valorTotal + (flujo.valor * fraccion)
            restante <- 0
        FIN SI
    FIN PARA

    RETORNAR valorTotal
FIN ALGORITMO
```

---

## 3. Búsqueda en Profundidad — DFS (Recorrido de Grafos)

- **Convención de colores:** `BLANCO` (no visitado), `GRIS` (descubierto / en la pila LIFO), `NEGRO` (finalizado / cerrado).
- **Complejidad temporal:** $O(V + E)$.
- **Complejidad espacial:** $O(V)$ (pila de recursión y arreglos de estado).

```text
ALGORITMO DFS(G, origen)
    // Entrada: Grafo dirigido G = (V, E) y vértice origen
    // Salida:  Tiempos d[u] y f[u] para cada vértice y detección de ciclos

    PARA CADA vértice u en V HACER
        color[u] <- BLANCO
        padre[u] <- NULO
    FIN PARA
    tiempo <- 0

    VisitarDFS(G, origen)
    PARA CADA vértice u en V HACER
        SI color[u] == BLANCO ENTONCES
            VisitarDFS(G, u)
        FIN SI
    FIN PARA
FIN ALGORITMO

PROCEDIMIENTO VisitarDFS(G, u)
    color[u] <- GRIS
    tiempo <- tiempo + 1
    d[u] <- tiempo
    APILAR(Pila, u)

    PARA CADA vértice v en Adyacentes[u] HACER
        SI color[v] == BLANCO ENTONCES
            padre[v] <- u
            // (u, v) es una arista de ÁRBOL
            VisitarDFS(G, v)
        SINO SI color[v] == GRIS ENTONCES
            // (u, v) es una arista de RETROCESO -> ¡CICLO DETECTADO!
            REPORTAR ciclo desde v hasta u
        SINO
            // color[v] == NEGRO
            SI d[u] < d[v] ENTONCES
                // (u, v) es una arista de AVANCE
            SINO
                // (u, v) es una arista CRUZADA
            FIN SI
        FIN SI
    FIN PARA

    color[u] <- NEGRO
    tiempo <- tiempo + 1
    f[u] <- tiempo
    DESAPILAR(Pila)
FIN PROCEDIMIENTO
```

---

## 4. Backtracking con Poda

### 4.1. Problema de las N-Reinas con Validación $O(1)$

- **Optimización:** Se usan tres arreglos booleanos para verificar ataques en tiempo constante $O(1)$: `col[c]`, `diag1[fila - c + (n - 1)]` y `diag2[fila + c]`.
- **Complejidad temporal:** $O(n!)$ en el peor caso con poda; frente a $O(n^n)$ por fuerza bruta.
- **Complejidad espacial:** $O(n)$.

```text
ALGORITMO NReinas(n)
    col[0..n-1] <- FALSO
    diag1[0..2n-2] <- FALSO
    diag2[0..2n-2] <- FALSO
    soluciones <- lista vacía

    BuscarReinas(0, n)
    RETORNAR soluciones
FIN ALGORITMO

PROCEDIMIENTO BuscarReinas(fila, n)
    SI fila == n ENTONCES
        AGREGAR copia de colPorFila a soluciones
        RETORNAR
    FIN SI

    PARA c <- 0 HASTA n - 1 HACER
        d1 <- fila - c + (n - 1)
        d2 <- fila + c

        SI NO col[c] Y NO diag1[d1] Y NO diag2[d2] ENTONCES
            // Marcar estado (O(1))
            colPorFila[fila] <- c
            col[c] <- diag1[d1] <- diag2[d2] <- VERDADERO

            BuscarReinas(fila + 1, n)

            // Retroceder / deshacer marca (O(1))
            col[c] <- diag1[d1] <- diag2[d2] <- FALSO
        FIN SI
    FIN PARA
FIN PROCEDIMIENTO
```

### 4.2. Asignación de Horarios (4 cursos, 3 turnos: M, T, N)

- **Restricciones:** Los cursos con arista de conflicto no comparten turno, y los cursos `C3` y `C4` no pueden asignarse al turno `N` (laboratorio cerrado).

```text
ALGORITMO AsignarHorarios(curso)
    // Entrada: Índice del curso actual (0..3)
    // Salida:  VERDADERO si encuentra una asignación válida

    SI curso == 4 ENTONCES
        RETORNAR VERDADERO
    FIN SI

    PARA CADA turno en {"M", "T", "N"} HACER
        SI (curso == 2 O curso == 3) Y turno == "N" ENTONCES
            CONTINUAR                      // Poda por laboratorio cerrado
        FIN SI

        SI EsValido(curso, turno) ENTONCES
            asignacion[curso] <- turno
            SI AsignarHorarios(curso + 1) ENTONCES
                RETORNAR VERDADERO
            FIN SI
            asignacion[curso] <- NULO      // Retroceso
        FIN SI
    FIN PARA

    RETORNAR FALSO
FIN ALGORITMO
```

---

## Resumen de Complejidades

| Algoritmo | Paradigma | Mejor Caso | Peor Caso | Espacio |
| :--- | :--- | :---: | :---: | :---: |
| Búsqueda Binaria | Divide y vencerás | $O(1)$ | $O(\log n)$ | $O(1)$ |
| Mochila Fraccionaria | Voraz (Greedy) | $O(n \log n)$ | $O(n \log n)$ | $O(1) - O(n)$ |
| DFS | Recorrido de grafos | $O(V + E)$ | $O(V + E)$ | $O(V)$ |
| Backtracking | Exploración con poda | $O(d)$ | $O(b^d)$ | $O(d)$ |
