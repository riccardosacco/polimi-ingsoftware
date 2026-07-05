package settembre2021;

import java.util.*;

public class MaxOf {
  public static <T extends Comparable<T>> T maxOf(List<T> l) {
    T max = l.get(0);

    for (T t : l) {
      if (t.compareTo(max) > 0) {
        max = t;
      }
    }

    return max;
  }

  public static void main(String[] args) {
    List<String> l = new ArrayList<>();

    l.add("a");
    l.add("ab");
    l.add("abc");

    System.out.println(maxOf(l));
  }
}
