/**
 * Modela un nodo del arbol binario.
 * Guarda un ElementoIndice y las referencias a sus dos hijos.
 */
public class Nodo {
    private ElementoIndice dato;
    private Nodo izquierdo;
    private Nodo derecho;

    public Nodo(ElementoIndice dato) {
        this.dato = dato;
        this.izquierdo = null;
        this.derecho = null;
    }

    public ElementoIndice getDato() {
        return dato;
    }

    public Nodo getIzquierdo() {
        return izquierdo;
    }

    public void setIzquierdo(Nodo izquierdo) {
        this.izquierdo = izquierdo;
    }

    public Nodo getDerecho() {
        return derecho;
    }

    public void setDerecho(Nodo derecho) {
        this.derecho = derecho;
    }
}
