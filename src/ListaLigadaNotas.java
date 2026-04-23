public class ListaLigadaNotas {

    private Nodo primero;

    public ListaLigadaNotas() {
        primero = null;
    }

    
    public void agregar(NotaMusical nota) {
        Nodo nuevo = new Nodo(nota);

        if (primero == null) {
            primero = nuevo;
        } else {
            Nodo aux = primero;

            while (aux.getSiguiente() != null) {
                aux = aux.getSiguiente();
            }

            aux.setSiguiente(nuevo);
        }
    }

    
    public void mostrarNotas() {
        Nodo aux = primero;

        while (aux != null) {
            System.out.println(aux.getDato());
            aux = aux.getSiguiente();
        }
    }

    
    public void reproducirMelodia() {
        Nodo aux = primero;

        ReproductorAudioMIDI.iniciarMelodia();

        while (aux != null) {
            ReproductorAudioMIDI.reproducirNota(aux.getDato());
            aux = aux.getSiguiente();
        }

        ReproductorAudioMIDI.finalizarMelodia();
    }
}