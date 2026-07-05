package settembre2021;

import java.util.*;
import java.util.concurrent.*;

public class MinOf {
  public static int minOf(List<Integer> l, Integer s) {
    ExecutorService executor = Executors.newFixedThreadPool(s);

    List<Future<Integer>> futures = new ArrayList<>();

    // Divide the list in s sublists
    int size = l.size() / s;

    for (int i = 0; i < s; i++) {
      int start = i * size;
      int end = (i + 1) * size;
      if (i == s - 1)
        end = l.size();
      futures.add(executor.submit(new MinOfCallable(l.subList(start, end))));
    }

    executor.shutdown();

    Integer min = Integer.MAX_VALUE;

    for (Future<Integer> f : futures) {
      try {
        if (f.get() < min) {
          min = f.get();
        }
      } catch (InterruptedException | ExecutionException e) {
        e.printStackTrace();
      }
    }

    return min;
  }

  public static void main(String[] args) {
    List<Integer> l = new ArrayList<>();

    l.add(4);
    l.add(5);
    l.add(6);

    System.out.println(minOf(l, 2));
  }
}

class MinOfCallable implements Callable<Integer> {
  private List<Integer> l;

  public MinOfCallable(List<Integer> l) {
    this.l = l;
  }

  public Integer call() {
    Integer min = Integer.MAX_VALUE;

    for (Integer i : l) {
      if (i < min)
        min = i;
    }
    return min;
  }
}