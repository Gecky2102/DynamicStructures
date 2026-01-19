/**
 * Una lista personalizzata che memorizza elementi collegati tra loro.
 * Ogni elemento (nodo) sa chi viene dopo di lui, formando una catena.
 * 
 * È come una caccia al tesoro: ogni indizio ti porta al prossimo!
 * 
 * Operazioni supportate:
 * - Aggiungere elementi (all'inizio, alla fine, in una posizione specifica)
 * - Rimuovere elementi
 * - Cercare elementi
 * - Stampare l'intera lista
 * - E molto altro!
 */
public class CustomList {
    
    // Il primo nodo della lista (da dove parte tutto)
    private Node testa;

    /**
     * Crea una lista vuota, pronta ad essere riempita
     */
    public CustomList() {
        this.testa = null;
    }

    /**
     * Crea una lista che parte già con un nodo iniziale
     */
    public CustomList(Node nuovaTesta) {
        this.testa = nuovaTesta;
    }

    /**
     * Controlla se la lista è vuota
     */
    public boolean isEmpty() {
        return testa == null;
    }
    
    /**
     * Aggiunge un nodo alla fine della lista (versione ricorsiva).
     * È come aggiungere un vagone in coda a un treno!
     * 
     * @param nuovoNodo il nodo da aggiungere in fondo
     */
    public void append(Node nuovoNodo) {
        // Se la lista è vuota, questo diventa il primo elemento
        if (testa == null) {
            testa = nuovoNodo;
        } else {
            // Altrimenti, chiama la funzione ricorsiva per trovare la fine
            appendRicorsivo(testa, nuovoNodo);
        }
    }

    /**
     * Funzione ricorsiva che trova l'ultimo nodo e ci attacca il nuovo
     */
    private void appendRicorsivo(Node corrente, Node nuovoNodo) {
        // Siamo arrivati all'ultimo nodo? Aggiungiamo qui!
        if (corrente.getNext() == null) {
            corrente.setNext(nuovoNodo);
            return;
        }
        
        // Non siamo ancora alla fine, continua a cercare
        appendRicorsivo(corrente.getNext(), nuovoNodo);
    }

    /**
     * Aggiunge un nodo alla fine (versione iterativa - più semplice da capire!)
     */
    public void appendIterativo(Node nuovoNodo) {
        // Lista vuota? Questo è il primo elemento!
        if (testa == null) {
            this.testa = nuovoNodo;
            return;
        }

        // Scorri fino all'ultimo elemento
        Node cursore = testa;
        while (cursore.getNext() != null) {
            cursore = cursore.getNext();
        } 

        // Abbiamo trovato l'ultimo! Aggiungiamo il nuovo nodo
        cursore.setNext(nuovoNodo);
    }

    /**
     * Stampa l'intera lista in formato [elemento1, elemento2, ...]
     */
    public void print() {
        if (testa != null) {
            System.out.print("[");
            printRicorsivo(testa);
            System.out.println("]");
        } else {
            System.out.println("[]"); // Lista vuota
        }
    }

    /**
     * Stampa la lista usando un ciclo (versione iterativa)
     */
    public void printIterativo() {
        Node cursore = testa;
        System.out.print("[");

        while(cursore != null) {
            System.out.print(cursore.getValue() + " ");
            cursore = cursore.getNext();
        }

        System.out.println("]");
    }

    /**
     * Funzione ricorsiva che stampa i nodi uno dopo l'altro
     */
    private void printRicorsivo(Node corrente) {
        // È l'ultimo elemento? Stampa senza virgola
        if (corrente.getNext() == null) {
            System.out.print(corrente.getValue());
            return;
        }
        
        // Stampa il valore corrente con la virgola e continua
        System.out.print(corrente.getValue() + ", ");
        printRicorsivo(corrente.getNext());
    }

    /**
     * Aggiunge un nodo in una posizione specifica della lista.
     * Gli indici partono da 0 (come gli array)!
     * 
     * @param indice la posizione dove inserire (0 = all'inizio)
     * @param nuovoNodo il nodo da inserire
     * @throws IndexOutOfBoundsException se l'indice non è valido
     */
    public void add(int indice, Node nuovoNodo) throws IndexOutOfBoundsException {
        // Caso speciale: aggiunta all'inizio (nuova testa)
        if (indice == 0) {
            nuovoNodo.setNext(testa);  // Il nuovo nodo punta alla vecchia testa
            this.testa = nuovoNodo;     // Il nuovo nodo diventa la nuova testa
            return;
        }

        // Aggiunta in una posizione interna o alla fine
        if (indice > 0 && indice <= size()) {
            Node precedente = get(indice - 1);  // Trova il nodo prima della posizione
            nuovoNodo.setNext(precedente.getNext());  // Il nuovo punta a quello che c'era
            precedente.setNext(nuovoNodo);  // Il precedente ora punta al nuovo
        } else {
            throw new IndexOutOfBoundsException("Posizione non valida: " + indice);
        }
    }

    /**
     * Calcola quanti elementi ci sono nella lista
     */
    public int size() {
        return sizeRicorsivo(testa);
    }

    /**
     * Funzione ricorsiva che conta i nodi
     */
    private int sizeRicorsivo(Node cursore) {
        // Caso base: se il nodo è null, abbiamo finito di contare
        if (cursore == null) {
            return 0;
        }

        // Conta questo nodo + tutti quelli dopo
        return 1 + sizeRicorsivo(cursore.getNext());
    }

    /**
     * Ottiene il nodo in una specifica posizione.
     * È come dire "dammi il terzo elemento della lista"
     * 
     * @param indice la posizione del nodo desiderato (parte da 0)
     * @return il nodo in quella posizione
     * @throws IndexOutOfBoundsException se l'indice è fuori dai limiti
     */
    public Node get(int indice) throws IndexOutOfBoundsException {
        // Controlla che l'indice sia valido
        if (indice < 0 || indice >= size()) {
            throw new IndexOutOfBoundsException("Indice non valido: " + indice);
        }
        
        return getRicorsivo(testa, indice);
    }

    /**
     * Funzione ricorsiva che trova il nodo alla posizione richiesta
     */
    private Node getRicorsivo(Node cursore, int indice) {
        // Siamo arrivati alla posizione cercata?
        if (indice == 0) {
            return cursore;
        }

        // Continua a cercare nel resto della lista
        return getRicorsivo(cursore.getNext(), indice - 1);
    }

    /**
     * Rimuove un nodo dalla lista data la sua posizione.
     * 
     * @param indice la posizione del nodo da rimuovere
     * @return il nodo che è stato rimosso
     * @throws IndexOutOfBoundsException se l'indice non è valido
     */
    public Node remove(int indice) throws IndexOutOfBoundsException {
        // Controlla validità dell'indice
        if (indice < 0 || indice >= size()) {
            throw new IndexOutOfBoundsException("Indice non valido: " + indice);
        }

        Node nodoRimosso;

        // Caso speciale: rimozione del primo elemento
        if (indice == 0) {
            nodoRimosso = testa;
            testa = testa.getNext(); // La testa diventa il secondo elemento
        } 
        // Rimozione di un elemento interno o finale
        else {
            Node precedente = get(indice - 1);  // Nodo prima di quello da rimuovere
            nodoRimosso = get(indice);          // Nodo da rimuovere
            precedente.setNext(nodoRimosso.getNext());  // "Scavalca" il nodo rimosso
        }

        return nodoRimosso;
    }
    
    /**
     * Rimuove un nodo specifico dalla lista (se presente).
     * Prima lo cerca, poi lo rimuove.
     * 
     * @param nodo il nodo da cercare e rimuovere
     * @return true se è stato rimosso, false se non è stato trovato
     */
    public boolean remove(Node nodo) {
        if (nodo == null) return false;

        // Cerca la posizione del nodo
        int indice = indexOf(nodo);
        if (indice < 0) return false; // Non trovato
        
        // Rimuove dalla posizione trovata
        return remove(indice) != null;
    }

    /**
     * Trova la posizione di un nodo nella lista.
     * 
     * @param nodo il nodo da cercare
     * @return l'indice del nodo, oppure -1 se non è presente
     */
    public int indexOf(Node nodo) {
        Node cursore = testa;
        int indice = 0;

        while (cursore != null) {
            if (cursore.equals(nodo)) {
                return indice; // Trovato!
            }
            cursore = cursore.getNext();
            indice++;
        }

        return -1; // Non trovato
    }

    /**
     * Sostituisce un nodo in una specifica posizione con uno nuovo.
     * È come cambiare una tessera del domino in mezzo alla fila!
     * 
     * @param indice la posizione del nodo da sostituire
     * @param nuovoNodo il nuovo nodo che prende il posto
     * @throws IndexOutOfBoundsException se l'indice non è valido
     * @throws NullPointerException se il nuovo nodo è null
     */
    public void set(int indice, Node nuovoNodo) throws IndexOutOfBoundsException, NullPointerException {
        // Controllo validità indice
        if (indice < 0 || indice >= size()) {
            throw new IndexOutOfBoundsException("Indice non valido: " + indice);
        }

        // Il nuovo nodo non può essere null
        if (nuovoNodo == null) {
            throw new NullPointerException("Il nodo non può essere null!");
        }

        // Caso speciale: sostituire la testa
        if (indice == 0) {
            nuovoNodo.setNext(testa.getNext());
            testa = nuovoNodo;
            return;
        }

        // Sostituire un nodo interno o finale
        Node precedente = get(indice - 1);
        nuovoNodo.setNext(precedente.getNext().getNext()); // Mantiene i collegamenti
        precedente.setNext(nuovoNodo);
    }

    /**
     * Controlla se un nodo è presente nella lista (versione iterativa).
     * 
     * @param nodo il nodo da cercare
     * @return true se trovato, false altrimenti
     */
    public boolean contains(Node nodo) {
        // Il nodo null non può essere nella lista
        if (nodo == null) return false;

        Node corrente = testa;

        // Scorri tutta la lista cercando il nodo
        while (corrente != null) {
            if (corrente.equals(nodo)) {
                return true; // Trovato!
            }
            corrente = corrente.getNext();
        }

        return false; // Non trovato
    }

    /**
     * Controlla se un nodo è presente (versione ricorsiva)
     */
    public boolean containsRicorsivo(Node nodo) {
        return containsRicorsivoAux(testa, nodo);
    }

    /**
     * Funzione ausiliaria ricorsiva per la ricerca
     */
    private boolean containsRicorsivoAux(Node cursore, Node nodoCercato) {
        // Casi base
        if (cursore == null) return false;        // Fine della lista, non trovato
        if (cursore.equals(nodoCercato)) return true; // Trovato!

        // Continua la ricerca nel resto della lista
        return containsRicorsivoAux(cursore.getNext(), nodoCercato);
    }
}
