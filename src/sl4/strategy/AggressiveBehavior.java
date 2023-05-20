package session4.strategy;

public class AggressiveBehavior implements MovementBehavior {
    @Override
    public int numSteps() {
        return 5;
    }

    @Override
    public String say() {
        return "Moving fast...";
    }
}
