package nur.prog3.biblioteca.dao;


import nur.prog3.basedatos.conexion.DatabaseConfig;
import nur.prog3.biblioteca.molde.Libro;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class LibroDAOImpl implements LibroDAO {

    private final DatabaseConfig db;

    public LibroDAOImpl(DatabaseConfig db) {
        this.db = db;
    }

    @Override
    public void guardar(Libro libro) throws Exception {

        String sql = """
            INSERT INTO libro
            (titulo, autor, editorial, categoria)
            VALUES (?, ?, ?, ?)
            """;

        try (Connection con = db.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, libro.getTitulo());
            ps.setString(2, libro.getAutor());
            ps.setString(3, libro.getEditorial());
            ps.setString(4, libro.getCategoria());

            ps.executeUpdate();
        }
    }

    @Override
    public void actualizar(Libro libro) throws Exception {

        String sql = """
            UPDATE libro SET
            titulo = ?,
            autor = ?,
            editorial = ?,
            categoria = ?
            WHERE id = ?
            """;

        try (Connection con = db.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, libro.getTitulo());
            ps.setString(2, libro.getAutor());
            ps.setString(3, libro.getEditorial());
            ps.setString(4, libro.getCategoria());
            ps.setInt(5, libro.getId());

            if (ps.executeUpdate() == 0) {
                throw new SQLException("Libro no encontrado.");
            }
        }
    }

    @Override
    public void eliminar(int id) throws Exception {

        String sql = "DELETE FROM libro WHERE id = ?";

        try (Connection con = db.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            if (ps.executeUpdate() == 0) {
                throw new SQLException("Libro no encontrado.");
            }
        }
    }

    @Override
    public Libro buscarPorId(int id) throws Exception {

        String sql = "SELECT * FROM libro WHERE id = ?";

        try (Connection con = db.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapearLibro(rs);
                }
            }
        }

        return null;
    }

    @Override
    public List<Libro> listarTodos() throws Exception {

        String sql = "SELECT * FROM libro ORDER BY id DESC";

        List<Libro> libros = new ArrayList<>();

        try (Connection con = db.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                libros.add(mapearLibro(rs));
            }
        }

        return libros;
    }

    @Override
    public List<Libro> buscarPorCategoria(String categoria)
            throws Exception {

        String sql = """
            SELECT * FROM libro
            WHERE categoria LIKE ?
            ORDER BY id DESC
            """;

        List<Libro> libros = new ArrayList<>();

        try (Connection con = db.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, "%" + categoria + "%");

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    libros.add(mapearLibro(rs));
                }
            }
        }

        return libros;
    }

    private Libro mapearLibro(ResultSet rs) throws SQLException {

        return new Libro(
                rs.getInt("id"),
                rs.getString("titulo"),
                rs.getString("autor"),
                rs.getString("editorial"),
                rs.getString("categoria")
        );
    }
}

