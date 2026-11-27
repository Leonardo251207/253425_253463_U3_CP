import java.util.LinkedList;
import java.util.Queue;

/**
 * Implementa un arbol binario artesanal para gestionar el indice de un libro.
 */
public class ArbolIndice {
    private Nodo raiz;

    public ArbolIndice() {
        this.raiz = null;
    }

    public boolean estaVacio() {
        return raiz == null;
    }

    // Inserta la unidad principal como raiz del arbol
    public boolean insertarRaiz(ElementoIndice dato) {
        if (raiz != null) {
            System.out.println("Error: Ya existe una unidad raiz registrada.");
            return false;
        }
        if (dato == null || dato.getNombre().trim().isEmpty() || dato.getPagina() <= 0) {
            System.out.println("Error: Datos invalidos (nombre vacio o pagina menor o igual a 0).");
            return false;
        }
        raiz = new Nodo(dato);
        return true;
    }

    // Agrega un tema o subtema debajo de un nodo padre ya existente
    public boolean agregarHijo(String nombrePadre, ElementoIndice nuevo) {
        if (raiz == null) {
            System.out.println("Error: El arbol esta vacio. Primero registre la unidad raiz.");
            return false;
        }
        if (nuevo == null || nuevo.getNombre().trim().isEmpty() || nuevo.getPagina() <= 0) {
            System.out.println("Error: Datos invalidos (nombre vacio o pagina menor o igual a 0).");
            return false;
        }
        if (buscarNodo(raiz, nuevo.getNombre()) != null) {
            System.out.println("Error: Ya existe un elemento con el nombre '" + nuevo.getNombre() + "'.");
            return false;
        }

        Nodo padre = buscarNodo(raiz, nombrePadre);
        if (padre == null) {
            System.out.println("Error: No se encontro el elemento padre '" + nombrePadre + "'.");
            return false;
        }

        // En un arbol binario cada nodo puede tener maximo 2 hijos (izquierdo y derecho)
        if (padre.getIzquierdo() == null) {
            padre.setIzquierdo(new Nodo(nuevo));
            return true;
        } else if (padre.getDerecho() == null) {
            padre.setDerecho(new Nodo(nuevo));
            return true;
        } else {
            System.out.println("Error: '" + nombrePadre + "' ya tiene sus 2 hijos ocupados.");
            return false;
        }
    }

    // Busca recursivamente un nodo por su nombre dentro del arbol
    private Nodo buscarNodo(Nodo actual, String nombre) {
        if (actual == null) {
            return null;
        }
        if (actual.getDato().getNombre().equalsIgnoreCase(nombre.trim())) {
            return actual;
        }
        Nodo encontrado = buscarNodo(actual.getIzquierdo(), nombre);
        if (encontrado != null) {
            return encontrado;
        }
        return buscarNodo(actual.getDerecho(), nombre);
    }

    // Recorrido por niveles (amplitud): muestra los temas antes de entrar a los subtemas
    public void generarListaTemasPorNiveles() {
        if (raiz == null) {
            System.out.println("Error: El indice del libro esta vacio.");
            return;
        }

        Queue<Nodo> cola = new LinkedList<>();
        cola.add(raiz);

        System.out.println("\n--- LISTA DE TEMAS PRIORIZADOS POR NIVELES ---");
        while (!cola.isEmpty()) {
            Nodo actual = cola.poll();
            System.out.println("- " + actual.getDato());

            if (actual.getIzquierdo() != null) {
                cola.add(actual.getIzquierdo());
            }
            if (actual.getDerecho() != null) {
                cola.add(actual.getDerecho());
            }
        }
    }

    // Recorrido en preorden para visualizar la jerarquia completa del indice
    public void mostrarIndiceJerarquico() {
        if (raiz == null) {
            System.out.println("Error: El indice del libro esta vacio.");
            return;
        }
        System.out.println("\n--- INDICE JERARQUICO DEL LIBRO (PREORDEN) ---");
        mostrarPreorden(raiz, 0);
    }

    private void mostrarPreorden(Nodo actual, int nivel) {
        if (actual == null) {
            return;
        }
        String sangria = "";
        for (int i = 0; i < nivel; i++) {
            sangria += "   ";
        }
        System.out.println(sangria + actual.getDato());
        mostrarPreorden(actual.getIzquierdo(), nivel + 1);
        mostrarPreorden(actual.getDerecho(), nivel + 1);
    }

    // Calcula de forma recursiva cuantos nodos son de tipo "Subtema"
    public int calcularCantidadSubtemas() {
        return contarSubtemas(raiz);
    }

    private int contarSubtemas(Nodo actual) {
        if (actual == null) {
            return 0;
        }
        int esSubtema = actual.getDato().getTipo().equalsIgnoreCase("Subtema") ? 1 : 0;
        return esSubtema + contarSubtemas(actual.getIzquierdo()) + contarSubtemas(actual.getDerecho());
    }

    // Carga los datos del ejemplo del Caso Practico #3 para pruebas rapidas
    public void cargarEjemplo() {
        raiz = null;
        insertarRaiz(new ElementoIndice("Unidad II. Geometria", "Unidad", 45));
        agregarHijo("Unidad II. Geometria", new ElementoIndice("Tema 7 Repaso de angulos", "Tema", 46));
        agregarHijo("Unidad II. Geometria", new ElementoIndice("Tema 8 Circunferencia", "Tema", 58));
        agregarHijo("Tema 7 Repaso de angulos", new ElementoIndice("Subtema 7.1 Propiedades de angulos", "Subtema", 47));
        agregarHijo("Tema 7 Repaso de angulos", new ElementoIndice("Subtema 7.2 Triangulos notables", "Subtema", 52));
        agregarHijo("Tema 8 Circunferencia", new ElementoIndice("Subtema 8.1 Elementos de una circunferencia", "Subtema", 59));
    }
}
