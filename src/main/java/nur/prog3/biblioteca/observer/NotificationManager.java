package nur.prog3.biblioteca.observer;

import nur.prog3.biblioteca.factory.Notification;
import java.util.ArrayList;
import java.util.List;

public class NotificationManager implements Subject {

    private final List<Observer> observers = new ArrayList<>();

    @Override
    public void attach(Observer observer) {
        observers.add(observer);
    }

    @Override
    public void detach(Observer observer) {
        observers.remove(observer);
    }


    @Override
    public void notifyObservers(Notification notification) {
        for (Observer observer : observers) {
            observer.update(notification);
        }
    }
}
