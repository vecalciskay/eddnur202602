package nur.prog3.biblioteca.dao;

import nur.prog3.biblioteca.molde.Libro;
import java.util.List;

public interface LibroDAO {

    void guardar(Libro libro) throws Exception;

    void actualizar(Libro libro) throws Exception;

    void eliminar(int id) throws Exception;

    Libro buscarPorId(int id) throws Exception;

    List<Libro> listarTodos() throws Exception;

    List<Libro> buscarPorCategoria(String categoria)
            throws Exception;
}
