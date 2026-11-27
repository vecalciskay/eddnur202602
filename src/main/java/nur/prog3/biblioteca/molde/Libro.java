package nur.prog3.biblioteca.molde;


public class Libro {

    private int id;
    private String titulo;
    private String autor;
    private String editorial;
    private String categoria;

    public Libro() {
    }

    public Libro(int id, String titulo, String autor,
                 String editorial, String categoria) {
        this.id = id;
        this.titulo = titulo;
        this.autor = autor;
        this.editorial = editorial;
        this.categoria = categoria;
    }

    public Libro(String titulo, String autor,
                 String editorial, String categoria) {
        this(0, titulo, autor, editorial, categoria);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public String getEditorial() {
        return editorial;
    }

    public void setEditorial(String editorial) {
        this.editorial = editorial;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }
}
