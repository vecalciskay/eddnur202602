package nur.prog3.biblioteca.factory;


public class ErrorNotification implements Notification {

    private final String message;

    public ErrorNotification(String message) {
        this.message = message;
    }

    public String getType() {
        return "ERROR";
    }

    public String getMessage() {
        return message;
    }
}
