package febbraio2023.dieta;
import java.util.*;

public class Dieta <T> {
  private Map<String, List<T>> programma;

  public Dieta(){
    programma = new HashMap<>();
  }

  public void aggiungiAlimento(String giorno, T alimento){
    List<T> alimenti = programma.get(giorno);

    if(alimenti == null){
      alimenti = new ArrayList<>();
    }

    alimenti.add(alimento);

    programma.put(giorno, alimenti);

  }
  
  public void rimuoviCibo(String giorno, T alimento){
    List<T> alimenti = programma.get(giorno);

   if(alimenti != null) {
      alimenti.remove(alimento);

      programma.put(giorno, alimenti);
   }
  }

  public List<T> ottieniPasto(String giorno){
    return programma.get(giorno);
  }

  public Map<String,List<T>> ottieniDieta(){
    return programma;
  }

  public static void main(String[] args){
    Dieta<String> dieta1 = new Dieta<>();
    Dieta<Alimento> dieta2 = new Dieta<>();

    dieta1.aggiungiAlimento("lunedi", "uova");
    dieta1.aggiungiAlimento("lunedi", "latte");

    dieta2.aggiungiAlimento("martedi", new Alimento("uova",100));
    dieta2.aggiungiAlimento("mercoledi", new Alimento("latte",50));

    System.out.println(dieta1.ottieniDieta());
    System.out.println(dieta2.ottieniDieta());


  }
}

class Alimento {
  private String nome;
  private int calorie;

  public Alimento(String nome, int calorie){
    this.nome = nome;
    this.calorie = calorie;
  }

  @Override
  public String toString() {
    return nome;
  }
}