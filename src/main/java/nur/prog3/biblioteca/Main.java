package nur.prog3.biblioteca;

import nur.prog3.basedatos.conexion.DatabaseConfig;
import nur.prog3.biblioteca.dao.LibroDAO;
import nur.prog3.biblioteca.dao.LibroDAOImpl;
import nur.prog3.biblioteca.service.LibroService;
import nur.prog3.biblioteca.service.LibroServiceImpl;
import nur.prog3.biblioteca.view.LibroView;
import nur.prog3.biblioteca.controller.LibroController;

import nur.prog3.biblioteca.observer.NotificationManager;
import nur.prog3.biblioteca.observer.ConsoleObserver;
import nur.prog3.biblioteca.observer.DialogObserver;

import nur.prog3.biblioteca.factory.NotificationFactory;
import nur.prog3.biblioteca.factory.DialogNotificationFactory;

import javax.swing.SwingUtilities;

public class Main {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            // SINGLETON
            DatabaseConfig db = DatabaseConfig.getInstance();

            // DAO
            LibroDAO libroDAO = new LibroDAOImpl(db);

            // SERVICE
            LibroService servicio =
                    new LibroServiceImpl(libroDAO);

            // OBSERVER
            NotificationManager manager =
                    new NotificationManager();

            manager.attach(new ConsoleObserver());
            manager.attach(new DialogObserver());

            // ABSTRACT FACTORY
            NotificationFactory factory =
                    new DialogNotificationFactory();

            // VIEW
            LibroView vista = new LibroView();

            // CONTROLLER
            new LibroController(
                    vista,
                    servicio,
                    manager,
                    factory
            );

            vista.setVisible(true);
        });
    }
}
