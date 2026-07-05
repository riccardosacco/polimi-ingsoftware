package gennaio2021;

import java.util.concurrent.*;

public class SciCommons {

  public static Float[][] downScale(Integer[][] m) {
    int rows = m.length;
    if (rows == 0 || rows % 2 != 0 || m[0].length % 2 != 0) {
      return null;
    }
    int cols = m[0].length;

    Float[][] result = new Float[rows / 2][cols / 2];
    ExecutorService executor = Executors.newFixedThreadPool(result.length * result[0].length);

    Future<Float>[][] futures = new Future[rows / 2][cols / 2];

    for (int i = 0; i < rows; i += 2) {
      for (int j = 0; j < cols; j += 2) {
        futures[i / 2][j / 2] = executor.submit(new ComputeAverage(m, i, j));
      }
    }

    executor.shutdown();

    for (int i = 0; i < result.length; i++) {
      for (int j = 0; j < result[i].length; j++) {
        try {
          result[i][j] = futures[i][j].get();
        } catch (InterruptedException | ExecutionException e) {
          e.printStackTrace();
        }
      }
    }

    return result;
  }

  public static void main(String[] args) {
    Integer[][] m = {
        { 4, 4, 1, 2 },
        { 6, 6, 3, 4 },
        { 8, 8, 7, 7 },
        { 12, 12, 7, 7 }
    };

    Float[][] result = SciCommons.downScale(m);

    for (Float[] row : result) {
      for (Float f : row) {
        System.out.print(f + " ");
      }
      System.out.println();
    }
  }
}

class ComputeAverage implements Callable<Float> {

  private final Integer[][] m;
  private final int row;
  private final int col;

  public ComputeAverage(Integer[][] m, int row, int col) {
    this.m = m;
    this.row = row;
    this.col = col;
  }

  @Override
  public Float call() {
    return (m[row][col] + m[row][col + 1] + m[row + 1][col] + m[row + 1][col + 1]) / 4.0f;
  }
}
