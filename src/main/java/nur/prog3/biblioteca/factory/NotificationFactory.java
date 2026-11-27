package nur.prog3.biblioteca.factory;


public interface NotificationFactory {

    Notification createInfo(String message);

    Notification createError(String message);

    Notification createAlert(String message);
}

