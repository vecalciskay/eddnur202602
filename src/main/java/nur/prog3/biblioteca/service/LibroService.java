package nur.prog3.biblioteca.service;


import nur.prog3.biblioteca.molde.Libro;
import java.util.List;

public interface LibroService {

    void registrar(Libro libro) throws Exception;

    void actualizar(Libro libro) throws Exception;

    void eliminar(int id) throws Exception;

    List<Libro> listar() throws Exception;

    List<Libro> filtrarCategoria(String categoria)
            throws Exception;
}

