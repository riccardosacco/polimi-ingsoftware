public class Pair<S,T> {
  private S first;
  private T second;

  public Pair(S first, T second){
    this.first = first;
    this.second = second;
  }

  public S getFirst(){
    return this.first;
  }

  public T getSecond(){
    return this.second;
  }

  public void setFirst(S first){
    this.first = first;
  }
  public void setSecond(T second){
    this.second = second;
  }

  public void swap(Pair<T,S> p){
    T pFirst = p.first;
    S pSecond = p.second;
    
    p.first = second;
    p.second = first;

    first = pSecond;
    second = pFirst;
  }

  public static void main(String[] args){
    Pair<Integer,String> p1 = new Pair<>(1,"2");
    Pair<String,Integer> p2 = new Pair<>("3",4);

    p1.swap(p2);

    System.out.println(p1.getFirst());
  }
}
