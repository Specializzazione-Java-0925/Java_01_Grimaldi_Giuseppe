package es;

import java.util.Scanner;

public class AskNumber {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 1. Chiediamo la dimensione dell’array
        System.out.print("Inserisci la lunghezza dell'array: ");
        int n = scanner.nextInt();

        // 2. Creiamo un array di dimensione n
        int[] numeri = new int[n];

        // 3. Riempimento dell’array con input dell’utente
        for (int i = 0; i < n; i++) {
            System.out.print("Inserisci il numero in posizione " + i + ": ");
            numeri[i] = scanner.nextInt();
        }

        // 4. Calcoliamo la somma
        int somma = 0;
        for (int i = 0; i < n; i++) {
            somma += numeri[i];
        }

        // 5. Stampiamo il risultato
        System.out.println("La somma degli elementi dell'array è: " + somma);

        scanner.close(); // buona pratica: chiudere lo scanner
    }
}

    
