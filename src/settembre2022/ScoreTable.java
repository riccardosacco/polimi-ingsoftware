package settembre2022;

import java.util.*;


// Classe ScoreTable
public class ScoreTable {
  private Map<Integer, Integer> scores = new HashMap<>();

  public synchronized Integer getScore(Integer playerId) {
      return scores.get(playerId);
  }

  public synchronized void setScore(Integer playerId, Integer score) {
      scores.put(playerId, score);
  }
}

// Enum per lo stato della Bomb
enum State {
  IDLE, PENDING, UNEXPLODED, EXPLODED
}