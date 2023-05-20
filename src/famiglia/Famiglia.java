package famiglia;
// Esercizio 1 SL3

class Conto {
  float saldo = 0;

  Conto(float saldoIniziale){
    saldo = saldoIniziale;
  }
  

  public synchronized boolean preleva(float importo) {
    if(saldo < importo){
      return false;
    } else {
      saldo -= importo;
      return true;
    }
  }

  public synchronized void versa(float importo){
    saldo += importo;
  }

}

class Consumer extends Thread {
  Conto conto;
  int maxSpesa;
  int tempo;
  

  Consumer(int m,int t, Conto c){
    conto = c;
    maxSpesa = m;
    tempo = t;
  }

  public void run () {
    while(true){
      float importo = (float) Math.random()*maxSpesa;
      if(conto.preleva(importo)){
        System.out.println("Riesco a prelevare: " + importo + "; Saldo: " + conto.saldo);
      } else {
        System.out.println("Non riesco a prelevare");
      }

      try {
        sleep(tempo);
      } catch(InterruptedException ie){
        System.out.println("Errore");
      }
    }
  }
}

class Marito extends Thread {
  private Conto conto;

  Marito(Conto c){
    conto = c;
  }

  public void run(){
    while(true){
      conto.versa((float) Math.random()*1000);
      try {
        sleep(6000);
      } catch(InterruptedException ie){
        System.out.println("Errore");
      }
    }
  }
}

public class Famiglia {
  public static void main(String[] args){
    Conto c = new Conto(0);
    Marito p = new Marito(c);
    Consumer m = new Consumer(1000, 4000, c);
    Consumer f = new Consumer(300, 3000, c);

    p.start();
    m.start();
    f.start();
  }
}