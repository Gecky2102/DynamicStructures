/**
 * Rappresenta il singolo elemento di una struttura dati concatenata.
 * Ogni nodo contiene un valore numerico e sa chi è il suo successore.
 * 
 * Pensa al nodo come a una perla in una collana: ha un suo valore
 * e sa quale perla viene dopo di lei!
 */
public class Node {
    
    // Il valore che questo nodo custodisce
    private int valore;
    
    // Riferimento al prossimo nodo nella catena (null se è l'ultimo)
    private Node prossimoNodo;

    /**
     * Crea un nuovo nodo con il valore specificato.
     * Inizialmente non è collegato a nessun altro nodo.
     */
    public Node(int nuovoValore) {
        this.valore = nuovoValore;
        this.prossimoNodo = null; // Per ora sei solo!
    }

    // ========== Metodi per leggere le informazioni ==========
    
    /**
     * Restituisce il valore contenuto in questo nodo
     */
    public int getValue() {
        return valore;
    }

    /**
     * Restituisce il riferimento al nodo successivo nella catena
     */
    public Node getNext() {
        return prossimoNodo;
    }

    // ========== Metodi per modificare le informazioni ==========
    
    /**
     * Cambia il valore contenuto in questo nodo
     */
    public void setValue(int nuovoValore) {
        this.valore = nuovoValore;
    }

    /**
     * Collega questo nodo a un altro nodo, che diventerà il suo successore
     */
    public void setNext(Node prossimo) {
        this.prossimoNodo = prossimo;
    }

    /**
     * Rappresentazione testuale del nodo - mostra solo il valore tra parentesi graffe
     */
    @Override
    public String toString() {
        return "{" + valore + "}";
    }

    /**
     * Due nodi sono uguali se contengono lo stesso valore.
     * Non importa chi viene dopo!
     */
    @Override
    public boolean equals(Object altroOggetto) {
        // È lo stesso oggetto in memoria?
        if (this == altroOggetto) return true;

        // L'altro oggetto esiste?
        if (altroOggetto == null) return false;

        // L'altro oggetto è davvero un Node?
        if (getClass() != altroOggetto.getClass()) return false;

        // Confronta i valori
        Node altroNodo = (Node) altroOggetto;
        return this.valore == altroNodo.getValue();
    }

    /**
     * Calcola un codice hash per questo nodo
     */
    @Override
    public int hashCode() {
        return Integer.hashCode(valore);
    }
}