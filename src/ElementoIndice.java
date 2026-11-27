/**
 * Modela un elemento del indice del libro (Unidad, Tema o Subtema)
 * con su nombre, tipo y numero de pagina.
 */
public class ElementoIndice {
    private String nombre;
    private String tipo;
    private int pagina;

    public ElementoIndice(String nombre, String tipo, int pagina) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.pagina = pagina;
    }

    public String getNombre() {
        return nombre;
    }

    public String getTipo() {
        return tipo;
    }

    public int getPagina() {
        return pagina;
    }

    @Override
    public String toString() {
        return "[" + tipo + "] " + nombre + " - Pag. " + pagina;
    }
}
