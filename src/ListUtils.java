import java.util.*;

class LengthComparator implements Comparator<String> {
  public int compare(String o1, String o2){
    return o1.length() - o2.length();
  }
}

public class ListUtils {
  public static <T> T min(List<T> data, Comparator<T> comp){
    if(data.size() == 0){
      return null;
    } 

    T currentMin = data.get(0);

    for(T item : data){
      if(comp.compare(item, currentMin) < 0){
        currentMin = item;
      }
    }

    return currentMin;
  }

  public static void main(String[] args){
    List<String> list = new ArrayList<>();

    list.add("CCCSSC");
    list.add("AA");
    list.add("BB");
    String data = ListUtils.min(list, new LengthComparator());

    System.out.println(data);

    List<Integer> list2 = new ArrayList<>();
    list2.add(10);
    list2.add(4);
    list2.add(8);

    Comparator<Integer> comp = new Comparator<>() {
      public int compare(Integer o1, Integer o2){
        return o1.compareTo(o2);
      }
    };

    Integer data2 = ListUtils.min(list2, comp);


    System.out.println(data2);
  }
}
