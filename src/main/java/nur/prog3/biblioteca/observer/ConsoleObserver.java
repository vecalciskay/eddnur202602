package nur.prog3.biblioteca.observer;

import nur.prog3.biblioteca.factory.Notification;

public class ConsoleObserver implements Observer {

    @Override
    public void update(Notification notification) {
        System.out.println(
                "[" + notification.getType() + "] "
                        + notification.getMessage()
        );
    }
}
