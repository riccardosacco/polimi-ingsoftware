package gennaio2021;

import java.util.*;

public class RandomBag<T> {
  private List<T> list = new ArrayList<>();
  private Random random = new Random();

  public void add(T item) {
    list.add(item);
  }

  public T pick() {
    int index = random.nextInt(list.size());
    return list.remove(index);
  }

  public static void main(String[] args) {
    RandomBag<Integer> bag = new RandomBag<>();

    bag.add(1);
    bag.add(2);
    bag.add(3);
    bag.add(4);
    bag.add(5);

    System.out.println(bag.pick());
    System.out.println(bag.pick());
    System.out.println(bag.pick());
    System.out.println(bag.pick());
    System.out.println(bag.pick());

    RandomBag<String> bag2 = new RandomBag<>();

    bag2.add("a");
    bag2.add("b");
    bag2.add("c");
    bag2.add("d");
    bag2.add("e");

    System.out.println(bag2.pick());
    System.out.println(bag2.pick());
    System.out.println(bag2.pick());
    System.out.println(bag2.pick());
    System.out.println(bag2.pick());

  }
}
