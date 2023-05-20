package febbraio2023.banca;

public class Banca {
  private float commissioni;

  public synchronized void presta(Conto a, Conto b, float prestito) throws Exception {
      if (a.getSaldo() < 2 * prestito) {
          throw new Exception("Il conto A non ha abbastanza fondi");
      }
      if (b.getSaldo() < 3 * prestito) {
          throw new Exception("Il conto B non ha abbastanza fondi");
      }

      a.preleva(prestito);
      commissioni += 0.02 * prestito;
      b.deposita(0.98 * prestito);
  }
}
