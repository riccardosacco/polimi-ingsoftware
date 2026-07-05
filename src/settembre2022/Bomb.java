package settembre2022;

import java.util.Random;

// Classe Bomb
public class Bomb implements Runnable {
  private State state;
  private int player;
  private int numPlayers;
  private ScoreTable scoreTable;

  public Bomb(int player, int numPlayers, ScoreTable scoreTable) {
      this.state = State.IDLE;
      this.player = player;
      this.numPlayers = numPlayers;
      this.scoreTable = scoreTable;
  }

  public State getState() {
      return state;
  }

  @Override
  public void run() {
      state = State.PENDING;

      while (state == State.PENDING) {
          int R = new Random().nextInt(numPlayers * 2) + 1;
          Integer scoreR = scoreTable.getScore(R);

          if (R <= numPlayers) {
              if (scoreR != null && scoreR > scoreTable.getScore(player)) {
                  state = State.EXPLODED;
              } else {
                  state = State.UNEXPLODED;
              }
          } else {
              try {
                  Thread.sleep(1000);
              } catch (InterruptedException e) {
                  e.printStackTrace();
              }
          }
      }
  }
}
