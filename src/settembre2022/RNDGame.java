package settembre2022;

import java.util.concurrent.*;

public class RNDGame {
  public static void main(String[] args) {
    Match match = new Match(4); // Crea una partita con 4 giocatori

    try {
        match.start(); // Inizia la partita
    } catch (InterruptedException | ExecutionException e) {
        e.printStackTrace();
    }

    // Stampa i punteggi finali
    for (int i = 1; i <= 4; i++) {
        System.out.println("Player " + i + ": " + match.getScoreTable().getScore(i));
    }
}
}

