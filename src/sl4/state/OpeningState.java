package sl4.state;

public class OpeningState extends DoorState {
  
  public OpeningState(Door d) {
    super(d);
    System.out.println("Door is opening");
  }
  
  @Override
  public void touch(){
    door.setState(new ClosingState(door));
  }

  @Override
  public void complete(){
    door.setState(new OpenState(door));
  }
}
