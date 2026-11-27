package nur.prog3.biblioteca.factory;

public class DialogNotificationFactory
        implements NotificationFactory {

    public Notification createInfo(String message) {
        return new InfoNotification(message);
    }

    public Notification createError(String message) {
        return new ErrorNotification(message);
    }

    public Notification createAlert(String message) {
        return new AlertNotification(message);
    }
}

