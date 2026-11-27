package nur.prog3.biblioteca.observer;

public interface Subject {
    void attach(Observer observer);
    void detach(Observer observer);
    void notifyObservers(
            nur.prog3.biblioteca.factory.Notification notification
    );
}
