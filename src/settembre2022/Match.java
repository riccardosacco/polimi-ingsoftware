package settembre2022;

import java.util.*;
import java.util.concurrent.*;

// Classe Match
public class Match {
  private List<Player> players;
  private ScoreTable scoreTable;

  public Match(int N) {
      scoreTable = new ScoreTable();
      players = new ArrayList<>();
      for (int i = 1; i <= N; i++) {
          players.add(new Player(i, scoreTable, N));
          scoreTable.setScore(i, 0);
      }
  }

  public ScoreTable getScoreTable() {
      return scoreTable;
  }

  public void start() throws InterruptedException, ExecutionException {
      boolean gameOver = false;
      ExecutorService executor = Executors.newFixedThreadPool(players.size());

      while (!gameOver) {
          List<Future<?>> futures = new ArrayList<>();
          for (Player player : players) {
              futures.add(executor.submit(() -> {
                  try {
                      player.play();
                  } catch (InterruptedException | ExecutionException e) {
                      e.printStackTrace();
                  }
              }));
          }
          for (Future<?> future : futures) {
              future.get();
          }

          for (Player player : players) {
              if (scoreTable.getScore(player.id) >= 5) {
                  gameOver = true;
                  break;
              }
          }
      }

      executor.shutdown();
  }
}
