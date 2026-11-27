package nur.prog3.biblioteca.factory;

public class AlertNotification implements Notification {

    private final String message;

    public AlertNotification(String message) {
        this.message = message;
    }

    public String getType() {
        return "ALERTA";
    }

    public String getMessage() {
        return message;
    }
}
