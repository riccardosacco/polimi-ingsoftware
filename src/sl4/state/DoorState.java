package sl4.state;

public abstract class DoorState implements IDoor {

  protected Door door;

  protected DoorState(Door d){
    door = d;
  }

  @Override
  public void complete() {
  }

  @Override
  public void touch() {
  }

  @Override
  public void timeout() {
  }
  
}
