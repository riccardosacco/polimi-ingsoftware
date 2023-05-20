package sl4.state;

public class Door implements IDoor {
  private DoorState state;

  public Door(){
    state = new ClosedState(this);
  }

  public void complete(){
    state.complete();
  }
  public void touch(){
    state.touch();
  }
  public void timeout(){
    state.timeout();
  }

  public void setState(DoorState state){
    this.state = state;
  }

  public static void main(String[] args){
    Door door = new Door();

    door.touch();
    door.touch();
    door.touch();
    door.complete();
  }
}
