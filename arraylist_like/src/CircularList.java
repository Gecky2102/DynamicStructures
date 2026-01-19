/**
 * Una lista circolare è come un trenino giocattolo su un binario circolare:
 * l'ultimo vagone è collegato di nuovo al primo, creando un anello infinito!
 * 
 * Caratteristiche principali:
 * - L'ultimo nodo (coda) punta al primo nodo (testa)
 * - Puoi girare all'infinito nella lista
 * - Ottima per implementare buffer circolari o code rotanti
 * 
 * Attenzione: bisogna fare attenzione a non creare cicli infiniti quando si scorre!
 */
public class CircularList {
    
    // Il primo nodo dell'anello
    private Node testa;
    
    // L'ultimo nodo dell'anello (che punta di nuovo alla testa)
    private Node coda;

    /**
     * Crea una lista circolare vuota
     */
    public CircularList() {
        this.testa = null;
        this.coda = null;
    }

    /**
     * Crea una lista circolare con due nodi iniziali.
     * I due nodi si punteranno a vicenda formando un mini-anello.
     * 
     * @param nuovaTesta il primo nodo
     * @param nuovaCoda l'ultimo nodo
     */
    public CircularList(Node nuovaTesta, Node nuovaCoda) {
        this.testa = nuovaTesta;
        this.coda = nuovaCoda;
        // Chiudiamo l'anello: coda → testa → coda
        this.coda.setNext(testa);
        this.testa.setNext(this.coda);
    }

    /**
     * Stampa l'intera lista in formato [elemento1, elemento2, ...].
     * Usa un ciclo do-while per gestire la natura circolare.
     */
    public void print() {
        // Lista vuota?
        if (this.testa == null) {
            System.out.println("[]");
            return;
        }
        
        Node cursore = this.testa;
        System.out.print("[");
        
        // Do-while perché dobbiamo stampare la testa prima di controllare
        do {
            System.out.print(cursore.getValue());
            cursore = cursore.getNext();
            
            // Aggiungi virgola tra gli elementi (ma non dopo l'ultimo)
            if (cursore != this.testa) {
                System.out.print(", ");
            }
        } while (cursore != this.testa); // Continua finché non torniamo alla testa
        
        System.out.println("]");
    }

    /**
     * Stampa la lista usando la ricorsione (versione alternativa)
     */
    public void printRec() {
        System.out.print("[");
        
        if (this.testa != null) {
            printRicorsivo(testa);
        }
        
        System.out.println("]");
    }

    /**
     * Funzione ricorsiva per stampare i nodi
     */
    private void printRicorsivo(Node corrente) {
        if (corrente == null) return; // Sicurezza extra
        
        System.out.print(corrente.getValue());

        // Se il prossimo non è la testa, continua
        if (corrente.getNext() != this.testa) {
            System.out.print(", ");
            printRicorsivo(corrente.getNext());
        }
    }

    /**
     * Aggiunge un nodo in una posizione specifica dell'anello.
     * 
     * @param nuovoNodo il nodo da aggiungere
     * @param indice la posizione dove inserirlo (0 = nuova testa)
     * @return il nodo aggiunto, oppure null se l'operazione fallisce
     */
    public Node add(Node nuovoNodo, int indice) {
        // Lista vuota: questo sarà il primo e unico elemento
        if (testa == null) {
            if (indice != 0) return null; // Puoi aggiungere solo alla posizione 0
            
            this.testa = nuovoNodo;
            nuovoNodo.setNext(nuovoNodo); // Punta a se stesso!
            return nuovoNodo;
        }

        // Aggiunta all'inizio (nuova testa)
        if (indice == 0) {
            // Trova l'attuale coda
            Node cursore = testa;
            while (cursore.getNext() != testa) {
                cursore = cursore.getNext();
            }
            
            // Ora cursore è la coda
            cursore.setNext(nuovoNodo);      // La coda punta alla nuova testa
            nuovoNodo.setNext(this.testa);   // La nuova testa punta alla vecchia testa
            this.testa = nuovoNodo;          // Aggiorna il riferimento alla testa
            return nuovoNodo;
        }

        // Aggiunta in una posizione interna
        Node corrente = this.testa;
        int contatore = 0;
        
        // Trova il nodo precedente alla posizione desiderata
        while (contatore < indice - 1) {
            corrente = corrente.getNext();
            contatore++;
        }
        
        // Inserisci il nuovo nodo nella catena
        nuovoNodo.setNext(corrente.getNext());
        corrente.setNext(nuovoNodo);
        
        return nuovoNodo;
    }

    /**
     * Calcola quanti nodi ci sono nell'anello
     */
    private int size() {
        if (this.testa == null) {
            return 0;
        }
        
        Node cursore = this.testa;
        int contatore = 1;
        
        // Conta fino a tornare alla testa
        while(cursore.getNext() != this.testa) {
            contatore++;
            cursore = cursore.getNext();
        }
        
        return contatore;
    }

    /**
     * Verifica se l'anello è integro (tutti i nodi sono collegati correttamente).
     * Controlla che non ci siano riferimenti null che romperebbero l'anello.
     * 
     * @return true se l'anello è integro, false altrimenti
     */
    public boolean checkRing() {
        // Lista vuota non è un anello valido
        if (this.testa == null) {
            return false;
        }

        // Controlla che non ci siano riferimenti null
        Node cursore = this.testa;
        for(int i = 0; i < size() - 1; i++) {
            if (cursore.getNext() == null) {
                return false; // Anello rotto!
            }
            cursore = cursore.getNext();
        }
        
        // Nessun null trovato, l'anello è integro
        return true;
    }

    /**
     * Rimuove un intervallo di nodi dalla lista.
     * ATTENZIONE: questa operazione può rompere la circolarità!
     * 
     * @param inizio indice di partenza (incluso)
     * @param fine indice di fine (incluso)
     * @return il numero di nodi rimossi
     * @throws Exception se gli indici non sono validi
     */
    public int removeRange(int inizio, int fine) throws Exception {
        // Validazione degli indici
        if (fine < inizio) {
            throw new Exception("L'indice finale deve essere >= indice iniziale!");
        }
        if (testa == null) {
            throw new Exception("La lista è vuota!");
        }
        if (inizio < 0 || fine < 0) {
            throw new Exception("Gli indici non possono essere negativi!");
        }
        if (fine == inizio) {
            return 0; // Niente da rimuovere
        }

        int nodiRimossi = 0;
        Node precedente = null;
        Node cursore = this.testa;
        int posizioneCorrente = 0;

        // Raggiungi il nodo prima dell'intervallo da rimuovere
        while (cursore != null && posizioneCorrente < inizio) {
            precedente = cursore;
            cursore = cursore.getNext();
            posizioneCorrente++;
        }

        if (cursore == null) {
            throw new Exception("Problema durante la rimozione!");
        }

        // Conta e salta i nodi da rimuovere
        while (cursore != null && posizioneCorrente <= fine) {
            cursore = cursore.getNext();
            posizioneCorrente++;
            nodiRimossi++;
        }

        // "Taglia via" la parte rimossa collegando prima e dopo
        if (precedente != null) {
            precedente.setNext(cursore);
        }

        return nodiRimossi;
    }

    /**
     * "Taglia" la lista a una certa lunghezza, rimuovendo tutto ciò che viene dopo.
     * È come prendere le forbici e tagliare l'anello a un certo punto,
     * poi ricollegare l'anello più piccolo.
     * 
     * @param ultimaPosizione l'indice dell'ultimo elemento da mantenere
     * @return il numero di nodi rimossi
     * @throws Exception se l'indice non è valido
     */
    public int cut(int ultimaPosizione) throws Exception {
        if (testa == null) {
            throw new Exception("Lista vuota!");
        }
        if (ultimaPosizione < 0) {
            throw new Exception("Indici negativi non ammessi!");
        }
        
        // Caso speciale: taglio a 0 = svuota tutto
        if (ultimaPosizione == 0) {
            int dimensione = size();
            this.testa = null;
            this.coda = null;
            return dimensione;
        }

        int contatore = 0;
        Node cursore = testa;
        Node precedente = null;

        // Trova il nodo alla posizione di taglio
        while (contatore < ultimaPosizione) {
            precedente = cursore;
            cursore = cursore.getNext();
            contatore++;
            
            if (cursore == testa) {
                throw new Exception("Indice fuori dai limiti!");
            }
        }

        if (cursore == null) {
            return 0; // La posizione è oltre la fine
        }

        // Richiudi l'anello alla nuova dimensione
        if (precedente != null) {
            precedente.setNext(testa);  // Collega di nuovo alla testa
            this.coda = precedente;     // Nuova coda
        }

        // Conta quanti nodi sono stati rimossi
        int rimossi = 0;
        Node corrente = cursore;
        while (corrente != this.coda) {
            corrente = corrente.getNext();
            rimossi++;
        }
        
        return rimossi;
    }

    /**
     * Trova il nodo che viene prima di un nodo specificato nell'anello.
     * 
     * @param nodo il nodo di cui trovare il predecessore
     * @return il nodo precedente
     * @throws Exception se la lista è vuota o il nodo non è trovato
     */
    public Node getPrev(Node nodo) throws Exception {
        if (this.testa == null) {
            throw new Exception("Lista vuota!");
        }
        
        // Se il nodo cercato è la testa, il precedente è la coda
        if (testa == nodo) {
            return this.coda;
        }

        // Cerca il nodo il cui next è quello cercato
        Node cursore = testa;
        while (cursore.getNext() != nodo) {
            cursore = cursore.getNext();
            
            // Se torniamo alla testa, il nodo non esiste
            if (cursore == this.testa) {
                throw new Exception("Nodo non trovato nell'anello!");
            }
        }
        
        return cursore;
    }

    /**
     * Crea un nuovo anello con due nodi specifici, riorganizzando la lista.
     * Questa è una funzione complessa che gestisce vari scenari:
     * - Entrambi i nodi già presenti
     * - Solo uno dei due presente
     * - Nessuno presente
     * 
     * @param nodo1 il primo nodo del nuovo anello
     * @param nodo2 il secondo nodo del nuovo anello
     */
    public void newRing(Node nodo1, Node nodo2) {
        // Controllo dei parametri
        if (nodo1 == null || nodo2 == null) return;

        boolean presentePrimo = false;
        boolean presenteSecondo = false;

        // Lista vuota: crea un nuovo anello con questi due nodi
        if (this.testa == null) {
            this.testa = nodo1;
            nodo1.setNext(nodo2);
            nodo2.setNext(nodo1);
            this.coda = nodo2;
            return;
        }

        // Verifica quali nodi sono già presenti nell'anello
        Node cursore = this.testa;
        do {
            if (cursore == nodo1) presentePrimo = true;
            if (cursore == nodo2) presenteSecondo = true;
            cursore = cursore.getNext();
        } while (cursore != this.testa);

        // ===== Gestione dei vari casi =====
        
        if (presentePrimo && presenteSecondo) {
            // Caso 1: Entrambi già presenti - riorganizza con nodo1 come testa
            this.testa = nodo1;
            nodo1.setNext(nodo2);
            
            // Trova il nodo prima di nodo2 e collegalo alla nuova testa
            Node temp = nodo2;
            while (temp.getNext() != nodo2) {
                temp = temp.getNext();
            }
            temp.setNext(this.testa);
        
        } else if (presentePrimo && !presenteSecondo) {
            // Caso 2: Solo nodo1 è presente - inserisci nodo2 dopo di lui
            Node temp = nodo1.getNext();
            nodo1.setNext(nodo2);
            nodo2.setNext(temp);
            
            // Se nodo1 era la coda, aggiorna
            if (this.coda == nodo1) {
                this.coda = nodo2;
            }
            
        } else if (!presentePrimo && presenteSecondo) {
            // Caso 3: Solo nodo2 è presente - inserisci nodo1 prima di lui
            Node temp = this.testa;
            Node prev = null;
            
            // Trova il nodo prima di nodo2
            do {
                if (temp.getNext() == nodo2) {
                    prev = temp;
                    break;
                }
                temp = temp.getNext();
            } while (temp != this.testa);
            
            if (prev != null) {
                prev.setNext(nodo1);
                nodo1.setNext(nodo2);
            } else if (this.testa == nodo2) {
                // nodo2 è la testa
                nodo1.setNext(nodo2);
                this.testa = nodo1;
                this.coda.setNext(nodo1);
            }
            
        } else {
            // Caso 4: Nessuno dei due presente - aggiungili all'inizio
            this.coda.setNext(nodo1);
            nodo1.setNext(nodo2);
            nodo2.setNext(this.testa);
            this.testa = nodo1;
        }
    }
}





