package gennaio2023;
import java.util.*;


public class SciCommons {
  public static List<List<Boolean>> isGreater(List<List<Integer>> A, List<List<Integer>> B){

    Map<Integer,List<Boolean>> resultsMap = new HashMap<>();

    for(int i = 0; i < A.size(); i++){
      SciCommonExecutor thread = new SciCommonExecutor(i, A.get(i) , B.get(i));
      thread.start();
      resultsMap.put(i,thread.result);
    }

    List<List<Boolean>> results = new ArrayList<>();

    for(int i = 0; i < resultsMap.size(); i++){
      results.add(resultsMap.get(i));
    }
    System.out.println(results);

    return results;

  }
public static void main(String[] args){
    List<List<Integer>> matrixA = Arrays.asList(
                Arrays.asList(1, 5, 99),
                Arrays.asList(-2, 14, 7),
                Arrays.asList(4, 9, 11)
        );

        List<List<Integer>> matrixB = Arrays.asList(
                Arrays.asList(3, 1, 99),
                Arrays.asList(4, 7, 10),
                Arrays.asList(14, -6, 3)
        );

    SciCommons.isGreater(matrixA, matrixB);

  }
}

class SciCommonExecutor extends Thread {
  private List<Integer> A;
  private List<Integer> B;

  public List<Boolean> result;
  
  public SciCommonExecutor(Integer index, List<Integer> A, List<Integer> B){
    this.A = A;
    this.B = B;
    this.result = new ArrayList<>();
  }
  @Override
  public void run(){
    for(int i = 0; i < A.size(); i++){
      result.add(A.get(i) > B.get(i));
    }
  }
}