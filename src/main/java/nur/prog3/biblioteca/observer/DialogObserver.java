package nur.prog3.biblioteca.observer;

import nur.prog3.biblioteca.factory.Notification;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

public class DialogObserver implements Observer {

    @Override
    public void update(Notification notification) {

        SwingUtilities.invokeLater(() -> {

            int type;

            switch (notification.getType()) {
                case "INFO":
                    type = JOptionPane.INFORMATION_MESSAGE;
                    break;

                case "ERROR":
                    type = JOptionPane.ERROR_MESSAGE;
                    break;

                default:
                    type = JOptionPane.WARNING_MESSAGE;
                    break;
            }

            JOptionPane.showMessageDialog(
                    null,
                    notification.getMessage(),
                    notification.getType(),
                    type
            );
        });
    }
}

