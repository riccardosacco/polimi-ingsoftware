// Esercizio 2 SL3

class Pentola {
  final int P = 40;
  private int nPorzioni;
  public Pentola(){
    nPorzioni = P;
  }

  public synchronized void prendiPorzione() throws InterruptedException{
    while(!(nPorzioni > 0)){
      wait();
    }
    nPorzioni--;
    System.out.println("Pentola: presa porzione");
    notifyAll();
  }

  public synchronized void riempiPentola() throws InterruptedException {
    while(nPorzioni != 0){
      wait();
    }

    nPorzioni = P;
    System.out.println("Pentola: riempita di porzioni");
    notifyAll();
  }
}

class Cuoco extends Thread {
  private Pentola pentola;
  
  public Cuoco(Pentola p){
    pentola = p;
  }

  @Override
  public void run(){
    while(true){
      try {
        pentola.riempiPentola();
      } catch (InterruptedException e) {
        e.printStackTrace();
      }

      System.out.println("Cuoco: ho riempito la pentola");
    }
  }
}

class Campeggiatore extends Thread {
  private Pentola pentola;

  public Campeggiatore(Pentola p){
    pentola = p;
  }

  @Override
  public void run(){
    while(true){
      try {
        pentola.prendiPorzione();
      } catch (InterruptedException e) {
        e.printStackTrace();
      }

      System.out.println("Campeggiatore: ho preso una porzione");
    }
  }
}

public class PentolaTest {
  public static void main(String[] args){
    Pentola p = new Pentola();

    Cuoco c = new Cuoco(p);
    Campeggiatore c1 = new Campeggiatore(p);
    Campeggiatore c2 = new Campeggiatore(p);
    Campeggiatore c3 = new Campeggiatore(p);

    c.start();
    c1.start();
    c2.start();
    c3.start();
  }
}