package nur.prog3.biblioteca.controller;

import nur.prog3.biblioteca.molde.Libro;
import nur.prog3.biblioteca.service.LibroService;
import nur.prog3.biblioteca.view.LibroView;
import nur.prog3.biblioteca.observer.NotificationManager;
import nur.prog3.biblioteca.factory.NotificationFactory;

import javax.swing.*;
import java.util.List;

public class LibroController {

    private final LibroView vista;
    private final LibroService servicio;
    private final NotificationManager notificaciones;
    private final NotificationFactory factory;

    public LibroController(
            LibroView vista,
            LibroService servicio,
            NotificationManager notificaciones,
            NotificationFactory factory
    ) {
        this.vista = vista;
        this.servicio = servicio;
        this.notificaciones = notificaciones;
        this.factory = factory;

        configurarEventos();
        cargarLibros();
    }

    private void configurarEventos() {

        vista.btnGuardar.addActionListener(e -> guardar());

        vista.btnActualizar.addActionListener(
                e -> actualizar()
        );

        vista.btnEliminar.addActionListener(
                e -> eliminar()
        );

        vista.btnLimpiar.addActionListener(
                e -> vista.limpiarFormulario()
        );

        vista.tabla.getSelectionModel()
                .addListSelectionListener(e -> {

                    if (!e.getValueIsAdjusting()) {
                        seleccionarLibro();
                    }
                });

        vista.txtBuscar.getDocument()
                .addDocumentListener(new javax.swing.event.DocumentListener() {

                    public void insertUpdate(
                            javax.swing.event.DocumentEvent e
                    ) {
                        filtrar();
                    }

                    public void removeUpdate(
                            javax.swing.event.DocumentEvent e
                    ) {
                        filtrar();
                    }

                    public void changedUpdate(
                            javax.swing.event.DocumentEvent e
                    ) {
                        filtrar();
                    }
                });
    }

    private Libro obtenerDatosFormulario() {

        return new Libro(
                vista.txtTitulo.getText().trim(),
                vista.txtAutor.getText().trim(),
                vista.txtEditorial.getText().trim(),
                vista.txtCategoria.getText().trim()
        );
    }

    private void guardar() {

        try {
            Libro libro = obtenerDatosFormulario();

            servicio.registrar(libro);

            notificaciones.notifyObservers(
                    factory.createInfo("Libro registrado correctamente.")
            );

            vista.limpiarFormulario();
            cargarLibros();

        } catch (Exception e) {
            notificaciones.notifyObservers(
                    factory.createError(e.getMessage())
            );
        }
    }

    private void actualizar() {

        try {

            if (vista.idSeleccionado == 0) {
                throw new IllegalArgumentException(
                        "Seleccione un libro de la tabla."
                );
            }

            Libro libro = obtenerDatosFormulario();

            libro.setId(vista.idSeleccionado);

            servicio.actualizar(libro);

            notificaciones.notifyObservers(
                    factory.createInfo("Libro actualizado correctamente.")
            );

            vista.limpiarFormulario();
            cargarLibros();

        } catch (Exception e) {
            notificaciones.notifyObservers(
                    factory.createError(e.getMessage())
            );
        }
    }

    private void eliminar() {

        try {

            int fila = vista.tabla.getSelectedRow();

            if (fila == -1) {
                throw new IllegalArgumentException(
                        "Seleccione un libro para eliminar."
                );
            }

            int confirmacion = JOptionPane.showConfirmDialog(
                    vista,
                    "¿Está seguro de eliminar este libro?",
                    "Confirmar eliminación",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.WARNING_MESSAGE
            );

            if (confirmacion != JOptionPane.YES_OPTION) {
                return;
            }

            int id = (int) vista.modelo.getValueAt(fila, 0);

            servicio.eliminar(id);

            notificaciones.notifyObservers(
                    factory.createAlert("Libro eliminado correctamente.")
            );

            vista.limpiarFormulario();
            cargarLibros();

        } catch (Exception e) {
            notificaciones.notifyObservers(
                    factory.createError(e.getMessage())
            );
        }
    }

    private void seleccionarLibro() {

        int fila = vista.tabla.getSelectedRow();

        if (fila == -1) {
            return;
        }

        vista.idSeleccionado =
                (int) vista.modelo.getValueAt(fila, 0);

        vista.txtTitulo.setText(
                vista.modelo.getValueAt(fila, 1).toString()
        );

        vista.txtAutor.setText(
                vista.modelo.getValueAt(fila, 2).toString()
        );

        vista.txtEditorial.setText(
                vista.modelo.getValueAt(fila, 3).toString()
        );

        vista.txtCategoria.setText(
                vista.modelo.getValueAt(fila, 4).toString()
        );
    }

    private void cargarLibros() {

        try {
            mostrarLibros(servicio.listar());

        } catch (Exception e) {
            notificaciones.notifyObservers(
                    factory.createError(
                            "Error al cargar libros: " + e.getMessage()
                    )
            );
        }
    }

    private void filtrar() {

        try {

            String categoria = vista.txtBuscar.getText();

            List<Libro> libros =
                    servicio.filtrarCategoria(categoria);

            mostrarLibros(libros);

        } catch (Exception e) {

            notificaciones.notifyObservers(
                    factory.createError(
                            "Error al filtrar: " + e.getMessage()
                    )
            );
        }
    }

    private void mostrarLibros(List<Libro> libros) {

        vista.modelo.setRowCount(0);

        for (Libro libro : libros) {

            vista.modelo.addRow(new Object[] {
                    libro.getId(),
                    libro.getTitulo(),
                    libro.getAutor(),
                    libro.getEditorial(),
                    libro.getCategoria()
            });
        }
    }
}
