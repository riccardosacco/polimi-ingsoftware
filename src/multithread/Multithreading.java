package multithread;


public class Multithreading {

  public static void main(String[] args){

    MultithreadThread thread = new MultithreadThread();
    MultithreadThread thread2 = new MultithreadThread();

    thread.start();
    thread2.start();
  }

  
}
