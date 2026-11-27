package nur.prog3.biblioteca.view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class LibroView extends JFrame {

    public JTable tabla;
    public DefaultTableModel modelo;

    public JTextField txtTitulo;
    public JTextField txtAutor;
    public JTextField txtEditorial;
    public JTextField txtCategoria;
    public JTextField txtBuscar;

    public JButton btnGuardar;
    public JButton btnActualizar;
    public JButton btnEliminar;
    public JButton btnLimpiar;

    public int idSeleccionado = 0;

    public LibroView() {

        setTitle("Administrador de libros");
        setSize(1100, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        construirInterfaz();
    }

    private void construirInterfaz() {

        setLayout(new BorderLayout(15, 15));

        JLabel titulo = new JLabel(
                "SISTEMA ADMINISTRADOR DE LIBROS",
                SwingConstants.CENTER
        );

        titulo.setFont(new Font("Arial", Font.BOLD, 24));
        titulo.setBorder(
                BorderFactory.createEmptyBorder(15, 5, 10, 5)
        );

        add(titulo, BorderLayout.NORTH);

        JPanel contenido = new JPanel(
                new GridLayout(1, 2, 20, 0)
        );

        contenido.setBorder(
                BorderFactory.createEmptyBorder(10, 20, 20, 20)
        );

        contenido.add(crearPanelTabla());
        contenido.add(crearPanelFormulario());

        add(contenido, BorderLayout.CENTER);
    }

    private JPanel crearPanelTabla() {

        JPanel panel = new JPanel(new BorderLayout(10, 10));

        panel.setBorder(
                BorderFactory.createTitledBorder("Listado de libros")
        );

        JPanel busqueda = new JPanel(new BorderLayout(5, 5));

        txtBuscar = new JTextField();

        busqueda.add(
                new JLabel("Buscar por categoría: "),
                BorderLayout.WEST
        );

        busqueda.add(txtBuscar, BorderLayout.CENTER);

        panel.add(busqueda, BorderLayout.NORTH);

        String[] columnas = {
                "ID", "Título", "Autor",
                "Editorial", "Categoría"
        };

        modelo = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int col) {
                return false;
            }
        };

        tabla = new JTable(modelo);
        tabla.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );

        tabla.setRowHeight(25);

        JScrollPane scroll = new JScrollPane(tabla);

        panel.add(scroll, BorderLayout.CENTER);

        JPanel botones = new JPanel(
                new FlowLayout(FlowLayout.CENTER)
        );

        btnEliminar = new JButton("Eliminar");
        btnLimpiar = new JButton("Limpiar selección");

        botones.add(btnEliminar);
        botones.add(btnLimpiar);

        panel.add(botones, BorderLayout.SOUTH);

        return panel;
    }

    private JPanel crearPanelFormulario() {

        JPanel panel = new JPanel(new BorderLayout(10, 10));

        panel.setBorder(
                BorderFactory.createTitledBorder(
                        "Registrar / Editar libro"
                )
        );

        JPanel formulario = new JPanel(
                new GridLayout(8, 1, 5, 8)
        );

        txtTitulo = new JTextField();
        txtAutor = new JTextField();
        txtEditorial = new JTextField();
        txtCategoria = new JTextField();

        agregarCampo(formulario, "Título:", txtTitulo);
        agregarCampo(formulario, "Autor:", txtAutor);
        agregarCampo(formulario, "Editorial:", txtEditorial);
        agregarCampo(formulario, "Categoría:", txtCategoria);

        panel.add(formulario, BorderLayout.NORTH);

        JPanel botones = new JPanel(
                new GridLayout(1, 2, 10, 10)
        );

        btnGuardar = new JButton("Guardar");
        btnActualizar = new JButton("Actualizar");

        botones.add(btnGuardar);
        botones.add(btnActualizar);

        panel.add(botones, BorderLayout.CENTER);

        return panel;
    }

    private void agregarCampo(
            JPanel panel,
            String etiqueta,
            JTextField campo
    ) {

        JPanel grupo = new JPanel(new BorderLayout(5, 3));

        grupo.add(new JLabel(etiqueta), BorderLayout.NORTH);
        grupo.add(campo, BorderLayout.CENTER);

        panel.add(grupo);
    }

    public void limpiarFormulario() {

        txtTitulo.setText("");
        txtAutor.setText("");
        txtEditorial.setText("");
        txtCategoria.setText("");

        idSeleccionado = 0;

        tabla.clearSelection();
    }
}

