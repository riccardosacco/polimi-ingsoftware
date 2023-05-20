package sl4.state;

public class StayOpenState extends DoorState {

  public StayOpenState(Door d){
    super(d);

    System.out.println("Door will stay open");
  }

  @Override
  public void touch(){
    door.setState(new ClosingState(door));
  }
  
}
