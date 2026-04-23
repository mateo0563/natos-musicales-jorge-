public class Nodo {

    private NotaMusical dato;
    private Nodo siguiente;

    public Nodo(NotaMusical dato) {
        this.dato = dato;
        this.siguiente = null;
    }

    public NotaMusical getDato() {
        return dato;
    }

    public void setDato(NotaMusical dato) {
        this.dato = dato;
    }

    public Nodo getSiguiente() {
        return siguiente;
    }

    public void setSiguiente(Nodo siguiente) {
        this.siguiente = siguiente;
    }
}