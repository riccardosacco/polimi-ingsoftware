package giugno2022;

import java.util.*;
import java.util.concurrent.*;

public class SciCommons {
  public static Integer[] sample(Integer[][] matrix) throws InterruptedException, ExecutionException {
    int n = matrix.length;

    Random rand = new Random();

    // Check if matrix is square
    for (Integer[] row : matrix) {
      if (row.length != n) {
        throw new IllegalArgumentException("Matrix is not square");
      }
    }

    ExecutorService executor = Executors.newFixedThreadPool(n * 2 + 2);

    List<Callable<Integer>> tasks = new ArrayList<>();

    // Add row tasks
    for (Integer[] row : matrix) {
      tasks.add(() -> row[rand.nextInt(n)]);
    }

    // Add column tasks
    for (int j = 0; j < n; j++) {
      final int col = j;
      tasks.add(() -> matrix[rand.nextInt(n)][col]);
    }

    // Add diagonal tasks
    tasks.add(() -> matrix[rand.nextInt(n)][rand.nextInt(n)]);
    tasks.add(() -> matrix[rand.nextInt(n)][n - rand.nextInt(n) - 1]);

    List<Future<Integer>> futures = executor.invokeAll(tasks);
    executor.shutdown();

    Integer[] result = new Integer[futures.size()];

    for (int i = 0; i < futures.size(); i++) {
      result[i] = futures.get(i).get();
    }

    return result;
  }

  public static void main(String[] args) throws InterruptedException, ExecutionException {
    Integer[][] matrix = {
        { 1, 2, 3 },
        { 4, 5, 6 },
        { 7, 8, 9 }
    };

    Integer[] result = SciCommons.sample(matrix);

    for (Integer i : result) {
      System.out.print(i + ",");
    }
  }
}
