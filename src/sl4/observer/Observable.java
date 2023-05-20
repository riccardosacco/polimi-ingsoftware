package session4.observer;

public interface Observable {

    void registerObserver(Observer o);
    void unregisterObserver(Observer o);
    void notifyObservers();


}
