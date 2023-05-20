package messagequeue;
import java.util.*;

class OutOfSpaceException extends Exception{
  public OutOfSpaceException(){
    super("Queue is full");
  }
}

class OutOfDataException extends Exception{
  public OutOfDataException(){
    super("Queue is empty");
  }
}

public class MessageQueue<T> {
  private List<T> data;
  private int size;

  public MessageQueue(int size){
    data = new ArrayList<>();
    this.size = size;
  }

  public void enqueue(T item) throws OutOfSpaceException{
    if(data.size() != size){
      data.add(item);
    } else {
      throw new OutOfSpaceException();
    }
  }

  public T dequeue() throws OutOfDataException{
    if(!data.isEmpty()){
      return data.remove(0);
    } else {
      throw new OutOfDataException();
    }
  }


  public static void main(String[] args){
    MessageQueue<Integer> queue = new MessageQueue<>(10);
    try {
      queue.enqueue(3);
      queue.enqueue(2);
      queue.enqueue(1);
      System.out.println(queue.dequeue());
      System.out.println(queue.dequeue());
      System.out.println(queue.dequeue());


    } catch (Exception e) {
      System.out.println(e.getMessage());
    }
    
  }
}
