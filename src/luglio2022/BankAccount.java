package luglio2022;

import java.util.*;

public class BankAccount {
  private int totalAmount;

  public synchronized int withdraw(int amount){
    if(totalAmount < amount){
      int oldTotalAmount = totalAmount;
      totalAmount = 0;

      System.out.println("WITHDRAWN: "+ oldTotalAmount);
      return oldTotalAmount;
    } else {
      totalAmount -= amount;

      System.out.println("WITHDRAWN: "+ amount);
      return amount;
    }
  }

  public synchronized void deposit(int amount){
    System.out.println("DEPOSIT: " + amount);

    totalAmount += amount;
  }

  public int getTotalAmount(){
    return totalAmount;
  }

  public static void main(String[] args) {
    BankAccount bankAccount = new BankAccount();

    Operator operator = new Operator(bankAccount);
    operator.start();

  }
}

class Operator extends Thread {
  private BankAccount bankAccount;

  public Operator(BankAccount bankAccount){
    this.bankAccount = bankAccount;
  }

  @Override
  public void run() {
    while(true){

      synchronized (bankAccount) {
        int totalAmount = bankAccount.getTotalAmount();
        System.out.println("TOTAL AMOUNT: " + totalAmount);
        if (totalAmount > 100) {
          bankAccount.withdraw(totalAmount * 20/100); // preleva il 20%
        }
      }

      int n = new Random().nextInt(20);

      bankAccount.deposit(n);

      try {
        sleep(2000);
      } catch (InterruptedException e) {
        e.printStackTrace();
      }
      
    }
  }
}