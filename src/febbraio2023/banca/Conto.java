package febbraio2023.banca;

public class Conto {
  private double saldo;

  public Conto(double saldo) {
      this.saldo = saldo;
  }

  public synchronized void preleva(float importo) throws Exception {
      if (importo > saldo) {
          throw new Exception("Fondi insufficienti");
      }
      saldo -= importo;
  }

  public synchronized void deposita(double importo) {
      saldo += importo;
  }

  public synchronized double getSaldo() {
      return saldo;
  }
}
