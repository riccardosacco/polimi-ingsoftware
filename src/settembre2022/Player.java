package settembre2022;

import java.util.concurrent.*;

// Classe Player
public class Player {
  public int id;
  private ScoreTable scoreTable;
  private int numPlayers;

  public Player(int id, ScoreTable scoreTable, int numPlayers) {
    this.id = id;
    this.scoreTable = scoreTable;
    this.numPlayers = numPlayers;
  }

  public void play() throws InterruptedException, ExecutionException {
      Bomb bomb = new Bomb(id, numPlayers, scoreTable);
      ExecutorService executor = Executors.newSingleThreadExecutor();
      Future<?> future = executor.submit(bomb);
      future.get();
      executor.shutdown();

      if (bomb.getState() == State.EXPLODED) {
          scoreTable.setScore(id, scoreTable.getScore(id) - 1);
      } else {
          scoreTable.setScore(id, scoreTable.getScore(id) + 1);
      }
  }
}
