package nur.prog3.basedatos;

import com.mysql.cj.jdbc.MysqlDataSource;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.SQLException;

public class Conexion {
    private final DataSource dataSource;

    private static final String servidor = "localhost";
    private static final int puerto = 3306;
    private static final String bd = "prog3";
    private static final String usuario = "root";
    private static final String clave = "root";

    private static Conexion instancia;

    private Conexion(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    public Connection getConexionABd() {
        try {
            return this.dataSource.getConnection();
        } catch (SQLException e) {
            System.out.println("No pudo crear la coenxion");
            return null;
        }
    }

    public static Conexion getInstancia() {
        if (instancia == null) {
            MysqlDataSource dataSource = new MysqlDataSource();
            String url = formarUrl();
            dataSource.setURL(url);
            dataSource.setUser(usuario);
            dataSource.setPassword(clave);
            instancia = new Conexion(dataSource);
        }
        return instancia;
    }

    private static String formarUrl() {
        return "jdbc:mysql://" + servidor + ":" + puerto + "/" + bd;
    }
}
