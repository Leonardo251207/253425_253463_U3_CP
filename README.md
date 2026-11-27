# 253425_253463_U3_CP - Caso Práctico #3 (Árbol Binario en Java)

**Asignatura:** Estructuras de Datos  
**Unidad:** Estructuras de datos avanzadas  
**Integrantes:**
- Nucamendi Ruiz Leonardo (`253425`)
- María Elizabeth Velázquez (`253463`)

## Descripción
Programa en Java que implementa un **árbol binario artesanal** para modelar el índice de un libro de texto (Unidad, Temas y Subtemas con número de página), permitiendo:
1. Almacenar unidades, temas o subtemas junto con su número de página.
2. Generar la lista de temas priorizándolos antes de adentrarse en sus subtemas (recorrido por niveles / amplitud BFS).
3. Calcular de forma recursiva la cantidad de subtemas del libro.

## Estructura del proyecto
- `src/ElementoIndice.java`: Modela cada elemento del índice (`nombre`, `tipo`, `pagina`).
- `src/Nodo.java`: Nodo del árbol binario (`dato`, `izquierdo`, `derecho`).
- `src/ArbolIndice.java`: Implementa el árbol binario y sus operaciones.
- `src/Main.java`: Menú interactivo por consola.

## Compilación y ejecución
```bash
javac -encoding UTF-8 -d bin src/*.java
java -cp bin Main
```
