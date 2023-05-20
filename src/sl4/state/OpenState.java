package sl4.state;

public class OpenState extends DoorState {
  public OpenState(Door d){
    super(d);

    System.out.println("Door is open");
  }

  @Override
  public void touch(){
    door.setState(new StayOpenState(door));
  }

  @Override
  public void timeout(){
    door.setState(new ClosingState(door));
  }
}
