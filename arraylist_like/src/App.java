/**
 * Classe principale per testare le strutture dati implementate.
 * 
 * Qui puoi sperimentare con le varie liste e vedere come funzionano!
 * Decommenta le sezioni che vuoi provare.
 */
public class App {
    public static void main(String[] args) throws Exception {
        
        // ========== TEST CUSTOMLIST ==========
        // Questi test mostrano come funziona la lista concatenata classica
        
        // Creazione di alcuni nodi
        // Node testa = new Node(0);
        // Node due = new Node(1);
        // testa.setNext(due);
        // Node tre = new Node(2);
        // due.setNext(tre);
        
        // Creo una lista personalizzata
        // CustomList listaNormale = new CustomList(testa);
        // listaNormale.print();

        // Aggiungo un nodo alla fine
        // Node quattro = new Node(54);
        // listaNormale.append(quattro);
        // listaNormale.print();

        // Inserisco un nodo in una posizione specifica
        // Node aggiunto = new Node(4);
        // listaNormale.add(0, aggiunto);
        // listaNormale.print();
        
        // Inserisco in un'altra posizione
        // aggiunto = new Node(5);
        // listaNormale.add(4, aggiunto);
        // listaNormale.print();

        // Rimuovo il primo elemento
        // listaNormale.remove(0);
        // listaNormale.print();

        // Verifico se certi nodi sono presenti
        // System.out.println(listaNormale.contains(new Node(57)));  // false
        // System.out.println(listaNormale.contains(new Node(0)));   // dipende...
        // System.out.println(listaNormale.contains(new Node(4)));   // true o false
        // System.out.println(listaNormale.contains(new Node(88)));  // false

        // Sostituisco un nodo in posizione 0
        // listaNormale.set(0, new Node(100));
        // listaNormale.print();

        // Sostituisco un nodo in posizione 4
        // listaNormale.set(4, new Node(25));
        // listaNormale.print();

        // Provo a sostituire con null (dovrebbe dare errore)
        // listaNormale.set(4, null);
        // listaNormale.print();

        // ========== TEST CIRCULARLIST ==========
        // Questi test mostrano come funziona la lista circolare
        
        // Creo una lista circolare con due nodi
        CircularList listaCircolare = new CircularList(new Node(0), new Node(54));
        System.out.println("Lista circolare iniziale:");
        listaCircolare.print();
        
        // Stampa ricorsiva (alternativa)
        System.out.println("Stampa ricorsiva:");
        listaCircolare.printRec();
        
        // Aggiungo un nodo in posizione 1
        System.out.println("\nAggiungo 1 in posizione 1:");
        listaCircolare.add(new Node(1), 1);
        listaCircolare.print();
        
        // Aggiungo un nodo in posizione 3
        System.out.println("Aggiungo 58 in posizione 3:");
        listaCircolare.add(new Node(58), 3);
        listaCircolare.print();
        
        // Verifico se l'anello è integro
        System.out.println("\nL'anello è integro? " + listaCircolare.checkRing());
        listaCircolare.print();
        
        // Rimuovo un intervallo (opzionale - commentato per ora)
        // listaCircolare.removeRange(1, 2);
        // listaCircolare.print();
        
        // Taglio la lista alla posizione 3
        System.out.println("\nTaglio la lista alla posizione 3:");
        listaCircolare.cut(3);
        listaCircolare.print();
        
        // Aggiungo un nuovo nodo
        System.out.println("Aggiungo 67 in posizione 2:");
        Node nuovoNodo = new Node(67);
        listaCircolare.add(nuovoNodo, 2);
        listaCircolare.print();
        
        // Trovo il nodo precedente
        Node precedente = listaCircolare.getPrev(nuovoNodo);
        System.out.println("Il nodo prima di 67 ha valore: " + precedente.getValue());
        
        // Creo un nuovo anello con due nodi specifici
        System.out.println("\nCreo un nuovo anello con i nodi 1 e 67:");
        listaCircolare.newRing(new Node(1), new Node(67));
        listaCircolare.print();
        
        System.out.println("\n✅ Test completati!");
    }
}
