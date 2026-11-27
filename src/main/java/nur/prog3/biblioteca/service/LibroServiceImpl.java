package nur.prog3.biblioteca.service;


import nur.prog3.biblioteca.dao.LibroDAO;
import nur.prog3.biblioteca.molde.Libro;

import java.util.List;

public class LibroServiceImpl implements LibroService {

    private final LibroDAO libroDAO;

    public LibroServiceImpl(LibroDAO libroDAO) {
        this.libroDAO = libroDAO;
    }

    @Override
    public void registrar(Libro libro) throws Exception {
        validar(libro);
        libroDAO.guardar(libro);
    }

    @Override
    public void actualizar(Libro libro) throws Exception {

        if (libro.getId() <= 0) {
            throw new IllegalArgumentException(
                    "Seleccione un libro válido."
            );
        }

        validar(libro);
        libroDAO.actualizar(libro);
    }

    @Override
    public void eliminar(int id) throws Exception {

        if (id <= 0) {
            throw new IllegalArgumentException(
                    "ID de libro inválido."
            );
        }

        libroDAO.eliminar(id);
    }

    @Override
    public List<Libro> listar() throws Exception {
        return libroDAO.listarTodos();
    }

    @Override
    public List<Libro> filtrarCategoria(String categoria)
            throws Exception {

        if (categoria == null || categoria.isBlank()) {
            return libroDAO.listarTodos();
        }

        return libroDAO.buscarPorCategoria(
                categoria.trim()
        );
    }

    private void validar(Libro libro) {

        if (libro.getTitulo() == null ||
                libro.getTitulo().isBlank()) {
            throw new IllegalArgumentException(
                    "El título es obligatorio."
            );
        }

        if (libro.getAutor() == null ||
                libro.getAutor().isBlank()) {
            throw new IllegalArgumentException(
                    "El autor es obligatorio."
            );
        }

        if (libro.getEditorial() == null ||
                libro.getEditorial().isBlank()) {
            throw new IllegalArgumentException(
                    "La editorial es obligatoria."
            );
        }

        if (libro.getCategoria() == null ||
                libro.getCategoria().isBlank()) {
            throw new IllegalArgumentException(
                    "La categoría es obligatoria."
            );
        }
    }
}
