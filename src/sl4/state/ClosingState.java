package sl4.state;

public class ClosingState extends DoorState {

  public ClosingState(Door d) {
    super(d);
    System.out.println("Door is closing");
}

  @Override
  public void touch(){
    door.setState(new OpeningState(door));
  }
}
