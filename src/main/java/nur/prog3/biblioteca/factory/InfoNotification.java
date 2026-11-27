package nur.prog3.biblioteca.factory;


public class InfoNotification implements Notification {

    private final String message;

    public InfoNotification(String message) {
        this.message = message;
    }

    public String getType() {
        return "INFO";
    }

    public String getMessage() {
        return message;
    }
}
