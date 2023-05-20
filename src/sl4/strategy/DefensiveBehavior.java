package session4.strategy;

public class DefensiveBehavior implements MovementBehavior {

    @Override
    public int numSteps() {
        return 0;
    }

    @Override
    public String say() {
        return "No movement...";
    }


}
