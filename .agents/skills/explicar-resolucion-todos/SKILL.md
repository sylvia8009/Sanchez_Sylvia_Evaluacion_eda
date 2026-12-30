---
name: explicar-resolucion-todos
description: Genera explicacion_resolucion_todos.html con la explicacion de los TODOs en Java.
---

# Instrucciones para generar `explicacion_resolucion_todos.html`

Cuando el usuario solicite ejecutar esta skill, realiza los siguientes pasos:

1. **Lectura de archivos fuente:**
   - Leer `src/OrganizadorCatalogo.java` para analizar `ordenarPorCodigo(LoteProducto[] catalogo)` (`TODO 1`, usando `compareTo(...)`) y `buscarPorCodigoBinaria(LoteProducto[] catalogoOrdenado, int codigoBuscado)` (`TODO 2`, usando `inicio`, `fin` y `medio`).
   - Leer `src/AppEvaluacionEdaU3.java` para obtener los 7 elementos de `LoteProducto` y los códigos buscados (`360` y `999`).

2. **Ejecución y verificación en consola:**
   - Compilar `src/*.java` y ejecutar `AppEvaluacionEdaU3` para verificar la salida exacta en consola.

3. **Generación de `explicacion_resolucion_todos.html` en la raíz del proyecto:**
   - Crear el archivo `explicacion_resolucion_todos.html` en la raíz del proyecto con diseño limpio en español que incluya:
     - **Algoritmo aplicado en TODO 1:** Explicación paso a paso de Insertion Sort apoyado en `compareTo(...)`.
     - **Traza paso a paso de TODO 2:** Tablas iteración por iteración (`inicio`, `fin`, `medio`, `catalogoOrdenado[medio].getCodigo()` y decisión) para `codigoBuscado = 360` y `codigoBuscado = 999`.
     - **Complejidad temporal y espacial:** Tabla con notación Big-O para ambos algoritmos.
     - **Salida verificada en consola:** Bloque `<pre>` con la salida real obtenida.
