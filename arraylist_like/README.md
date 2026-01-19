# Liste Dinamiche Personalizzate

Questa cartella contiene implementazioni custom di strutture dati basate su nodi collegati.

## Strutture disponibili

### CustomList
Una lista concatenata classica con tutte le operazioni essenziali:
- Aggiunta elementi (inizio, fine, posizione specifica)
- Rimozione elementi
- Ricerca e controllo presenza
- Dimensione e accesso per indice

### CircularList  
Una lista circolare dove l'ultimo nodo punta al primo:
- Navigazione infinita
- Taglio della lista
- Creazione di anelli personalizzati
- Verifica integrità dell'anello

### Stack
Una pila LIFO (Last In, First Out) semplice ed efficace:
- Push - inserisce un elemento in cima
- Pop - rimuove l'elemento in cima
- Head - legge l'elemento in cima senza rimuoverlo

### Node
Il mattoncino base: ogni nodo contiene un valore intero e un riferimento al nodo successivo.

## Come provare

Il file `App.java` contiene esempi di utilizzo. Modifica e sperimenta!

```java
// Esempio rapido
CircularList lista = new CircularList(new Node(10), new Node(20));
lista.print(); // Visualizza la lista
lista.add(new Node(15), 1); // Aggiunge 15 in posizione 1
```

## Esegui il codice

```bash
javac *.java
java App
```

---
*Esplora, modifica e impara come funzionano davvero le liste!*