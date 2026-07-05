package giugno2022;


public class Triple <F,S,T> {
  private F first;
  private S second;
  private T third;

  public Triple(F first, S second, T third) {
    this.first = first;
    this.second = second;
    this.third = third;
  }

  public F getFirst() {
    return first;
  }

  public S getSecond() {
    return second;
  }

  public T getThird() {
    return third;
  }

  public void setFirst(F first) {
    this.first = first;
  }

  public void setSecond(S second) {
    this.second = second;
  }

  public void setThird(T third) {
    this.third = third;
  }

  public Triple<T,S,F> reverse(){
    return new Triple<>(third, second, first);
  }

  public static void main(String[] args) {
    Triple<String, Integer, Float> t = new Triple<>("Hello", 99, 4.0f);
   
    System.out.println(t.getSecond());
    t.setThird(5.0f);
    System.out.println(t.getThird());

    Triple<Float, Integer, String> t2 = t.reverse();

    System.out.println(t2.getThird());

  }

}
