/**
 * Una pila (Stack) è una struttura LIFO: Last In, First Out.
 * Come una pila di piatti: puoi solo aggiungere o togliere dall'alto!
 * 
 * Operazioni principali:
 * - push: metti un nuovo elemento in cima
 * - pop: togli l'elemento dalla cima
 * - head: guarda cosa c'è in cima (senza toglierlo)
 */
public class Stack {
    
    // Il nodo in cima alla pila (l'ultimo aggiunto)
    private Node cima;

    /**
     * Crea una pila vuota, pronta ad accogliere nuovi elementi
     */
    public Stack() {
        this.cima = null;
    }

    /**
     * Crea una pila con già un elemento al suo interno
     */
    public Stack(Node primoElemento) {
        this.cima = primoElemento;
    }

    /**
     * Controlla se la pila è vuota
     * @return true se non ci sono elementi, false altrimenti
     */
    public boolean isEmpty() {
        return cima == null;
    }

    /**
     * Legge il valore dell'elemento in cima alla pila
     * senza rimuoverlo (lo "sbircia" solo!)
     * 
     * @return il valore dell'elemento in cima
     * @throws NullPointerException se la pila è vuota
     */
    public int head() throws NullPointerException {
        if (isEmpty()) {
            throw new NullPointerException("La pila è vuota! Non c'è niente da leggere.");
        }
        return cima.getValue();
    }

    /**
     * Rimuove e restituisce l'elemento in cima alla pila.
     * È come prendere il piatto in alto da una pila di piatti.
     * 
     * @return il nodo rimosso, oppure null se la pila era vuota
     */
    public Node pop() {
        if (isEmpty()) {
            return null; // Non c'è niente da rimuovere
        }
        
        // Salva l'elemento da rimuovere
        Node elementoRimosso = this.cima;
        
        // La nuova cima diventa l'elemento sottostante
        this.cima = cima.getNext();
        
        return elementoRimosso;
    }

    /**
     * Aggiunge un nuovo elemento in cima alla pila.
     * È come mettere un nuovo piatto sopra una pila di piatti.
     * 
     * @param nuovoNodo il nodo da aggiungere in cima
     */
    public void push(Node nuovoNodo) {
        // Il nuovo nodo punta a quello che era in cima prima
        nuovoNodo.setNext(cima);
        
        // Il nuovo nodo diventa la nuova cima
        cima = nuovoNodo;
    }
}
